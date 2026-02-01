package com.example.arithmetic;

import com.example.arithmetic.event.ModEvents;
import com.example.arithmetic.item.NumberItem;
import com.example.arithmetic.network.ArithmeticSyncPayload;
import com.example.arithmetic.recipe.ArithmeticRecipe;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.item.Item;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialRecipeSerializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArithmeticMod implements ModInitializer {
	public static final String MOD_ID = "arithmetic";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item NUMBER_ITEM = new NumberItem(new Item.Settings());
    public static final RecipeSerializer<ArithmeticRecipe> ARITHMETIC_RECIPE_SERIALIZER = new SpecialRecipeSerializer<>(ArithmeticRecipe::new);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Arithmetic Mod");
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "number"), NUMBER_ITEM);
        Registry.register(Registries.RECIPE_SERIALIZER, Identifier.of(MOD_ID, "arithmetic_crafting"), ARITHMETIC_RECIPE_SERIALIZER);

        PayloadTypeRegistry.playS2C().register(ArithmeticSyncPayload.ID, ArithmeticSyncPayload.CODEC);
        ModEvents.register();
	}
}
