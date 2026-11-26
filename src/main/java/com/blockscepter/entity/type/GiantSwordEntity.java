package com.blockscepter.entity.type;

import com.blockscepter.Util;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.UUID;

public class GiantSwordEntity extends Entity {

    private PlayerEntity user;
    private UUID userID;
    private final RelativeCoordinateSystem relativeCoordinate = new RelativeCoordinateSystem();
    private float presetPitch;
    public static final double LIFE_TIME = 15;

    public static final String USER_NBT_KEY = "Owner";


    public UUID getUserID() {return userID;}
    public PlayerEntity getUser(){return this.user;}
    public void setUser(PlayerEntity player) {
        this.user = player;
        this.userID = player.getUuid();
    }

    public void setPresetRotation(Vec3d rotationVec){
        this.setRotation((float) Util.getYawDeg(rotationVec), (float) Util.getPitchDeg(rotationVec) - 90);
        this.presetPitch = (float) Util.getPitchDeg(rotationVec);
    }

    @Override
    public void tick(){
        if(this.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) getWorld();
        for(int i=0;i<3;i++){
            this.setPitch(this.rotatePitch((this.age + i/3.0) / LIFE_TIME));
            this.updateRelativeCoordinate();
            destroyBlockAndEntity();
        }
        if(this.age>=LIFE_TIME)this.discard();
    }


    public GiantSwordEntity(EntityType<?> type, World world) {
        super(type, world);
    }

    @Override
    public Box calculateBoundingBox(){
        return new Box(getX()-SwordModel.HALF_THICKNESS,getY()-SwordModel.HALF_WIDTH,getZ()-SwordModel.BACK_LENGTH,
                getX()+SwordModel.HALF_THICKNESS,getY()+SwordModel.HALF_WIDTH,getZ()+SwordModel.FORMER_LENGTH);
    }

    @Override
    public boolean shouldRender(double distance){return true;}


    @Override
    protected void initDataTracker(DataTracker.Builder builder) {}

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        this.userID = nbt.getUuid(USER_NBT_KEY);
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putUuid(USER_NBT_KEY,this.userID);
    }



    public void updateRelativeCoordinate(){
        this.relativeCoordinate.origin = Util.absVecFromRelativeVec(this.getPos(),this.getRotationVector(),
                new Vec3d(-SwordModel.HALF_THICKNESS,-SwordModel.HALF_WIDTH,-SwordModel.BACK_LENGTH));
        this.relativeCoordinate.relativeX = Util.absVecFromRelativeVec(Vec3d.ZERO,this.getRotationVector(), new Vec3d(1,0,0));
        this.relativeCoordinate.relativeY = Util.absVecFromRelativeVec(Vec3d.ZERO,this.getRotationVector(), new Vec3d(0,1,0));
        this.relativeCoordinate.relativeZ = Util.absVecFromRelativeVec(Vec3d.ZERO,this.getRotationVector(), new Vec3d(0,0,1));
    }

    public void destroyBlockAndEntity(){
        BlockPos corner1 = Util.blockPosFromVec(this.getPos().add(-SwordModel.FORMER_LENGTH-1,-SwordModel.FORMER_LENGTH-1,-SwordModel.FORMER_LENGTH-1));
        BlockPos corner2 = Util.blockPosFromVec(this.getPos().add(SwordModel.FORMER_LENGTH+1,SwordModel.FORMER_LENGTH+1,SwordModel.FORMER_LENGTH+1));
        Box box = new Box(corner1.getX(),corner1.getY(),corner1.getZ(),corner2.getX(),corner2.getY(),corner2.getZ());

        int counter=0;
        for(BlockPos blockPos : BlockPos.iterate(corner1,corner2)){
            BlockState blockState = this.getWorld().getBlockState(blockPos);
            if(blockState.isAir() || blockState.isIn(ModBlockTags.UNBREAKABLE_BLOCK))continue;
            if(this.isInModel(blockPos.toCenterPos(),true)) {
                getWorld().breakBlock(blockPos,true,this.user);
                counter++;
            }
        }

        for(Entity entity : getWorld().getOtherEntities(this,box)){
            if(entity.getUuid().equals(this.userID))continue;
            if(this.isInModel(entity.getPos(),false) || this.isInModel(entity.getEyePos(),false)) {
                entity.damage(getWorld().getDamageSources().create(DamageTypes.GENERIC,this.user),100);
            }
        }

    }

    public boolean isInModel(Vec3d point, boolean isBlock){
        Vec3d distance = point.subtract(this.relativeCoordinate.origin);
        double x = distance.dotProduct(this.relativeCoordinate.relativeX);
        double y = distance.dotProduct(this.relativeCoordinate.relativeY);
        double z = distance.dotProduct(this.relativeCoordinate.relativeZ);
        if(isBlock){
            return (x < SwordModel.THICKNESS+0.5 && x > -0.5)
                    && (y < SwordModel.WIDTH+1.5 && y > -1.5)
                    && (z < SwordModel.LENGTH+0.5 && z > -0.5);
        }else {
            return (x < SwordModel.THICKNESS+1 && x > -1)
                    && (y < SwordModel.WIDTH+1.5 && y > -1.5)
                    && (z < SwordModel.LENGTH+0.5 && z > -0.5);
        }
    }

    public float rotatePitch(double delta){
        double out = ( 1 + Math.sin(Math.PI * (delta - 0.5))) / 2;
        return (float) (out * 270 + this.presetPitch - 90);
    }

    public static class SwordModel{
        public static final double HALF_THICKNESS = 0.5;
        public static final double HALF_WIDTH = 1.5;
        public static final double FORMER_LENGTH = 11;
        public static final double BACK_LENGTH = 2;

        public static final double THICKNESS = 2 * HALF_THICKNESS;
        public static final double WIDTH = 2 * HALF_THICKNESS;
        public static final double LENGTH = FORMER_LENGTH + BACK_LENGTH;
    }

    public static class RelativeCoordinateSystem {
        public Vec3d origin;
        public Vec3d relativeX;
        public Vec3d relativeY;
        public Vec3d relativeZ;

        public Vec3d of(double x, double y, double z) {
            return origin.add(relativeX.multiply(x)).add(relativeY.multiply(y)).add(relativeZ.multiply(z));
        }

        public Vec3d of(Vec3d vec){
            return of(vec.x,vec.y,vec.z);
        }

    }

}
