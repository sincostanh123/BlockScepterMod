package com.blockscepter;

import com.blockscepter.effect.ModStatusEffects;
import com.blockscepter.item.ModItems;
import com.blockscepter.tags.ModBlockTags;
import com.mojang.authlib.GameProfile;
import net.minecraft.advancement.*;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.function.CommandFunction;
import net.minecraft.server.function.CommandFunctionManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Uuids;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.StreamSupport;

public class Util {

    public static void registerConstants(){}

    public static final Identifier USELESS_ID = Identifier.of("textures/block/stone.png");
    public static final Set<RegistryEntry<StatusEffect>> NEGATIVE_EFFECTS = new HashSet<>();
    static{
        NEGATIVE_EFFECTS.add(StatusEffects.INSTANT_DAMAGE);
        NEGATIVE_EFFECTS.add(StatusEffects.POISON);
        NEGATIVE_EFFECTS.add(StatusEffects.DARKNESS);
        NEGATIVE_EFFECTS.add(StatusEffects.SLOWNESS);
        NEGATIVE_EFFECTS.add(StatusEffects.BLINDNESS);
        NEGATIVE_EFFECTS.add(StatusEffects.NAUSEA);
        NEGATIVE_EFFECTS.add(StatusEffects.HUNGER);
        NEGATIVE_EFFECTS.add(StatusEffects.WEAKNESS);
        NEGATIVE_EFFECTS.add(StatusEffects.WITHER);
        NEGATIVE_EFFECTS.add(StatusEffects.UNLUCK);
        NEGATIVE_EFFECTS.add(StatusEffects.MINING_FATIGUE);
        NEGATIVE_EFFECTS.add(StatusEffects.LEVITATION);
    }
    public static final Set<RegistryEntry<StatusEffect>> POSITIVE_EFFECTS = new HashSet<>();
    static{
        POSITIVE_EFFECTS.add(StatusEffects.SPEED);
        POSITIVE_EFFECTS.add(StatusEffects.HASTE);
        POSITIVE_EFFECTS.add(StatusEffects.STRENGTH);
        POSITIVE_EFFECTS.add(StatusEffects.JUMP_BOOST);
        POSITIVE_EFFECTS.add(StatusEffects.INSTANT_HEALTH);
        POSITIVE_EFFECTS.add(StatusEffects.REGENERATION);
        POSITIVE_EFFECTS.add(StatusEffects.RESISTANCE);
        POSITIVE_EFFECTS.add(StatusEffects.FIRE_RESISTANCE);
        POSITIVE_EFFECTS.add(StatusEffects.WATER_BREATHING);
//        POSITIVE_EFFECTS.add(StatusEffects.INVISIBILITY);
        POSITIVE_EFFECTS.add(StatusEffects.NIGHT_VISION);
        POSITIVE_EFFECTS.add(StatusEffects.HEALTH_BOOST);
        POSITIVE_EFFECTS.add(StatusEffects.ABSORPTION);
        POSITIVE_EFFECTS.add(StatusEffects.SATURATION);
        POSITIVE_EFFECTS.add(StatusEffects.LUCK);
        POSITIVE_EFFECTS.add(StatusEffects.SLOW_FALLING);
        POSITIVE_EFFECTS.add(StatusEffects.CONDUIT_POWER);
        POSITIVE_EFFECTS.add(StatusEffects.DOLPHINS_GRACE);
        POSITIVE_EFFECTS.add(StatusEffects.HERO_OF_THE_VILLAGE);
        POSITIVE_EFFECTS.add(ModStatusEffects.ARMOR);
        POSITIVE_EFFECTS.add(ModStatusEffects.BLESSING);
    }

    public static final Map<Item,Double> WEAPON_BONUS_DAMAGE = new HashMap<>();
    static {
        WEAPON_BONUS_DAMAGE.put(Items.WOODEN_SWORD,3D);
        WEAPON_BONUS_DAMAGE.put(Items.STONE_SWORD,4D);
        WEAPON_BONUS_DAMAGE.put(Items.IRON_SWORD,5D);
        WEAPON_BONUS_DAMAGE.put(Items.GOLDEN_SWORD,3D);
        WEAPON_BONUS_DAMAGE.put(Items.DIAMOND_SWORD,6D);
        WEAPON_BONUS_DAMAGE.put(Items.NETHERITE_SWORD,7D);
        WEAPON_BONUS_DAMAGE.put(ModItems.NETHERITE_SPEAR,25D);
    }

