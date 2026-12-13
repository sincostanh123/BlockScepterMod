package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.type.WeaponAttackerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

import java.util.Optional;

public class HerobrineHeadFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        spawnHead(player,new Vec3d(0,0,1));
//        spawnHead(player,new Vec3d(2,0,0));
//        spawnHead(player,new Vec3d(-2,0,0));
//        spawnHead(player,new Vec3d(0,2,0));
    }

    public static boolean isHerobrineHead(ItemStack itemStack){
        String name = "";
        ProfileComponent component = itemStack.getComponents().get(DataComponentTypes.PROFILE);
        if(component!=null){
            Optional<String> optionalName = component.name();
            if(optionalName.isPresent()){
                name = optionalName.get();
            }
        }
        return name.equals("MHF_Herobrine");
    }

    public static void spawnHead(PlayerEntity player, Vec3d relativePos){

        WeaponAttackerEntity itemAttacker = WeaponAttackerEntity.spawn(
                (ServerWorld) player.getWorld(), player,
                Util.absVecFromRelativeVec(player.getEyePos(),player.getRotationVector(),relativePos),
                player.getRotationVector(),
                2,
                10,
                Util.HEROBRINE_HEAD,
                AttackMarkerTypes.HEROBRINE_HEAD_ATTACKER
        );

    }



    public int getCd(){return 10;}
}
