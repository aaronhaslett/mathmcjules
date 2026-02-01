package com.example.arithmetic;

import net.minecraft.item.Item;
import java.util.HashMap;
import java.util.Map;

public class ArithmeticManager {
    private static final Map<Integer, Item> valueToItem = new HashMap<>();
    private static final Map<Item, Integer> itemToValue = new HashMap<>();

    public static void clear() {
        valueToItem.clear();
        itemToValue.clear();
    }

    public static void put(Item item, int value) {
        valueToItem.put(value, item);
        itemToValue.put(item, value);
    }

    public static Item getItem(int value) {
        return valueToItem.get(value);
    }

    public static int getValue(Item item) {
        return itemToValue.getOrDefault(item, -1);
    }

    public static Map<Item, Integer> getAll() {
        return new HashMap<>(itemToValue);
    }
}
