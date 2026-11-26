package com.blockscepter.scepter.CreatorFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.ModEntityTypes;
import com.blockscepter.entity.type.AreaAttacker;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.CreatorFunc.CreatorFunc;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public class AreaAttackFunc extends CreatorFunc {
    public AreaAttackFunc(Identifier iconTexture) {
        super(iconTexture);
    }

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();

        AreaAttacker areaAttacker = ModEntityTypes.AREA_ATTACKER.create(world);
        if(areaAttacker==null)return;
        areaAttacker.setPosition(player.getPos().add(0,30,0).add(player.getRotationVector().multiply(25,0,25)));
        areaAttacker.setLifeTime(80);
        areaAttacker.setMaxRadius(50);
        areaAttacker.setUser(player);
        world.spawnEntity(areaAttacker);

        for(int i=0;i<5;i++){
            Vec3d rotationVec = Util.rotVecFromDeg(0,player.getYaw() + 72*i);
            AttackMarkerEntity attackMarker = AttackMarkerEntity.spawn(
                    world,areaAttacker.getPos().add(0,-33,0),rotationVec,3,15,player, AttackMarkerTypes.LIGHTNING_ATTACKER
            );
//            attackMarker.setPassAction((user, attackMarker1, world1) -> {
//                if(attackMarker1.getRemainingTick()%6==0) {
//                    EntityType.LIGHTNING_BOLT.spawn(world1, attackMarker1.getBlockPos(), SpawnReason.EVENT);
//                }
//            });
//            attackMarker.setCrashAction(CrashAction.REMOVE);
        }
    }

    @Override
    public void renderIcon(DrawContext context, int x, int y) {
        if(iconTexture == null) return;
        context.drawTexture(iconTexture,x,y,0,0,16,16,16,16);
    }
}
