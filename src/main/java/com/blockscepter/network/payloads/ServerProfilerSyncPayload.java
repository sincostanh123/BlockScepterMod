package com.blockscepter.network.payloads;

import com.blockscepter.Util;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;

public record ServerProfilerSyncPayload(boolean isEnabled) implements CustomPayload {
    public static final Id<ServerProfilerSyncPayload> ID = new Id<>(Util.idOf("server_profiler_sync"));
    public static final PacketCodec<PacketByteBuf, ServerProfilerSyncPayload> CODEC = PacketCodec.of(
            ServerProfilerSyncPayload::write,
            ServerProfilerSyncPayload::new
    );

    public ServerProfilerSyncPayload(PacketByteBuf buf) {
        this(buf.readBoolean());
    }

    public void write(PacketByteBuf buf) {
        buf.writeBoolean(isEnabled);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
