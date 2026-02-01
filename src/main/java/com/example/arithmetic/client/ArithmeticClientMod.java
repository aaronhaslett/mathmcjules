package com.example.arithmetic.client;

import com.example.arithmetic.ArithmeticManager;
import com.example.arithmetic.network.ArithmeticSyncPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.registry.Registries;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import java.util.Map;

public class ArithmeticClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ArithmeticSyncPayload.ID, (payload, context) -> {
            context.client().execute(() -> {
                ArithmeticManager.clear();
                for (Map.Entry<Identifier, Integer> entry : payload.values().entrySet()) {
                     Item item = Registries.ITEM.get(entry.getKey());
                     if (item != Items.AIR) {
                         ArithmeticManager.put(item, entry.getValue());
                     }
                }
            });
        });
    }
}