    public static final ItemStack HEROBRINE_HEAD = new ItemStack(Items.PLAYER_HEAD);
    static {
        GameProfile profile = new GameProfile(UUID.fromString("d6894c30-15e9-4bba-a9b2-9f071a46e6b3"),"MHF_Herobrine");
        ProfileComponent profileComponent = new ProfileComponent(profile);
        HEROBRINE_HEAD.set(DataComponentTypes.PROFILE,profileComponent);
    }

    public static void playSound(PlayerEntity player, SoundEvent sound){
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        world.playSound(null,player.getX(),player.getY(),player.getZ(),sound, SoundCategory.PLAYERS);
    }
    public static void playSound(PlayerEntity player,RegistryEntry<SoundEvent> sound){
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        world.playSound(null,player.getX(),player.getY(),player.getZ(),sound,SoundCategory.PLAYERS,1,1);
    }

    public static Identifier idOf(String path){
        return Identifier.of(BlockScepter.MOD_ID,path);
    }

    public static void tell(PlayerEntity player, Object text){
        if(player==null){
            BlockScepter.LOGGER.warn("Null Pointer To Listener!");
            return;
        }
        player.sendMessage(Text.of(text.toString()));
    }

    public static float getPitchDeg(Vec3d rotation){
        Vec3d norRotation = rotation.normalize();
        return (float) (-180.0D/Math.PI * Math.asin(norRotation.getY()));
    }
    public static float getYawDeg(Vec3d rotation){
        Vec3d dir = rotation.normalize();
        double dHorizon = Math.sqrt(dir.x*dir.x + dir.z*dir.z);
        if(dHorizon < 1e-9)return 0;
        if(dir.x>0){ return (float) (-180.0D/Math.PI * Math.acos(dir.z/dHorizon));}
        else {return (float) (180.0D/Math.PI * Math.acos(dir.z/dHorizon));}
    }

    public static Vec3d rotVecFromDeg(float pitch,float yaw){
        float pitchRad = (float) (pitch * Math.PI/180);
        float yawRad = (float) (yaw * Math.PI/180);
        return new Vec3d(
                - Math.sin(yawRad) * Math.cos(pitchRad),
                - Math.sin(pitchRad),
                Math.cos(pitchRad) * Math.cos(yawRad)
        );
    }
    public static Vec3d rotVecFromRad(float pitch,float yaw){
        return new Vec3d(
                - Math.sin(yaw) * Math.cos(pitch),
                - Math.sin(pitch),
                Math.cos(pitch) * Math.cos(yaw)
        );
    }

    public static void executeFunction(Entity user, String functionPath, boolean isOutput){
        //function path should NOT contain "function/" ".mcfunction" or "blockscepter:"
        MinecraftServer server = user.getServer();
        if(server==null) return;
        boolean wasOutput = server.getGameRules().get(GameRules.SEND_COMMAND_FEEDBACK).get();
        server.getGameRules().get(GameRules.SEND_COMMAND_FEEDBACK).set(isOutput,server);

        CommandFunctionManager functionManager = server.getCommandFunctionManager();
        Identifier functionId = Identifier.of(functionPath);
        ServerCommandSource commandSource = user.getCommandSource().withLevel(4).withEntity(user);

        try{
            Optional<CommandFunction<ServerCommandSource>> function = functionManager.getFunction(functionId);
            if(function.isPresent()){
                functionManager.execute(function.get(),commandSource);
            }else{
                if(user instanceof PlayerEntity player){
                    Util.tell(player,"function: \""+functionId.toString()+"\" cannot be found.");
                }
            }
        } catch (Exception e){
            user.sendMessage(Text.literal("执行函数时出错: " + e.getMessage()));
        }
        server.getGameRules().get(GameRules.SEND_COMMAND_FEEDBACK).set(wasOutput,server);
    }
    public static void executeFunction(Entity user, String functionPath){
        executeFunction(user,functionPath,false);
    }

