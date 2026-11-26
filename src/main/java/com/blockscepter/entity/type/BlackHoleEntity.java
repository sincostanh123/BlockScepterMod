package com.blockscepter.entity.type;

import com.blockscepter.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.entity.*;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;


public class BlackHoleEntity extends Entity {

    private static final float attractionEntityRangeRatio = 8;
    private static final float attractionBlockRangeBonus = 10;
    private static final float attractionForceRatio = 0.5F;
    private static final float radiusEntityRatio = 0.05F;
    private static final float radiusBlockRatio = 0.0005F;
    public static final float MAX_RADIUS=40;
    private static final TrackedData<Float> RADIUS =
            DataTracker.registerData(BlackHoleEntity.class, TrackedDataHandlerRegistry.FLOAT);
    public static final TrackedData<Boolean> ACTIVE =
            DataTracker.registerData(BlackHoleEntity.class,TrackedDataHandlerRegistry.BOOLEAN);
    //public long age = 0;
    public long swallowedEntities = 0;
    public long swallowedBlocks = 0;


    public static final String SWALLOWED_ENTITIES_NBT_KEY = "swallowedEntities";
    public static final String SWALLOWED_BLOCKS_NBT_KEY = "swallowedBlocks";
    private static final String RADIUS_NBT_KEY = "radius";
    private static final String ACTIVE_NBT_KEY = "active";


    public BlackHoleEntity(EntityType<? extends BlackHoleEntity> type, World world) {
        super(type, world);
        this.setNoGravity(true);
        this.setInvulnerable(true);
        this.setRadius(1);
        this.setActive(true);
        this.setActive(false);

    }

    public float getRadius(){return this.dataTracker.get(RADIUS);}
    public void setRadius(float newRadius){this.dataTracker.set(RADIUS,Math.min(newRadius,MAX_RADIUS));}

    public boolean isActive(){return this.dataTracker.get(ACTIVE);}
    public void setActive(boolean active){this.dataTracker.set(ACTIVE,active);}

    // 重要：设置碰撞箱尺寸
    @Override
    protected Box calculateBoundingBox(){
        float halfSize = getRadius() / 2;
        return new Box(
                getX() - halfSize, getY() - halfSize, getZ() - halfSize,
                getX() + halfSize, getY() + halfSize, getZ() + halfSize
        );
    }



    @Override
    public boolean shouldRender(double distance){return true;}

    /**
     * 原版 Entity#canHit() 基类默认返回 false，准星 raycast 选不中实体
     * 就不会发送攻击包，AttackEntityCallback 也就永远不会触发。
     * 创世神模式需要左键黑洞使其消散（CreatorFuncs#attackingEntity），
     * 这里放开选中判定；伤害层面仍由 setInvulnerable(true) 保护。
     */
    @Override
    public boolean canHit(){return true;}

    @Override
    public void tick(){
        if(!this.isActive())return;
        super.tick();
        this.setFireTicks(-1);
        attractEntities();
        if(this.getWorld().isClient)return;
        this.setPosition(this.getPos().add(this.getVelocity()));

        if(this.age%20==0){
            attractBlocks();
        }
    }

    @Override
    public boolean updateMovementInFluid(TagKey<Fluid> tag, double speed){
        return false;
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        this.setRadius(nbt.getFloat(RADIUS_NBT_KEY));
        this.swallowedBlocks = nbt.getLong(SWALLOWED_BLOCKS_NBT_KEY);
        this.swallowedEntities = nbt.getLong(SWALLOWED_ENTITIES_NBT_KEY);
        this.setActive(nbt.getBoolean(ACTIVE_NBT_KEY));
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putFloat(RADIUS_NBT_KEY,this.getRadius());
        nbt.putLong(SWALLOWED_ENTITIES_NBT_KEY,this.swallowedEntities);
        nbt.putLong(SWALLOWED_BLOCKS_NBT_KEY,this.swallowedBlocks);
        nbt.putBoolean(ACTIVE_NBT_KEY,this.isActive());
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(RADIUS,1.0F);
        builder.add(ACTIVE,true);
    }


    public void grow(float bonus){
        float r = this.getRadius();
        double pow = 2;
        if(r<10)pow=1;
        else if(r<30) pow=1.5;
        float newRadius = (float) Math.pow(Math.pow(this.getRadius(),pow)+bonus,1.0/pow);
        this.setRadius(newRadius);
    }

