package com.blockscepter.entity.type;

import com.blockscepter.Util;
import com.blockscepter.entity.ModEntityTypes;
import com.blockscepter.entity.type.attack_marker.*;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.UUID;


public class AttackMarkerEntity extends Entity {
    protected int remainingTick = -1;
    protected int v = 0;
    protected AttackMarkerType attackerType = AttackMarkerTypes.DEFAULT;
    protected UUID userID;
    protected PlayerEntity user;
    public int pastDistance=0;
    private static final TrackedData<BlockState> BLOCK_STATE =
            DataTracker.registerData(AttackMarkerEntity.class, TrackedDataHandlerRegistry.BLOCK_STATE);

    protected static final String REMAINING_TICK_NBT_KEY = "remainingTick";
    protected static final String OWNER_NBT_KEY = "Owner";
    protected static final String V_NBT_KEY = "v";
    protected static final String ATTACKER_TYPE_NBT_KEY = "attacker_type";



    public AttackMarkerEntity(EntityType<?> entityType, World world) {
        super(entityType, world);
    }

    public BlockState getBlockState() {
        return this.dataTracker.get(BLOCK_STATE);
    }
    public void setBlockState(BlockState blockState) {
        this.dataTracker.set(BLOCK_STATE,blockState);
        //this.blockState = blockState;
    }
    public void setBlockState(Block block){
        this.dataTracker.set(BLOCK_STATE,block.getDefaultState());
    }

    public CrashDetector getCrashDetector(){return this.attackerType.crashDetector;}
    public void setCrashDetector(CrashDetector isCrashed){this.attackerType.crashDetector = isCrashed;}

    public PassAction getPassAction(){return this.attackerType.passAction;}
    public void setPassAction(PassAction onPassing){this.attackerType.passAction = onPassing;}

    public CrashAction getCrashAction(){return this.attackerType.crashAction;}
    public void setCrashAction(CrashAction onCrashing){this.attackerType.crashAction = onCrashing;}

    public int getRemainingTick(){return this.remainingTick;}
    public void setRemainingTick(int remainingTick){this.remainingTick = remainingTick;}

    public UUID getUserID(){return this.userID;}
    public void setUserID(UUID userID){this.userID = userID;}
    public void setUserID(PlayerEntity user){this.userID = user.getUuid();}

    public int getV(){return this.v;}
    public void setV(int v){this.v = v;}

    public PlayerEntity getUser() {return user;}
    public void setUser(PlayerEntity user) {
        this.user = user;
        this.userID=user.getUuid();
    }

    public int getPastDistance() {return this.pastDistance;}

    public void setRotation(Vec3d rotationVec3d){
        this.setRotation((float) Util.getYawDeg(rotationVec3d), (float) Util.getPitchDeg(rotationVec3d));
    }

    public static AttackMarkerEntity spawn(
            ServerWorld world, Vec3d Pos, Vec3d rotation,int v,int remainingTick, PlayerEntity user,AttackMarkerType type
    ){
        AttackMarkerEntity attackMarker =
                ModEntityTypes.ATTACK_MARKER.create(world);
        if (attackMarker != null) {
            attackMarker.userID = user.getUuid();
            attackMarker.setUser(user);
            attackMarker.remainingTick = remainingTick;
            attackMarker.setPos(Pos.x,Pos.y,Pos.z);
            attackMarker.setRotation((float) Util.getYawDeg(rotation), (float) Util.getPitchDeg(rotation));
            attackMarker.v = v;
            attackMarker.attackerType = type;
            attackMarker.dataTracker.set(BLOCK_STATE,type.blockState);
        }
        world.spawnEntity(attackMarker);
        return attackMarker;
    }
    public static AttackMarkerEntity spawn(
            ServerWorld world, Vec3d Pos, Vec3d rotation, int v, int remainingTick, PlayerEntity user, BlockState blockState,
            CrashDetector isCrashed, PassAction onPassing, CrashAction onCrashing
    ) {
        return spawn(world,Pos,rotation,v,remainingTick,user,new AttackMarkerType(blockState,isCrashed,onPassing,onCrashing));
    }
    public static AttackMarkerEntity spawn(
            ServerWorld world, Vec3d Pos, Vec3d rotation,int v,int remainingTick, PlayerEntity user,BlockState blockState
            ) {
        return spawn(world, Pos, rotation, v, remainingTick, user,blockState, CrashDetector.EMPTY, PassAction.EMPTY, CrashAction.EMPTY);
    }
    public static AttackMarkerEntity spawn(
            ServerWorld world, Vec3d Pos, Vec3d rotation,int v,int remainingTick, PlayerEntity user,Block block
    ) {
        return spawn(world, Pos, rotation, v, remainingTick, user,block.getDefaultState());
    }


