package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

//对应数据包 scepter_use/oak_log 与 scepter_use/jungle_log：
//向注视点（15 格内）执行 place feature 放置树，撒肥粒子并把附近实体抬走防止埋入树中
public abstract class TreePlaceFunc extends ScepterFunc {
    protected abstract String featureId();
    protected abstract double liftHeight();

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        MinecraftServer server = player.getServer();
        if(server == null)return;
        BlockPos staringPos = Util.getStaringBlock(player,15);
        if(!world.getBlockState(staringPos).isIn(ModBlockTags.AIR)
                && !world.getBlockState(staringPos).isIn(ModBlockTags.UNBREAKABLE_BLOCK)){
            //与数据包一致：place feature minecraft:<id> ~ ~1 ~（以注视方块上方为原点）
            Util.executeCommand(server,"place feature minecraft:"+featureId()
                    +" "+staringPos.getX()+" "+(staringPos.getY()+1)+" "+staringPos.getZ());
            world.spawnParticles(ParticleTypes.COMPOSTER,
                    staringPos.getX()+0.5,staringPos.getY()+0.5,staringPos.getZ()+0.5,40,1,1,1,0);
            Box box = new Box(staringPos).expand(1.6);
            for(Entity entity:world.getOtherEntities(null,box)){
                if(entity.squaredDistanceTo(Util.vecFromBlockPos(staringPos).add(0.5,0.5,0.5)) <= 1.6*1.6){
                    Vec3d target = entity.getPos().add(0,liftHeight(),0);
                    entity.teleport(world,target.x,target.y,target.z,java.util.Set.of(),entity.getYaw(),entity.getPitch());
                    entity.addVelocity(0,1,0);
                }
            }
        }
        Util.playSound(player, SoundEvents.ITEM_BONE_MEAL_USE);
    }

    @Override
    public int getCd(){return 15;}
}
