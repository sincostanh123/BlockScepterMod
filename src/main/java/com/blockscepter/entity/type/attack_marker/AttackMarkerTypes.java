package com.blockscepter.entity.type.attack_marker;

import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.WeaponAttackerEntity;
import com.blockscepter.network.payloads.LapisFuncParticlePayload;
import com.blockscepter.tags.ModBlockTags;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.particle.DustColorTransitionParticleEffect;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.Map;

public class AttackMarkerTypes {
    public static final Map<Identifier,AttackMarkerType> ATTACK_MARKER_TYPE_REGISTRY = new HashMap<>();

    public static final AttackMarkerType DEFAULT = register("default",CrashDetector.EMPTY,PassAction.EMPTY,CrashAction.REMOVE);
    public static final AttackMarkerType OBSIDIAN_ATTACKER = register(AttackMarkerType.blockAttacker(Blocks.OBSIDIAN,40,false,true,PassAction.EMPTY,CrashAction.EMPTY));
    public static final AttackMarkerType BEDROCK_ATTACKER = register(AttackMarkerType.blockAttacker(Blocks.BEDROCK,70, DamageTypes.OUT_OF_WORLD,false,true,PassAction.EMPTY,CrashAction.EMPTY));
    public static final AttackMarkerType TRACED_BEDROCK_ATTACKER = register(
            "block_attacker.bedrock.traced",
            Blocks.BEDROCK.getDefaultState(),
            AttackMarkerType.blockAttacker(Blocks.BEDROCK,70,DamageTypes.OUT_OF_WORLD,true,true,PassAction.EMPTY,CrashAction.EMPTY).crashDetector,
            AttackMarkerType.blockAttacker(Blocks.BEDROCK,70,DamageTypes.OUT_OF_WORLD,true,true,PassAction.EMPTY,CrashAction.EMPTY).passAction,
            AttackMarkerType.blockAttacker(Blocks.BEDROCK,70,DamageTypes.OUT_OF_WORLD,true,true,PassAction.EMPTY,CrashAction.EMPTY).crashAction
    );
    public static final AttackMarkerType WEAPON_MARKER = register("weapon_marker",CrashDetector.CRASH_ON_BLOCK, WeaponAttackerEntity.WEAPON_ON_PASSING_FUNC,CrashAction.REMOVE);

