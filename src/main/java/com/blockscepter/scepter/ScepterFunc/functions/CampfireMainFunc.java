package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.item.custom.ScepterItem;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CampfireMainFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        int life = 15;

        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d pos = player.getPos();
        Util.playSound(player, ModSoundEvents.ITEM_BLOCKSCEPTER_FIRE);
        AttackMarkerEntity attackMarker = AttackMarkerEntity.spawn(player,1.5,2,15, AttackMarkerTypes.FLAME_ATTACKER);
    }

    @Override
    public int getCd(){return 20;}

    public static void holdingEffect(PlayerEntity player){
        if(player.getMainHandStack().getItem() instanceof ScepterItem
            && player.getOffHandStack().isOf(Items.CAMPFIRE)){
            player.setFireTicks(-1);
            if(player.getWorld().getTime()%10==0){
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE,20,0));
            }
        }
    }

    public static ActionResult attackingEntity(
            PlayerEntity player, World world, Hand hand, Entity entity, @Nullable EntityHitResult hitResult
    ){
        if(!player.getWorld().isClient
            && (player.getMainHandStack().getItem() instanceof ScepterItem)
            && player.getOffHandStack().isOf(Items.CAMPFIRE)
            && hand == Hand.MAIN_HAND) {
            entity.setFireTicks(600);
        }
        return ActionResult.PASS;
    }
}
