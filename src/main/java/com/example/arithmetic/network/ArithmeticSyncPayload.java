package com.example.arithmetic.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import java.util.HashMap;
import java.util.Map;

public record ArithmeticSyncPayload(Map<Identifier, Integer> values) implements CustomPayload {
    public static final CustomPayload.Id<ArithmeticSyncPayload> ID = new CustomPayload.Id<>(Identifier.of("arithmetic", "sync"));

    public static final PacketCodec<RegistryByteBuf, ArithmeticSyncPayload> CODEC = PacketCodec.tuple(
        PacketCodecs.map(HashMap::new, Identifier.PACKET_CODEC, PacketCodecs.INTEGER),
        ArithmeticSyncPayload::values,
        ArithmeticSyncPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
