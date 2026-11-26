package com.blockscepter.entity.type;

import com.blockscepter.Util;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;

import java.util.Optional;
import java.util.UUID;

/**
 * 定向光束实体。
 * 从玩家主手沿视线方向射出的光柱，在落点产生冲击效果。
 * 光束方向由实体的 yaw/pitch 决定。
 */
public class LightBeamEntity extends Entity {

    // ---- 常量 ----
    public static final int TOTAL_LIFETIME = 3600;       // 总存活 tick 数
    public static final int FADE_IN_TICKS = 8;         // 淡入阶段
    public static final int FADE_OUT_TICKS = 12;       // 淡出阶段
    public static final int DAMAGE_INTERVAL = 4;       // 伤害间隔 tick
    public static final float BASE_DAMAGE = 12F;       // 每次伤害基数

    // ---- 跟踪数据 ----
    private static final TrackedData<Float> RADIUS =
            DataTracker.registerData(LightBeamEntity.class, TrackedDataHandlerRegistry.FLOAT);
    private static final TrackedData<Float> BEAM_LENGTH =
            DataTracker.registerData(LightBeamEntity.class, TrackedDataHandlerRegistry.FLOAT);
    private static final TrackedData<Float> INTENSITY =
            DataTracker.registerData(LightBeamEntity.class, TrackedDataHandlerRegistry.FLOAT);
    /** 发射者 UUID 走 TrackedData，服务端设置后会自动同步到客户端，供渲染器判断第一人称视角 */
    private static final TrackedData<Optional<UUID>> USER_ID =
            DataTracker.registerData(LightBeamEntity.class, TrackedDataHandlerRegistry.OPTIONAL_UUID);

    // ---- NBT keys ----
    private static final String USER_ID_NBT_KEY = "UserId";
    private static final String RADIUS_NBT_KEY = "Radius";
    private static final String LENGTH_NBT_KEY = "BeamLength";

    private Entity user;

    public LightBeamEntity(EntityType<? extends LightBeamEntity> type, World world) {
        super(type, world);
        this.setNoGravity(true);
        this.setInvulnerable(true);
        this.setFireTicks(0);
    }

    // ---- Getter / Setter ----
    public float getBeamRadius() { return this.dataTracker.get(RADIUS); }
    public void setBeamRadius(float r) { this.dataTracker.set(RADIUS, r); }

    public float getBeamLength() { return this.dataTracker.get(BEAM_LENGTH); }
    public void setBeamLength(float l) { this.dataTracker.set(BEAM_LENGTH, l); }

    /** 兼容旧接口 */
    public float getBeamHeight() { return getBeamLength(); }
    public void setBeamHeight(float h) { setBeamLength(h); }

    public float getIntensity() { return this.dataTracker.get(INTENSITY); }
    public void setIntensity(float i) { this.dataTracker.set(INTENSITY, i); }

    public UUID getUserId() {
        return this.dataTracker.get(USER_ID).orElse(null);
    }
    public void setUserId(UUID id) {
        this.dataTracker.set(USER_ID, Optional.ofNullable(id));
        this.user = Util.getEntityByUuid(this.getWorld(), id);
    }

    /** 发射者实体引用缓存；避免渲染器每帧在 ClientWorld 中做 O(n) UUID 查找 */


    public Entity getUser() {
        if (this.user != null && !this.user.isRemoved()) return this.user;
        UUID id = this.getUserId();
        if (id == null) return null;
        Entity resolved = Util.getEntityByUuid(this.getWorld(), id);
        if (resolved != null) this.user = resolved;
        return resolved;
    }
    public void setUser(Entity entity) {
        this.user = entity;
        this.setUserId(entity == null ? null : entity.getUuid());
    }
    public void updateUser(){
        if(this.user == null){
            this.user = this.getUser();
        } else if(this.user.isRemoved()){
            this.discard();
        }
    }

    /**
     * 光束方向单位向量（由实体 yaw/pitch 决定）
     */
    public Vec3d getBeamDirection() {
        return this.getRotationVector();
    }

    /**
     * 光束落点世界坐标 = 实体位置 + 方向 × 长度
     */
    public Vec3d getImpactPos() {
        return getImpactBlockResult().getPos();
    }

