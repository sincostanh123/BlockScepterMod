package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public class LightningRodSubFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d pos = player.getPos();

        AttackMarkerEntity.spawn(player,2,2,30, AttackMarkerTypes.LIGHTNING_ROD_ATTACKER);
//        AttackMarkerEntity attackMarker = AttackMarkerEntity.spawnBlockAttacker(
//                player,2,2,30,Blocks.LIGHTNING_ROD,0,false, false,
//                ((user1, attackMarker1, world1) -> {
//                    for(Entity entity:Util.getNearEntitiesInCube(attackMarker1,1.6)){
//                        if(!entity.getUuid().equals(attackMarker1.getUserID())){
//                            LightningEntity lightning = EntityType.LIGHTNING_BOLT.create(world1);
//                            if (lightning != null) {
//                                lightning.setPosition(entity.getPos());
//                                world1.spawnEntity(lightning);
//                            }
//                        }
//                    }
//                }),
//                ((user1, attackMarker1, world1) -> {
//                    LightningEntity lightning = EntityType.LIGHTNING_BOLT.create(world1);
//                    if (lightning != null) {
//                        lightning.setPosition(attackMarker1.getPos());
//                        world1.spawnEntity(lightning);
//                    }
//                })
//        );
//        attackMarker.setCrashDetector(CrashDetector.CRASH_ON_BLOCK);
    }

    @Override
    public int getCd(){return 2;}
}
