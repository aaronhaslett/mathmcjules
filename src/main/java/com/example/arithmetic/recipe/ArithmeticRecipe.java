package com.example.arithmetic.recipe;

import com.example.arithmetic.ArithmeticManager;
import com.example.arithmetic.ArithmeticMod;
import com.example.arithmetic.item.NumberItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;
import net.minecraft.recipe.input.CraftingRecipeInput;

public class ArithmeticRecipe extends SpecialCraftingRecipe {
    public ArithmeticRecipe(CraftingRecipeCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingRecipeInput input, World world) {
        if (input.getWidth() < 2 || input.getHeight() < 2) return false;

        // Count non-empty stacks
        int count = 0;
        for (int i = 0; i < input.getSize(); i++) {
            if (!input.getStackInSlot(i).isEmpty()) count++;
        }
        if (count != 3) return false;

        ItemStack aStack = input.getStackInSlot(0, 0);
        ItemStack bStack = input.getStackInSlot(1, 0);
        ItemStack cStack = input.getStackInSlot(0, input.getHeight() - 1); // Bottom left

        if (aStack.isEmpty() || bStack.isEmpty() || cStack.isEmpty()) return false;

        int a = NumberItem.getNumber(aStack);
        int b = NumberItem.getNumber(bStack);
        int c = NumberItem.getNumber(cStack);

        if (a == 0 || b == 0 || c == 0) return false;

        int result = a * b + c;
        Item resultItem = ArithmeticManager.getItem(result);
        return resultItem != null;
    }

    @Override
    public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup lookup) {
        ItemStack aStack = input.getStackInSlot(0, 0);
        ItemStack bStack = input.getStackInSlot(1, 0);
        ItemStack cStack = input.getStackInSlot(0, input.getHeight() - 1);

        int a = NumberItem.getNumber(aStack);
        int b = NumberItem.getNumber(bStack);
        int c = NumberItem.getNumber(cStack);

        int result = a * b + c;
        Item resultItem = ArithmeticManager.getItem(result);

        if (resultItem != null) {
            return new ItemStack(resultItem);
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean fits(int width, int height) {
        return width >= 2 && height >= 2;
    }

    @Override
    public net.minecraft.recipe.RecipeSerializer<?> getSerializer() {
        return ArithmeticMod.ARITHMETIC_RECIPE_SERIALIZER;
    }
}