    public BlockHitResult getImpactBlockResult() {
        return this.getWorld().raycast(new RaycastContext(
                this.getPos(),
                this.getPos().add(getBeamDirection().multiply(getBeamLength())),
                RaycastContext.ShapeType.OUTLINE,
                RaycastContext.FluidHandling.WATER,
                this
        ));
    }

    // ---- 生命周期 ----
    @Override
    public void tick() {
        super.tick();
        this.updateUser();
        this.setPosition(this.user.getEyePos());
        this.setPitch(this.user.getPitch());
        this.setYaw(this.user.getYaw());
        // 计算当前强度 (0→1→0)
        float intensity = calculateIntensity(this.age);
        this.setIntensity(intensity);

        if (this.getWorld().isClient) return;

        // 服务端逻辑
        ServerWorld world = (ServerWorld) this.getWorld();

        // 首次生成：冲击波音效 + 落点粒子爆发
        if (this.age == 0) {
            Vec3d impact = getImpactPos();
            world.playSound(null, impact.x, impact.y, impact.z,
                    SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, SoundCategory.WEATHER,
                    2.0F, 1.4F);
            spawnImpactBurst(world, impact);
        }

        // 持续粒子效果
        if (intensity > 0.1F) {
            spawnBeamParticles(world, intensity);
        }

        // 周期性伤害（在落点区域）
        if (this.age % DAMAGE_INTERVAL == 0 && intensity > 0.3F) {
            applyDamage(world, intensity);
        }

        // 超时销毁
        if (this.age >= TOTAL_LIFETIME) {
            this.discard();
        }
    }

    /**
     * 计算当前强度：淡入 → 满强度 → 淡出
     */
    private float calculateIntensity(int age) {
        if (age < FADE_IN_TICKS) {
            return (float) age / FADE_IN_TICKS;
        } else if (age >= TOTAL_LIFETIME - FADE_OUT_TICKS) {
            return (float) (TOTAL_LIFETIME - age) / FADE_OUT_TICKS;
        }
        return 1.0F;
    }

