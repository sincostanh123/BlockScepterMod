package com.blockscepter.network.payloads;

import com.blockscepter.BlockScepter;
import net.minecraft.item.Item;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ScepterSubFuncExePayload(String id) implements CustomPayload {
    public static final Id<ScepterSubFuncExePayload> ID
            = new Id<>(Identifier.of(BlockScepter.MOD_ID,"scepter_sub_function_execute"));
    public static final PacketCodec<PacketByteBuf,ScepterSubFuncExePayload> CODEC = PacketCodec.of(
            ScepterSubFuncExePayload::write,
            ScepterSubFuncExePayload::new
    );


    private void write(PacketByteBuf buf) {
        buf.writeString(id);
    }

    public ScepterSubFuncExePayload(PacketByteBuf buf) {
        this(buf.readString());
    }
    public ScepterSubFuncExePayload(Item item) {this(item.toString());}
    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