    public static final AttackMarkerType BEDROCK_BALL_ATTACK_CENTER = register(
            "bedrock_ball_attack_center", CrashDetector.EMPTY, PassAction.EMPTY,
            (user, centerMarker1, world1) -> {
                for(int i=-2;i<=2;i++){
                    for(int j=-2;j<=2;j++){
                        for(int k=-2;k<=2;k++){
                            double r=Math.sqrt(i*i+j*j+k*k);
                            if(r>2.3||r<1.7)continue;
                            AttackMarkerEntity.spawn(
                                    world1,centerMarker1.getPos().add(i,j,k),new Vec3d(i,j,k),
                                    3,4,user,AttackMarkerTypes.TRACED_BEDROCK_ATTACKER
                            );
                        }
                    }
                }
            });
    public static final AttackMarkerType TNT_ATTACKER = register(
            AttackMarkerType.Factory.blockAttacker(
                    Blocks.TNT,0,false,false,
                    PassAction.EMPTY,
                    ((user, attackMarker1, world1) -> {
                        TntEntity tnt =  new TntEntity(world1,attackMarker1.getX(),attackMarker1.getY(),attackMarker1.getZ(),user);
                        tnt.setNoGravity(true);
                        tnt.setFuse(10);
                        tnt.setVelocity(0,0,0);
                        world1.spawnEntity(tnt);
                    })
            ).setCrashDetector(
                    CrashDetector.crashOnBlockHarderThan(0.1)
                            .and(CrashDetector.crashOnBlockOf(Blocks.WATER).negate())
                            .or(CrashDetector.CRASH_ON_ENTITY)
            ).create()
    );
    public static final AttackMarkerType LIGHTNING_ATTACKER = register(
            "lightning_attacker",
            CrashDetector.EMPTY,
            ((user, attackMarker1, world1) -> {
                if(attackMarker1.getRemainingTick()%6==0) {
                    EntityType.LIGHTNING_BOLT.spawn(world1, attackMarker1.getBlockPos(), SpawnReason.EVENT);
                }
            }),
            CrashAction.REMOVE
    );
    public static final AttackMarkerType FLAME_ATTACKER = register(
            "flame_attacker",
            CrashDetector.crashOnBlockHarderThan(2),
            ((user, attackMarker1, world1)->{
                int pastTick = 15 - attackMarker1.getRemainingTick();
                world1.spawnParticles(ParticleTypes.FLAME,attackMarker1.getX(),attackMarker1.getY(),attackMarker1.getZ()
                        ,30+pastTick*10,1+pastTick*0.08,1+pastTick*0.1,1+pastTick*0.1,0.07
                );
                for(Entity entity:Util.getNearEntitiesInCube(attackMarker1,1+pastTick*0.1)){
                    if(entity.getUuid().equals(attackMarker1.getUserID()))continue;
                    entity.damage(world1.getDamageSources().create(DamageTypes.IN_FIRE,user),25-pastTick);
                    entity.setFireTicks(1200);
                    Vec3d motion = (entity.getPos().subtract(user.getPos())).normalize().multiply(1);
                    entity.setVelocity(motion);
                }
                for(int i=-1;i<=1;i++){
                    for(int j=-1;j<=1;j++){
                        for(int k=-1;k<=1;k++){
                            if(world1.getBlockState(attackMarker1.getBlockPos().add(i,j,k)).isIn(ModBlockTags.EASY_BREAK)){
                                world1.setBlockState(attackMarker1.getBlockPos().add(i,j,k),Blocks.FIRE.getDefaultState());
                            }
                        }
                    }
                }
            }),
            CrashAction.REMOVE
    );
    public static final AttackMarkerType LIGHTNING_ROD_ATTACKER = register(
            "lightning_rod_attacker",Blocks.LIGHTNING_ROD.getDefaultState(),CrashDetector.CRASH_ON_BLOCK,
            ((user1, attackMarker1, world1) -> {
                for(Entity entity:Util.getNearEntitiesInCube(attackMarker1,1.6)){
                    if(!entity.getUuid().equals(attackMarker1.getUserID())){
                        LightningEntity lightning = EntityType.LIGHTNING_BOLT.create(world1);
                        if (lightning != null) {
                            lightning.setPosition(entity.getPos());
                            world1.spawnEntity(lightning);
                        }
                    }
                }
            }),
            ((user1, attackMarker1, world1) -> {
                LightningEntity lightning = EntityType.LIGHTNING_BOLT.create(world1);
                if (lightning != null) {
                    lightning.setPosition(attackMarker1.getPos());
                    world1.spawnEntity(lightning);
                }
                attackMarker1.discard();
            })
    );
    public static final AttackMarkerType REDSTONE_LASER = register(
            "redstone_laser",
            CrashDetector.crashOnBlockHarderThan(2),
            (user, attackMarker1, world1)->{
                ParticleEffect particle = new DustParticleEffect(new Vector3f(1,0,0),2);
                world1.spawnParticles(
                        particle,
                        attackMarker1.getX(),attackMarker1.getY(),attackMarker1.getZ(),
                        1,0,0,0,0
                );
                for(Entity entity:Util.getNearEntitiesInCube(attackMarker1,1)){
                    if(entity.getUuid().equals(attackMarker1.getUserID()))continue;
                    entity.damage(world1.getDamageSources().indirectMagic(user,user),30);
                }
                world1.setBlockState(attackMarker1.getBlockPos(), Blocks.AIR.getDefaultState());

            },
            CrashAction.REMOVE
    );

    public static final AttackMarkerType HEROBRINE_HEAD_ATTACKER = register(
            "herobrine_head_attacker",
            CrashDetector.CRASH_ON_BLOCK.or(CrashDetector.CRASH_ON_ENTITY),
            PassAction.EMPTY,
            (user, attacker, world) -> {
                world.createExplosion(user,attacker.getX(),attacker.getY(),attacker.getZ(),3, World.ExplosionSourceType.MOB);
                attacker.discard();
            }
    );

