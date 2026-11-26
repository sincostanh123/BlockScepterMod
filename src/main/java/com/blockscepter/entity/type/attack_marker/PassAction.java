package com.blockscepter.entity.type.attack_marker;

import com.blockscepter.entity.type.AttackMarkerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

@FunctionalInterface
public interface PassAction {
    void run(PlayerEntity user, AttackMarkerEntity attackMarker, ServerWorld world);

    PassAction EMPTY = ((user1, attackMarker, world) -> {});
}
