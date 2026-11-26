package com.blockscepter.network.payloads;

import com.blockscepter.BlockScepter;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record BlessedPlayerAddPayload(long durationTick) implements CustomPayload {
    public static final Id<BlessedPlayerAddPayload> ID = new Id<>(Identifier.of(BlockScepter.MOD_ID, "blessed_player_add"));
    public static final PacketCodec<PacketByteBuf, BlessedPlayerAddPayload> CODEC = PacketCodec.of(
            BlessedPlayerAddPayload::write,
            BlessedPlayerAddPayload::new
    );

    public BlessedPlayerAddPayload(PacketByteBuf buf) {
        this(buf.readLong());
    }

    public void write(PacketByteBuf buf) {
        buf.writeLong(durationTick);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
