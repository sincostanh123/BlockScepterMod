package com.blockscepter.network.payloads;

import com.blockscepter.BlockScepter;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record CreatorStateSyncPayload(boolean activate) implements CustomPayload {
    public static final Id<CreatorStateSyncPayload> ID = new Id<>(Identifier.of(BlockScepter.MOD_ID, "sync_hud_state"));
    public static final PacketCodec<PacketByteBuf, CreatorStateSyncPayload> CODEC = PacketCodec.of(
            CreatorStateSyncPayload::write,
            CreatorStateSyncPayload::new
    );

    public CreatorStateSyncPayload(PacketByteBuf buf) {
        this(buf.readBoolean());
    }

    public void write(PacketByteBuf buf) {
        buf.writeBoolean(activate);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
