package com.blockscepter.item.custom;

import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.scepter.ScepterFunc.ScepterMainFuncs;
import com.blockscepter.scepter.ScepterFunc.functions.EmptyFunc;
import com.blockscepter.scepter.ScepterFunc.functions.PickaxeFunc;
import com.blockscepter.scepter.ScepterFunc.functions.MeleeWeaponFunc;
import com.blockscepter.tags.ModItemTags;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class ScepterItem extends Item {
    public ScepterItem(Item.Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand){
        Item holdingScepter = user.getMainHandStack().getItem();
        ItemStack offHandItem = user.getOffHandStack();
        ScepterFunc function = ScepterMainFuncs.getFunc(offHandItem);
        function.execute(user);
        user.getItemCooldownManager().set(holdingScepter, function.getCd());

        return TypedActionResult.success(user.getStackInHand(hand));

    }
}
