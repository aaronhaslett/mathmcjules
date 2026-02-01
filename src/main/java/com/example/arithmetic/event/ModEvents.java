package com.example.arithmetic.event;

import com.example.arithmetic.ArithmeticManager;
import com.example.arithmetic.ArithmeticMod;
import com.example.arithmetic.item.NumberItem;
import com.example.arithmetic.network.ArithmeticSyncPayload;
import com.example.arithmetic.world.ArithmeticWorldState;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.MinecraftServer;

public class ModEvents {
    private static final Random RANDOM = new Random();

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register(ModEvents::onBlockBreak);
        ServerPlayConnectionEvents.JOIN.register(ModEvents::onPlayerJoin);
    }

    private static void onBlockBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, BlockEntity blockEntity) {
        if (world.isClient) return;

        if (state.isIn(BlockTags.LOGS)) {
            // Drop a number 100% of the time for POC
            int number = RANDOM.nextInt(10) + 1; // 1-10
            ItemStack stack = new ItemStack(ArithmeticMod.NUMBER_ITEM);
            NumberItem.setNumber(stack, number);

            ItemEntity itemEntity = new ItemEntity(world, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, stack);
            world.spawnEntity(itemEntity);
        }
    }

    private static void onPlayerJoin(ServerPlayNetworkHandler handler, PacketSender sender, MinecraftServer server) {
        ServerPlayerEntity player = handler.getPlayer();
        ArithmeticWorldState worldState = ArithmeticWorldState.getServerState(server.getOverworld());

        // Ensure manager is updated on server
        worldState.updateManager();

        // Send Sync Packet
        Map<Identifier, Integer> syncMap = new HashMap<>();
        for (Map.Entry<Item, Integer> entry : ArithmeticManager.getAll().entrySet()) {
            syncMap.put(Registries.ITEM.getId(entry.getKey()), entry.getValue());
        }
        ServerPlayNetworking.send(player, new ArithmeticSyncPayload(syncMap));

        player.sendMessage(Text.literal("§6Arithmetic Training Mod Initialized!"), false);
        player.sendMessage(Text.literal("§eRecipe Goals (A * B + C):"), false);

        sendGoal(player, worldState, Items.WOODEN_PICKAXE, "Pickaxe");
        sendGoal(player, worldState, Items.WOODEN_AXE, "Axe");
        sendGoal(player, worldState, Items.WOODEN_SHOVEL, "Shovel");
        sendGoal(player, worldState, Items.WOODEN_SWORD, "Sword");
        sendGoal(player, worldState, Items.WOODEN_HOE, "Hoe");
    }

    private static void sendGoal(ServerPlayerEntity player, ArithmeticWorldState state, net.minecraft.item.Item item, String name) {
        int val = state.getValue(item);
        if (val > 0) {
            player.sendMessage(Text.literal(" - " + name + ": " + val), false);
        }
    }
}
