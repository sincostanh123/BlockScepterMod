package com.blockscepter.entity.type.attack_marker;

import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.ItemAttackerEntity;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageTypes;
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
    public static final AttackMarkerType WEAPON_MARKER = register("weapon_marker",CrashDetector.CRASH_ON_BLOCK, ItemAttackerEntity.WEAPON_ON_PASSING_FUNC,CrashAction.REMOVE);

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
            AttackMarkerType.blockAttacker(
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
            )
    );
    //attackMarker1 ->
    //                    CrashDetector.crashOnBlockHarderThan(0.1).test(attackMarker1) && !CrashDetector.crashOnBlockOf(Blocks.WATER).test(attackMarker1)
    //                            || CrashDetector.CRASH_ON_ENTITY.test(attackMarker1)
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
            CrashDetector.crashOnBlockHarderThan(2.01),
            ((user, attackMarker1, world1)->{
                int pastTick = 15 - attackMarker1.getRemainingTick();
                world1.spawnParticles(ParticleTypes.FLAME,attackMarker1.getX(),attackMarker1.getY(),attackMarker1.getZ()
                        ,50+pastTick*10,1.5+pastTick*0.1,1.5+pastTick*0.1,1.5+pastTick*0.1,0.07
                );
                for(Entity entity:Util.getNearEntitiesInCube(attackMarker1,2+pastTick*0.1)){
                    if(entity.getUuid().equals(attackMarker1.getUserID()))continue;
                    entity.damage(world1.getDamageSources().create(DamageTypes.GENERIC,user),25-pastTick);
                    entity.setFireTicks(1200);
                    Vec3d motion = (entity.getPos().subtract(user.getPos())).normalize().multiply(1);
                    entity.setVelocity(motion);
                }
                for(int i=-1;i<=1;i++){
                    for(int j=-1;j<=1;j++){
                        for(int k=-1;k<=1;k++){
                            if(world1.getBlockState(attackMarker1.getBlockPos().add(i,j,k)).isIn(ModBlockTags.AIR)){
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
            CrashDetector.CRASH_ON_BLOCK,
            PassAction.EMPTY,
            (user, attacker, world) -> {
                world.createExplosion(attacker,attacker.getX(),attacker.getY(),attacker.getZ(),3, World.ExplosionSourceType.MOB);
                attacker.discard();
            }
    );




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