    public static void executeCommand(Entity user,String command,boolean isOutput){
        if(user.getWorld().isClient)return;
        MinecraftServer server = user.getServer();
        if(server==null)return;

        boolean wasOutput = server.getGameRules().get(GameRules.SEND_COMMAND_FEEDBACK).get();
        server.getGameRules().get(GameRules.SEND_COMMAND_FEEDBACK).set(isOutput,server);

        ServerCommandSource source = user.getCommandSource();
        server.getCommandManager().executeWithPrefix(source,command);
        server.getGameRules().get(GameRules.SEND_COMMAND_FEEDBACK).set(wasOutput,server);
    }
    public static void executeCommand(Entity user,String command){
        executeCommand(user,command,false);
    }
    public static void executeCommand(MinecraftServer server, String command,boolean isOutput){
        if(server==null)return;

        boolean wasOutput = server.getGameRules().get(GameRules.SEND_COMMAND_FEEDBACK).get();
        server.getGameRules().get(GameRules.SEND_COMMAND_FEEDBACK).set(isOutput,server);

        ServerCommandSource source = server.getCommandSource();
        server.getCommandManager().executeWithPrefix(source,command);
        server.getGameRules().get(GameRules.SEND_COMMAND_FEEDBACK).set(wasOutput,server);
    }
    public static void executeCommand(MinecraftServer server, String command){
        executeCommand(server, command,false);
    }


    public static void setPosAndV(Entity projectile, Entity shooter, double d, double v){
        projectile.setPosition(shooter.getEyePos().add(shooter.getRotationVector().multiply(d)));
        projectile.setVelocity(shooter.getRotationVector().multiply(v));
    }

    public static BlockPos blockPosFromVec(Vec3d pos){
        return new BlockPos(MathHelper.floor(pos.x),MathHelper.floor(pos.y),MathHelper.floor(pos.z));
    }

    public static Vec3d vecFromBlockPos(BlockPos blockPos){
        return new Vec3d((double)blockPos.getX(), (double)blockPos.getY(), (double) blockPos.getZ());
    }

    public static BlockPos getStaringBlock(Entity entity,float range){
        Vec3d pos = entity.getEyePos();
        BlockPos staringPos = blockPosFromVec(pos);
        for(float i=0;i<range;i+=0.2F){
            staringPos = blockPosFromVec(pos.add(entity.getRotationVector().multiply(i)));
            if(!entity.getWorld().getBlockState(staringPos).isIn(ModBlockTags.AIR))break;
        }
        return staringPos;
//        HitResult result = entity.raycast(range,1,false);
//        if(result instanceof BlockHitResult blockHitResult){
//            return blockHitResult.getBlockPos();
//        }
//        return BlockPos.ofFloored(entity.getEyePos().add(entity.getRotationVector().multiply(range)));
    }

    /**
     * 1.21.1 的 {@link Entity#raycast(double, float, boolean)} 只做方块射线（内部直接调
     * {@code World.raycast} 返回 BlockHitResult，那个 boolean 是 includeFluids 而非"包含实体"），
     * 因此对准实体也只会返回方块。服务端没有内置的含实体射线 API（EntityUtil/EntityRaycastContext
     * 是 1.21.5+ 才有的），所以这里自行实现：
     * 先用方块射线限定射程（避免隔墙命中），再对射线段做 ray-AABB 相交，返回最近命中的实体。
     *
     * @param shooter     射线发出者（自身会被自动排除）
     * @param maxDistance 最大射程
     * @param tickDelta   插值帧
     * @param filter      实体过滤条件
     * @return 命中的最近实体，未命中返回 null
     */
    public static Entity getTargetEntity(Entity shooter, double maxDistance, float tickDelta, Predicate<Entity> filter){
        World world = shooter.getWorld();
        Vec3d start = shooter.getCameraPosVec(tickDelta);
        Vec3d rotation = shooter.getRotationVec(tickDelta);
        double rotationLength = rotation.length();
        if(rotationLength < 1.0E-8)return null;
        Vec3d direction = rotation.multiply(1.0 / rotationLength);

        //用方块射线限定实际射程，避免穿墙命中远处的实体
        double reach = maxDistance;
        HitResult blockHit = shooter.raycast(maxDistance, tickDelta, false);
        if(blockHit != null && blockHit.getType() == HitResult.Type.BLOCK){
            double blockDistance = start.distanceTo(blockHit.getPos());
            if(blockDistance < reach)reach = blockDistance;
        }
        Vec3d end = start.add(direction.multiply(reach));

        Entity closest = null;
        double closestT = Double.MAX_VALUE;
        double[] tOut = new double[1];
        //射线段的轴对齐包围盒内的实体才可能命中，再逐一做精确 ray-AABB 相交
        for(Entity entity : world.getOtherEntities(shooter, new Box(start, end), filter)){
            if(!entity.isAlive() || entity.isSpectator())continue;
            if(rayBoxIntersection(start, end, entity.getBoundingBox(), tOut)){
                double t = tOut[0];
                if(t >= 0 && t < closestT){
                    closestT = t;
                    closest = entity;
                }
            }
        }
        return closest;
    }

