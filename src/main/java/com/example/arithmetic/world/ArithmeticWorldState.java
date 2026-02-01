package com.example.arithmetic.world;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import com.example.arithmetic.ArithmeticManager;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;
import net.minecraft.world.PersistentState;
import net.minecraft.server.world.ServerWorld;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class ArithmeticWorldState extends PersistentState {

    private final Map<String, Integer> toolValues = new HashMap<>();
    private final Random random = new Random();

    public static final Type<ArithmeticWorldState> TYPE = new Type<>(
        ArithmeticWorldState::new,
        ArithmeticWorldState::createFromNbt,
        null // No data fixer
    );

    public static ArithmeticWorldState getServerState(ServerWorld world) {
        ArithmeticWorldState state = world.getPersistentStateManager().getOrCreate(TYPE, "arithmetic_values");
        state.updateManager();
        return state;
    }

    public ArithmeticWorldState() {
        generateValues();
    }

    public static ArithmeticWorldState createFromNbt(NbtCompound tag, RegistryWrapper.WrapperLookup registryLookup) {
         ArithmeticWorldState state = new ArithmeticWorldState();
         state.toolValues.clear();
         NbtCompound values = tag.getCompound("ToolValues");
         for(String key : values.getKeys()) {
             state.toolValues.put(key, values.getInt(key));
         }
         return state;
    }

    @Override
    public NbtCompound writeNbt(NbtCompound tag, RegistryWrapper.WrapperLookup registryLookup) {
        NbtCompound values = new NbtCompound();
        for(Map.Entry<String, Integer> entry : toolValues.entrySet()) {
            values.putInt(entry.getKey(), entry.getValue());
        }
        tag.put("ToolValues", values);
        return tag;
    }

    private void generateValues() {
        // Assign random numbers 11-100 to wooden tools
        assign(Items.WOODEN_PICKAXE);
        assign(Items.WOODEN_AXE);
        assign(Items.WOODEN_HOE);
        assign(Items.WOODEN_SHOVEL);
        assign(Items.WOODEN_SWORD);
        this.markDirty();
    }

    private void assign(Item item) {
        String key = Registries.ITEM.getId(item).toString();
        // 11 to 100
        int val = 11 + random.nextInt(90);
        toolValues.put(key, val);
    }

    public int getValue(Item item) {
        String key = Registries.ITEM.getId(item).toString();
        return toolValues.getOrDefault(key, -1);
    }

    public void updateManager() {
        ArithmeticManager.clear();
        for (Map.Entry<String, Integer> entry : toolValues.entrySet()) {
            Item item = Registries.ITEM.get(Identifier.of(entry.getKey()));
            if (item != Items.AIR) {
                ArithmeticManager.put(item, entry.getValue());
            }
        }
    }
}
