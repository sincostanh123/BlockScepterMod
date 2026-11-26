package com.blockscepter.network.payloads;

import com.blockscepter.BlockScepter;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record BlessedPlayerRemovePayload() implements CustomPayload {
    public static final Id<BlessedPlayerRemovePayload> ID = new Id<>(Identifier.of(BlockScepter.MOD_ID, "blessed_player_remove"));
    public static final PacketCodec<PacketByteBuf, BlessedPlayerRemovePayload> CODEC = PacketCodec.of(
            BlessedPlayerRemovePayload::write,
            BlessedPlayerRemovePayload::new
    );

    public BlessedPlayerRemovePayload(PacketByteBuf buf) {
        this();
    }

    public void write(PacketByteBuf buf) {}

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