    /**
     * 射线段 start->end 与轴对齐包围盒 box 的相交检测（slab 方法）。
     * 命中时把入射参数 t（0~1，0 为 start）写入 tOut 并返回 true。
     */
    private static boolean rayBoxIntersection(Vec3d start, Vec3d end, Box box, double[] tOut){
        double tMin = 0.0;
        double tMax = 1.0;
        double[] origin = {start.getX(), start.getY(), start.getZ()};
        double[] delta = {end.getX() - start.getX(), end.getY() - start.getY(), end.getZ() - start.getZ()};
        double[] mins = {box.minX, box.minY, box.minZ};
        double[] maxs = {box.maxX, box.maxY, box.maxZ};
        for(int axis = 0; axis < 3; axis++){
            double s = origin[axis];
            double d = delta[axis];
            if(Math.abs(d) < 1.0E-8){
                //与该轴平行：若起点不在 slab 内则不相交
                if(s < mins[axis] || s > maxs[axis])return false;
            }else{
                double t1 = (mins[axis] - s) / d;
                double t2 = (maxs[axis] - s) / d;
                if(t1 > t2){
                    double temp = t1;
                    t1 = t2;
                    t2 = temp;
                }
                tMin = Math.max(tMin, t1);
                tMax = Math.min(tMax, t2);
                if(tMin > tMax)return false;
            }
        }
        tOut[0] = tMin;
        return true;
    }

    public static Entity getTargetEntity(Entity shooter, double maxDistance, float tickDelta){
        return getTargetEntity(shooter, maxDistance, tickDelta, entity -> true);
    }

    public static List<Entity> getNearEntitiesInCube(Entity entity, double size, Predicate<Entity> predicate){
        Box box = new Box(
                entity.getX()-size/2,entity.getY()-size/2,entity.getZ()-size/2,
                entity.getX()+size/2,entity.getY()+size/2,entity.getZ()+size/2);
        return entity.getWorld().getOtherEntities(entity,box,predicate);
    }
    public static List<Entity> getNearEntitiesInCube(Entity entity, double size){
        return getNearEntitiesInCube(entity,size,entity1 -> true);
    }
    public static List<Entity> getNearEntitiesInBall(Entity entity, double radius, Predicate<Entity> predicate){
        return getNearEntitiesInCube(entity,2*radius,entity1 -> predicate.test(entity1) && entity1.distanceTo(entity) <= radius);
    }
    public static List<Entity> getNearEntitiesInBall(Entity entity, double radius){
        return getNearEntitiesInBall(entity,radius,entity1 -> true);
    }


    public static void clearNegativeEffect(LivingEntity entity){
        Collection<StatusEffectInstance> effects = entity.getStatusEffects();
        if(effects.isEmpty()) return;
        for(StatusEffectInstance effect : effects){
            if(!effect.getEffectType().value().isBeneficial()){
                entity.removeStatusEffect(effect.getEffectType());
            }
        }
    }


    public static Box Box(Vec3d pos,double rx,double ry,double rz){
        return new Box(pos.x-rx,pos.y-ry,pos.z-rz,pos.x+rx,pos.y+ry,pos.z+rz);
    }

    public static void triggerAdvancement(ServerPlayerEntity player, Identifier advancementID, String criteriaName){
        if(player.getWorld().isClient)return;
        MinecraftServer server = player.getServer();
        if(server==null)return;
        AdvancementManager advancementManager = server.getAdvancementLoader().getManager();
        PlacedAdvancement placedAdvancement = advancementManager.get(advancementID);
        if(placedAdvancement==null)return;
        AdvancementEntry advancementEntry = placedAdvancement.getAdvancementEntry();
        //if(advancementEntry==null)return;
        AdvancementProgress advancementProgress = player.getAdvancementTracker().getProgress(advancementEntry);
        boolean hasCriteria = StreamSupport.stream(advancementProgress.getUnobtainedCriteria().spliterator(),false)
                .anyMatch(name -> name.equals(criteriaName));
        if(!advancementProgress.isDone() && hasCriteria) {
            player.getAdvancementTracker().grantCriterion(advancementEntry,criteriaName);
        }
    }