    public static AttackMarkerEntity spawn(
            ServerWorld world, Vec3d Pos, Vec3d rotation,int v,int remainingTick, PlayerEntity user
    ) {
        return spawn(world,Pos,rotation,v,remainingTick,user,Blocks.AIR.getDefaultState());
    }


    public static AttackMarkerEntity spawn(
            PlayerEntity player, double distance,int v,int remainingTick, AttackMarkerType type
    ) {
        return spawn(
                (ServerWorld) player.getWorld(),player.getEyePos().add(player.getRotationVector().multiply(distance)),
                player.getRotationVector(),v,remainingTick,player,type
        );
    }

    @Override
    public void tick(){
        if(this.remainingTick>=0)this.remainingTick--;
        boolean isCrashed = false;
        for(int i=1;i<=this.v;i++)
        {
            // discard() 只是打标记，本 tick 结束才真正移除；不加这个守卫时，
            // crash 后循环剩余迭代仍会重复执行 crashAction
            // （TNT_ATTACKER 曾一次撞击叠出最多 v 个同点 TNT）。
            if (this.isRemoved()) break;
            if (this.getCrashDetector() != null) {
                isCrashed = this.getCrashDetector().test(this) || this.remainingTick==0;
                //Util.tell(user,"now is "+(isCrashed?"crashed.":"not crashed."));
            }
            if (!isCrashed && this.getPassAction() != null) {
                this.setPosition(this.getPos().add(this.getRotationVector().normalize()));
                this.pastDistance++;
                this.getPassAction().run(this.user, this, (ServerWorld) this.getWorld());
            } else if (isCrashed && this.getCrashAction() != null) {
                this.getCrashAction().run(this.user, this, (ServerWorld) this.getWorld());
            }
        }
        if(this.remainingTick == 0)this.discard();
    }
    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(BLOCK_STATE,Blocks.AIR.getDefaultState());
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        this.setRemainingTick(nbt.getInt(REMAINING_TICK_NBT_KEY));
        this.setV(nbt.getInt(V_NBT_KEY));
        if(nbt.contains(OWNER_NBT_KEY)) {
            this.setUserID(nbt.getUuid(OWNER_NBT_KEY));
            this.user = this.getWorld().getPlayerByUuid(this.userID);
            if(this.user==null)this.discard();
        }
        this.attackerType = AttackMarkerTypes.getTypeOf(Identifier.of(nbt.getString(ATTACKER_TYPE_NBT_KEY)));
        this.dataTracker.set(BLOCK_STATE,this.attackerType.blockState);
    }
    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putInt(REMAINING_TICK_NBT_KEY,this.getRemainingTick());
        nbt.putInt(V_NBT_KEY,this.getV());
        if(this.user!=null) {
            nbt.putUuid(OWNER_NBT_KEY, this.getUserID());
        }
        nbt.putString(ATTACKER_TYPE_NBT_KEY,this.attackerType.id.toString());
    }

    public static AttackMarkerEntity spawnBlockAttacker(
            PlayerEntity player, double distance,int v,int remainingTick,Block block,float damage,
            boolean hasTrace, boolean isRemain, PassAction besideDamage, CrashAction besideRemove
    ){
        BlockState setBlock = (hasTrace ? block.getDefaultState() : Blocks.AIR.getDefaultState());
        AttackMarkerEntity attackMarker = spawn(
                (ServerWorld) player.getWorld(),player.getEyePos().add(player.getRotationVector().multiply(distance)),
                player.getRotationVector(),v,remainingTick,player,block.getDefaultState()
        );
        attackMarker.setCrashDetector(CrashDetector.crashOnBlockHarderThan(block));
        attackMarker.setPassAction((user1, attackMarker1, world1) -> {
            for(Entity entity : Util.getNearEntitiesInCube(attackMarker1,1)){
                if(entity.getUuid().equals(attackMarker1.getUserID()))continue;
                entity.damage(world1.getDamageSources().create(DamageTypes.GENERIC,user1), damage);
            }
            BlockPos lastBlockPos =
                    Util.blockPosFromVec(attackMarker1.getPos().add(attackMarker1.getRotationVector().multiply(-1)));

            world1.setBlockState(attackMarker1.getBlockPos(),setBlock);
            world1.setBlockState(lastBlockPos,setBlock);
            besideDamage.run(user1,attackMarker1,world1);
        });
        attackMarker.setCrashAction((user1, attackMarker1, world1) -> {
            besideRemove.run(user1,attackMarker1,world1);
            if(isRemain) world1.setBlockState(attackMarker1.getBlockPos(),block.getDefaultState());
            attackMarker1.discard();
        });
        return attackMarker;
    }

}
