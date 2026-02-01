package com.example.arithmetic.item;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;

public class NumberItem extends Item {
    public NumberItem(Settings settings) {
        super(settings);
    }

    public static int getNumber(ItemStack stack) {
        NbtComponent component = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (component != null && component.contains("value")) {
            return component.copyNbt().getInt("value");
        }
        return 0;
    }

    public static void setNumber(ItemStack stack, int value) {
        NbtCompound nbt = new NbtCompound();
        nbt.putInt("value", value);
        stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));
    }

    @Override
    public Text getName(ItemStack stack) {
        int val = getNumber(stack);
        if (val > 0) {
            return Text.literal("Number (" + val + ")");
        }
        return super.getName(stack);
    }
}