    private void attractEntities(){
        final float radius = getRadius();
        final float attractionRange = radius * attractionEntityRangeRatio;
        // 预计算平方，范围判定无需 sqrt
        final double attractionRangeSq = (double) attractionRange * attractionRange;
        final double radiusSq = (double) radius * radius;

        Box area = new Box(
                getX() - attractionRange, getY() - attractionRange, getZ() - attractionRange,
                getX() + attractionRange, getY() + attractionRange, getZ() + attractionRange
        );
        for (Entity entity : getWorld().getOtherEntities(this, area)) {
            double distSq = entity.squaredDistanceTo(this);
            if (distSq > attractionRangeSq) continue;

            float health = 1F;
            if (entity instanceof LivingEntity living) health = living.getHealth();

            if (entity instanceof PlayerEntity player) {
                if (player.isCreative()) continue;
                if (player.getMainHandStack().isOf(ModItems.CREATION_SCEPTER)) continue;
            }

            // 只在力计算时调用一次 sqrt
            double d = Math.sqrt(distSq);
            Vec3d direction = this.getPos().subtract(entity.getPos());
            double forceScale = attractionForceRatio * radius / Math.max(d, radius);
            entity.setVelocity(entity.getMovement().add(direction.multiply(forceScale)));

            // 吞噬判定：直接用平方距离，无需重复 sqrt
            if (distSq < radiusSq) {
                switch (entity) {
                    case PlayerEntity player -> {
                        entity.damage(getWorld().getDamageSources().outOfWorld(), 5);
                        player.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 400));
                    }
                    case BlackHoleEntity blackHoleEntity -> {
                        if (radius >= blackHoleEntity.getRadius()) {
                            this.grow(blackHoleEntity.getRadius());
                            this.swallowedEntities += blackHoleEntity.swallowedEntities;
                            this.swallowedBlocks += blackHoleEntity.swallowedBlocks;
                            Vec3d velocity = this.getVelocity()
                                    .multiply(radius)
                                    .add(blackHoleEntity.getVelocity().multiply(blackHoleEntity.getRadius()))
                                    .multiply(1 / (radius + blackHoleEntity.getRadius()));
                            this.setVelocity(velocity);
                            blackHoleEntity.discard();
                        }
                    }
                    case FallingBlockEntity blockEntity -> {
                        float hardness = blockEntity.getBlockState().getBlock().getHardness();
                        this.grow((hardness >= 0 ? hardness : 80F) * radiusBlockRatio);
                        blockEntity.discard();
                        this.swallowedBlocks++;
                    }
                    default -> {
                        entity.discard();
                        this.grow(health * radiusEntityRatio);
                        this.swallowedEntities++;
                    }
                }
            }
        }
    }

    private void attractBlocks() {
        final float radius = this.getRadius();
        final double radiusSq = (double) radius * radius;
        final int range = MathHelper.floor(radius + attractionBlockRangeBonus * (1 + radius / MAX_RADIUS));
        final double rangeSq = (double) range * range;
        final BlockPos center = this.getBlockPos();
        final World world = this.getWorld();
        final int minY = world.getBottomY();
        final int maxY = minY + world.getHeight();

        for (int i = -range; i <= range; i++) {
            final long i2 = (long) i * i;
            for (int k = -range; k <= range; k++) {
                final long xzSq = i2 + (long) k * k;
                // XZ 平面剪枝：整条 Y 柱都在球外，直接跳过
                if (xzSq > rangeSq) continue;

                for (int j = -range; j <= range; j++) {
                    final double distSq = xzSq + (long) j * j;
                    if (distSq > rangeSq) continue;

                    final BlockPos pos = center.add(i, j, k);
                    final int py = pos.getY();
                    if (py < minY || py >= maxY) continue;

                    final BlockState state = world.getBlockState(pos);
                    if (state.isAir()) continue;
                    if(state.getBlock() instanceof FluidBlock fluidBlock){
                        if(state.getFluidState().getLevel()!=15)continue;
                    }

                    if (distSq < radiusSq) {
                        // 球心内：20% 概率逐块吸收
//                        if (this.random.nextDouble() >= 0.2) continue;
                        world.setBlockState(pos, Blocks.AIR.getDefaultState());
                        this.grow(state.getBlock().getHardness() * radiusBlockRatio);
                        this.swallowedBlocks++;
                    } else {
                        // 球壳外层：距离越远吸收率越低
                        final double r = Math.sqrt(distSq);
                        if (this.random.nextDouble() >= 0.2 / r) continue;
                        world.setBlockState(pos, Blocks.AIR.getDefaultState());
                        // 小黑洞优先产生坠落方块，增加视觉效果
                        float fallingChance = Math.min(1.0F, Math.max(0.5F, 2.0F / radius));
                        if (radius < 20 && this.random.nextDouble() < fallingChance) {
                            world.spawnEntity(FallingBlockEntity.spawnFromBlock(world, pos, state));
                            continue;
                        }
                        this.grow(state.getBlock().getHardness() * radiusBlockRatio);
                    }
                }
            }
        }
    }
}