    /**
     * 落点冲击波粒子爆发
     */
    private void spawnImpactBurst(ServerWorld world, Vec3d impact) {
        float radius = this.getBeamRadius();

        // 落点扩散球
        for (int i = 0; i < 80; i++) {
            double theta = this.random.nextDouble() * Math.PI * 2;
            double phi = this.random.nextDouble() * Math.PI;
            double dist = this.random.nextDouble() * radius * 2.5;
            double dx = Math.sin(phi) * Math.cos(theta) * dist;
            double dy = Math.cos(phi) * dist * 0.5;
            double dz = Math.sin(phi) * Math.sin(theta) * dist;
            world.spawnParticles(ParticleTypes.ELECTRIC_SPARK,
                    impact.x + dx, impact.y + dy, impact.z + dz,
                    1, 0, 0.05, 0, 0.3);
        }

        // 中心闪光
        world.spawnParticles(ParticleTypes.FLASH, impact.x, impact.y, impact.z, 1, 0, 0, 0, 0);
        // 爆炸粒子
        world.spawnParticles(ParticleTypes.EXPLOSION_EMITTER, impact.x, impact.y, impact.z, 1, 0, 0, 0, 0);
        // 火焰扩散
        world.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME,
                impact.x, impact.y, impact.z, 30, radius, radius * 0.5, radius, 0.1);
    }

    /**
     * 沿光束路径的持续粒子
     */
    private void spawnBeamParticles(ServerWorld world, float intensity) {
        Vec3d origin = this.getPos();
        Vec3d dir = getBeamDirection();
        float radius = this.getBeamRadius();
        float length = this.getBeamLength();
        int count = (int) (8 * intensity);

        // 沿光束路径散布粒子
        for (int i = 0; i < count; i++) {
            double t = this.random.nextDouble()*0.9+0.1; // 路径参数 [0,1]
            double angle = this.random.nextDouble() * Math.PI * 2;
            double r = this.random.nextDouble() * radius * 0.5;
            // 在光束轴线上取点，然后加径向偏移
            double px = origin.x + dir.x * length * t + Math.cos(angle) * r;
            double py = origin.y + dir.y * length * t + Math.sin(angle) * r;
            double pz = origin.z + dir.z * length * t + Math.cos(angle + 1.0) * r;
            world.spawnParticles(ParticleTypes.END_ROD,
                    px, py, pz, 1, 0, 0.1, 0, 0.01);
        }

        // 落点环绕火花
        if (this.age % 2 == 0) {
            Vec3d impact = getImpactPos();
            for (int i = 0; i < (int) (6 * intensity); i++) {
                double angle = this.random.nextDouble() * Math.PI * 2;
                double r = radius * (0.8 + this.random.nextDouble() * 0.5);
                world.spawnParticles(ParticleTypes.DRAGON_BREATH,
                        impact.x + Math.cos(angle) * r,
                        impact.y + (this.random.nextDouble() - 0.5) * r,
                        impact.z + Math.sin(angle) * r,
                        1, 0.05, 0.05, 0.05, 0.02);
            }
        }
    }

    /**
     * 在光束落点区域对实体造成伤害
     */
    private void applyDamage(ServerWorld world, float intensity) {
        float radius = this.getBeamRadius();
        Vec3d impact = getImpactPos();
        Box box = new Box(
                impact.x - radius, impact.y - radius, impact.z - radius,
                impact.x + radius, impact.y + radius, impact.z + radius
        );
        float damage = BASE_DAMAGE * intensity;

        for (Entity entity : world.getOtherEntities(this, box)) {
            if (entity instanceof PlayerEntity player && player.getUuid().equals(this.getUserId())) continue;
            if (entity instanceof LivingEntity) {
                entity.damage(world.getDamageSources().create(DamageTypes.LIGHTNING_BOLT, this), damage);
            }
        }
    }

    // ---- 碰撞箱 ----
    /**
     * 包围盒覆盖从发射点到落点的完整光柱路径，
     * 确保视锥检测能正确判断光束是否与视野交叉。
     */
    @Override
    protected Box calculateBoundingBox() {
        float half = this.getBeamRadius();
        Vec3d origin = this.getPos();
        Vec3d impact = getImpactPos();
        double minX = Math.min(origin.x, impact.x) - half;
        double minY = Math.min(origin.y, impact.y) - half;
        double minZ = Math.min(origin.z, impact.z) - half;
        double maxX = Math.max(origin.x, impact.x) + half;
        double maxY = Math.max(origin.y, impact.y) + half;
        double maxZ = Math.max(origin.z, impact.z) + half;
        return new Box(minX, minY, minZ, maxX, maxY, maxZ);
    }

    /**
     * 跳过基于距离的渲染剔除，配合扩展的包围盒使光束只要进入视锥就渲染。
     */
    @Override
    public boolean shouldRender(double distance) { return true; }

    // ---- 数据跟踪 ----
    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(RADIUS, 2.0F);
        builder.add(BEAM_LENGTH, 30.0F);
        builder.add(INTENSITY, 0.0F);
        builder.add(USER_ID, Optional.empty());
    }

    // ---- NBT ----
    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        if (nbt.containsUuid(USER_ID_NBT_KEY)) {
            this.setUserId(nbt.getUuid(USER_ID_NBT_KEY));
        }
        this.setBeamRadius(nbt.getFloat(RADIUS_NBT_KEY));
        this.setBeamLength(nbt.getFloat(LENGTH_NBT_KEY));
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        UUID id = this.getUserId();
        if (id != null) nbt.putUuid(USER_ID_NBT_KEY, id);
        nbt.putFloat(RADIUS_NBT_KEY, this.getBeamRadius());
        nbt.putFloat(LENGTH_NBT_KEY, this.getBeamLength());
    }

    // ---- 静态生成方法 ----
    public static LightBeamEntity spawn(ServerWorld world, Vec3d pos, float radius,
                                        float yaw, float pitch, float length, PlayerEntity user) {
        LightBeamEntity beam = new LightBeamEntity(
                com.blockscepter.entity.ModEntityTypes.LIGHT_BEAM, world);
        beam.setPosition(pos.x, pos.y, pos.z);
        beam.setYaw(yaw);
        beam.setPitch(pitch);
        beam.setBeamRadius(radius);
        beam.setBeamLength(length);
        beam.setUserId(user.getUuid());
        world.spawnEntity(beam);
        return beam;
    }

    /** 兼容旧调用 */
    public static LightBeamEntity spawn(ServerWorld world, Vec3d pos, float radius, PlayerEntity user) {
        return spawn(world, pos, radius, user.getYaw(), user.getPitch(), 30.0F, user);
    }
}
