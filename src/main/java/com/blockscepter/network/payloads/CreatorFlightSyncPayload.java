package com.blockscepter.network.payloads;

import com.blockscepter.BlockScepter;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

import java.util.UUID;

public record CreatorFlightSyncPayload(boolean isFlying) implements CustomPayload {
    public static final Id<CreatorFlightSyncPayload> ID = new Id<>(Identifier.of(BlockScepter.MOD_ID, "sync_flight_state"));
    public static final PacketCodec<PacketByteBuf, CreatorFlightSyncPayload> CODEC = PacketCodec.of(
            CreatorFlightSyncPayload::write,
            CreatorFlightSyncPayload::new
    );

    public CreatorFlightSyncPayload(PacketByteBuf buf) {
        this(buf.readBoolean());
    }

    public void write(PacketByteBuf buf) {
        buf.writeBoolean(isFlying);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