    public static float calculateDamage(LivingEntity source,ItemStack itemStack,LivingEntity target, boolean isCriticalHit){
        ServerWorld world = (ServerWorld) source.getWorld();
        double damage = source.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
        damage+=WEAPON_BONUS_DAMAGE.getOrDefault(itemStack.getItem(),0D);
        if(isCriticalHit) damage*=1.5;
        damage = EnchantmentHelper.getDamage(
                (ServerWorld) source.getWorld(),itemStack, target, world.getDamageSources().generic(),(float)damage
        );
        return (float)damage;
    }

    public static BlockPos getHighestBlock(World world, BlockPos pos){
        for(int z=-64;z<300;z++){
            if(!world.getBlockState(pos.up(z)).isOf(Blocks.AIR))return pos.up(z);
        }
        return pos;
    }

    public static String uuidToIntArrayString(UUID uuid){
        StringBuilder stringBuilder = new StringBuilder();
        int[] uuidIntArray = Uuids.toIntArray(uuid);
        stringBuilder.append("[I;").append(uuidIntArray[0]).append(",").append(uuidIntArray[1]).append(",").append(uuidIntArray[2])
                .append(",").append(uuidIntArray[3]).append("]");
        return stringBuilder.toString();
    }

    public static Vec3d absVecFromRelativeVec(Vec3d origin, Vec3d rotationVec, Vec3d relativeVec){
        return relativeVec
                .rotateX(-(float) getPitchDeg(rotationVec) * MathHelper.RADIANS_PER_DEGREE)
                .rotateY(-(float) getYawDeg(rotationVec) * MathHelper.RADIANS_PER_DEGREE)
                .add(origin);
    }

    public static Vec3d frontOfEyes(Entity entity, double distance){
        return entity.getEyePos().add(entity.getRotationVector().multiply(distance));
    }

    public static RegistryEntry<Enchantment> getEnchantmentEntry(RegistryKey<Enchantment> key, World world){
        Registry<Enchantment> enchantmentRegistry = world.getRegistryManager().get(RegistryKeys.ENCHANTMENT);
        if(enchantmentRegistry!=null) {
            Optional<RegistryEntry.Reference<Enchantment>> enchantmentReference = enchantmentRegistry.getEntry(key);
            if (enchantmentReference.isPresent()) {
                return enchantmentReference.get();
            }
        }
        return null;
    }
    public static void enchantItemStack(ItemStack item, RegistryKey<Enchantment> enchantment, int level, World world){
        item.addEnchantment(getEnchantmentEntry(enchantment, world),level);
    }
    public static Entity getEntityByUuid(World world,UUID uuid){
        if(world.isClient){
            List<Entity> targets = new ArrayList<>();
            ClientWorld clientWorld = (ClientWorld) world;
            clientWorld.getEntities().forEach(entity -> {
                if(entity.getUuid().equals(uuid))
                    targets.add(entity);
            });
            if(targets.isEmpty()){
               return null;
            }else {
                return targets.getFirst();
            }
        }else {
            ServerWorld serverWorld = (ServerWorld) world;
            return serverWorld.getEntity(uuid);
        }
    }
    public static boolean isBlockTouchBall(BlockPos blockPos, Vec3d center, double r){
        Vec3d relativeBlockCenter = blockPos.toCenterPos().subtract(center);
        Vec3d nearestVertex = new Vec3d(nearestCoordination(relativeBlockCenter.x),nearestCoordination(relativeBlockCenter.getY()),nearestCoordination(relativeBlockCenter.z));
        return nearestVertex.length()<=r;
    }
    private static double nearestCoordination(double x) {
        if (x > 0.5) {
            return x - 0.5;
        } else if (x >= -0.5) {
            return 0;
        } else {
            return x + 0.5;
        }
    }

    public static void logStackTrace(){
        try{
            throw new Exception("This is a test exception");
        } catch (Exception e) {
            BlockScepter.LOGGER.error("Test Exception",e);
        }
    }

    public static void log(String message){
        BlockScepter.LOGGER.info(message);
    }

    public static void testSpeed(Runnable runnable){
        long startTime = System.nanoTime();
        runnable.run();
        long endTime = System.nanoTime();
        BlockScepter.LOGGER.info("Test Speed: "+(endTime-startTime)/1.0e6+"ms");
    }

}
