package com.blockscepter.network.payloads;

import com.blockscepter.BlockScepter;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record CreatorFuncExePayload(int slot) implements CustomPayload {
    public static final Id<CreatorFuncExePayload> ID = new Id<>(Identifier.of(BlockScepter.MOD_ID, "execute_function"));
    public static final PacketCodec<PacketByteBuf, CreatorFuncExePayload> CODEC = PacketCodec.of(
            CreatorFuncExePayload::write,
            CreatorFuncExePayload::new
    );

    public CreatorFuncExePayload(PacketByteBuf buf) {
        this(buf.readInt());
    }

    public void write(PacketByteBuf buf) {
        buf.writeInt(slot);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
