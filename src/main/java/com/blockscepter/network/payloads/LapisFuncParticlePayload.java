package com.blockscepter.network.payloads;


import com.blockscepter.BlockScepter;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record LapisFuncParticlePayload(double x, double y, double z) implements CustomPayload {
    public static final Id<LapisFuncParticlePayload> ID = new Id<>(Identifier.of(BlockScepter.MOD_ID, "lapis_func_particle"));
    public static final PacketCodec<PacketByteBuf, LapisFuncParticlePayload> CODEC = PacketCodec.of(
            LapisFuncParticlePayload::write,
            LapisFuncParticlePayload::new
    );

    public LapisFuncParticlePayload(PacketByteBuf buf) {
        this(buf.readDouble(), buf.readDouble(), buf.readDouble());
    }

    public void write(PacketByteBuf buf) {
        buf.writeDouble(x);
        buf.writeDouble(y);
        buf.writeDouble(z);
    }


    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