    //scepter_use/lapis_block 青金石块激光：穿过空气，撞上方块爆炸（对应数据包 scepter_use/lapis_block 与 lapis_block2）
    public static final AttackMarkerType LAPIS_LASER = register(
            "lapis_laser",
            CrashDetector.crashOnBlockHarderThan(0.1).or(CrashDetector.CRASH_ON_ENTITY),
            (user, attackMarker, world) -> {
                ParticleEffect particle = new DustParticleEffect(new Vector3f(0,0,1),1);
                world.spawnParticles(
                        (ServerPlayerEntity) user,particle,true,
                        attackMarker.getX(),attackMarker.getY(),attackMarker.getZ(),
                        3,0.1,0.1,0.1,3
                );
                for(Entity entity:Util.getNearEntitiesInCube(attackMarker,1)){
                    if(entity.getUuid().equals(attackMarker.getUserID()))continue;
                    entity.damage(world.getDamageSources().create(DamageTypes.MAGIC,user),12);
                    if(entity instanceof LivingEntity livingEntity){
                        livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.LEVITATION,100,2));
                    }
                }
            },
            (user, attackMarker, world) -> {
                for(Entity entity:Util.getNearEntitiesInBall(attackMarker,4)){
                    if(entity.getUuid().equals(attackMarker.getUserID()))continue;
                    entity.damage(world.getDamageSources().create(DamageTypes.MAGIC,user),15);
                }
                //向同维度所有玩家广播烟花粒子包，使附近所有人都能看到爆炸特效
                LapisFuncParticlePayload particlePayload =
                        new LapisFuncParticlePayload(attackMarker.getX(),attackMarker.getY(),attackMarker.getZ());
                for(ServerPlayerEntity target : world.getServer().getPlayerManager().getPlayerList()){
                    if(target.getWorld() == world){
                        ServerPlayNetworking.send(target,particlePayload);
                    }
                }
                attackMarker.discard();
            }
    );

    //scepter_use/ice 冰块：5 发冰冻效果弹（对应数据包 scepter_use/ice）
    public static final AttackMarkerType ICE_EFFECT_ATTACKER = register(
            "ice_effect_attacker",
            CrashDetector.CRASH_ON_BLOCK,
            (user, attackMarker, world) -> {
                world.spawnParticles(
                        new DustColorTransitionParticleEffect(new Vector3f(0.5f,0.5f,1f),new Vector3f(0.8f,0.8f,1f),2f),
                        attackMarker.getX(),attackMarker.getY(),attackMarker.getZ(),2,0.1,0.1,0.1,0
                );
                for(Entity entity:Util.getNearEntitiesInCube(attackMarker,1)){
                    if(entity.getUuid().equals(attackMarker.getUserID()))continue;
                    entity.damage(world.getDamageSources().create(DamageTypes.FREEZE,user),17);
                    if(entity instanceof LivingEntity livingEntity)livingEntity.setFrozenTicks(1000);
                }
            },
            CrashAction.REMOVE
    );

    //scepter_drop/note_block 音符盒激光（对应数据包 scepter_drop/note_block）
    public static final AttackMarkerType NOTE_LASER = register(
            "note_laser",
            CrashDetector.CRASH_ON_BLOCK,
            (user, attackMarker, world) -> {
                world.spawnParticles(ParticleTypes.NOTE,attackMarker.getX(),attackMarker.getY(),attackMarker.getZ(),4,0,0,0,0);
                for(Entity entity:Util.getNearEntitiesInCube(attackMarker,1)){
                    if(entity.getUuid().equals(attackMarker.getUserID()))continue;
                    entity.damage(world.getDamageSources().create(DamageTypes.MAGIC,user),7);
                }
            },
            CrashAction.REMOVE
    );

    //scepter_use/netherrack 地狱岩流星雨：只穿过空气与易碎方块，砸中实体时下沉（对应数据包 scepter_use/netherrack）
    public static final AttackMarkerType NETHERRACK_BALL_ATTACKER = register(
            "netherrack_ball_attacker",Blocks.NETHERRACK.getDefaultState(),
            attackMarker -> {
                World world = attackMarker.getWorld();
                net.minecraft.util.math.BlockPos nextBlockPos =
                        Util.blockPosFromVec(attackMarker.getPos().add(attackMarker.getRotationVector().normalize()));
                BlockState nextBlock = world.getBlockState(nextBlockPos);
                return !nextBlock.isIn(ModBlockTags.AIR) && !nextBlock.isIn(ModBlockTags.EASY_BREAK) && !nextBlock.isOf(Blocks.NETHERRACK);
            },
            (user, attackMarker, world) -> {
                boolean hitEntity = false;
                for(Entity entity:Util.getNearEntitiesInCube(attackMarker,1.5)){
                    if(entity.getUuid().equals(attackMarker.getUserID()))continue;
                    if(entity instanceof AttackMarkerEntity) continue;
                    entity.damage(world.getDamageSources().create(DamageTypes.GENERIC,user),10);
                    entity.setPosition(entity.getPos().add(0,-3,0));
                }
                if(world.getBlockState(attackMarker.getBlockPos()).isIn(ModBlockTags.EASY_BREAK)
                    || world.getBlockState(attackMarker.getBlockPos()).isOf(Blocks.NETHERRACK)){
                    world.breakBlock(attackMarker.getBlockPos(),false);
                    world.setBlockState(attackMarker.getBlockPos(), Blocks.AIR.getDefaultState());
                }
            },
            (user, attackMarker, world) -> {
                if (world.getBlockState(attackMarker.getBlockPos()).isIn(ModBlockTags.EASY_BREAK)) {
                    world.setBlockState(attackMarker.getBlockPos(), Blocks.NETHERRACK.getDefaultState());
                }
                attackMarker.discard();
            }
    );

    public static final AttackMarkerType POINTED_DRIPSTONE_BLOCK_ATTACKER = register(
            AttackMarkerType.Factory.blockAttacker(Blocks.POINTED_DRIPSTONE,25f,DamageTypes.FALLING_STALACTITE,false,false,PassAction.EMPTY,CrashAction.EMPTY)
                    .setCrashDetector(
                            CrashDetector.crashOnBlockHarderThan(Blocks.POINTED_DRIPSTONE)
                                    .or(CrashDetector.CRASH_ON_ENTITY)
                    )
                    .create()
    );

    //scepter_drop/ice 冰球：留冰块的冰冻弹（对应数据包 scepter_drop/ice）
    public static final AttackMarkerType ICE_BALL_ATTACKER = register(
            AttackMarkerType.Factory.blockAttacker(Blocks.ICE,17f,DamageTypes.FREEZE,false,true,
                    (user, attackMarker, world) -> {
                        for(Entity entity:Util.getNearEntitiesInCube(attackMarker,1)){
                            if(entity.getUuid().equals(attackMarker.getUserID()))continue;
                            if(entity instanceof LivingEntity livingEntity)livingEntity.setFrozenTicks(1000);
                        }
                    },
                    CrashAction.EMPTY
            ).setCrashDetector(attackMarker -> {
                //穿过空气与自己留下的冰轨，其余方块碰撞（keep_block + breakable:air）
                World world = attackMarker.getWorld();
                BlockState nextBlock = world.getBlockState(
                        Util.blockPosFromVec(attackMarker.getPos().add(attackMarker.getRotationVector().normalize())));
                BlockState block = world.getBlockState(attackMarker.getBlockPos());
                return isNotIcePassable(nextBlock) || isNotIcePassable(block);
            })
                    .create()
    );

    private static boolean isNotIcePassable(BlockState blockState){
        return !blockState.isIn(ModBlockTags.AIR) && !blockState.isIn(BlockTags.ICE);
    }





    private static AttackMarkerType register(String name, BlockState blockState, CrashDetector crashDetector, PassAction passAction, CrashAction crashAction){
        Identifier id = Identifier.of(BlockScepter.MOD_ID,name);
        AttackMarkerType type = new AttackMarkerType(id,blockState,crashDetector,passAction,crashAction);
        ATTACK_MARKER_TYPE_REGISTRY.put(id,type);
        return type;
    }
    public static AttackMarkerType register(String name, CrashDetector crashDetector, PassAction passAction, CrashAction crashAction){
        return register(name,Blocks.AIR.getDefaultState(),crashDetector,passAction,crashAction);
    }
    private static AttackMarkerType register(AttackMarkerType type){
        ATTACK_MARKER_TYPE_REGISTRY.put(type.id,type);
        return type;
    }

    public static AttackMarkerType getTypeOf(String name){
        return ATTACK_MARKER_TYPE_REGISTRY.getOrDefault(Util.idOf(name),DEFAULT);
    }

    public static AttackMarkerType getTypeOf(Identifier id){
        return ATTACK_MARKER_TYPE_REGISTRY.getOrDefault(id,DEFAULT);
    }

    public static void registerAttackerTypes(){
        BlockScepter.LOGGER.info("Mod Attack Marker Types Registered.");
    }
}
