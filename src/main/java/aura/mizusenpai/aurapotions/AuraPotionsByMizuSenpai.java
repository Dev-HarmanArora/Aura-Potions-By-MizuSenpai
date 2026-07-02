package aura.mizusenpai.aurapotions;

import aura.mizusenpai.aurapotions.effect.ModEffects;
import aura.mizusenpai.aurapotions.potion.ModPotions;
import aura.mizusenpai.aurapotions.event.ReplicationEvents;
import aura.mizusenpai.aurapotions.event.SpellEvents;
import aura.mizusenpai.aurapotions.event.AbsoluteGenesisEvents;
import aura.mizusenpai.aurapotions.event.SurpriseEvents;
import aura.mizusenpai.aurapotions.event.AnnihilationEvents;
import aura.mizusenpai.aurapotions.event.TeleportEvents;
import aura.mizusenpai.aurapotions.event.DestructionEvents;


import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;

import net.minecraft.item.Items;
import net.minecraft.potion.Potions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuraPotionsByMizuSenpai implements ModInitializer {

	public static final String MOD_ID = "aurapotionsbymizusenpai";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModPotions.registerPotions();
		ModEffects.registerEffects();
		AnnihilationEvents.register();
		TeleportEvents.register();
		DestructionEvents.register();

		ReplicationEvents.register();
		SpellEvents.register();
		AbsoluteGenesisEvents.register();
		SurpriseEvents.register();

		// Brewing Recipes
		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(
					Potions.AWKWARD,
					Items.BREAD,
					ModPotions.Potion_of_Replication
			);
		});

		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(
					Potions.AWKWARD,
					Items.LAPIS_LAZULI,
					ModPotions.Potion_of_Spell
			);
		});

		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(
					Potions.AWKWARD,
					Items.ENDER_PEARL,
					ModPotions.Potion_of_Teleport
			);
		});

		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {

			builder.registerPotionRecipe(

					Potions.AWKWARD,
					Items.TNT,
					ModPotions.Potion_of_Destruction

			);

		});


		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(
					Potions.AWKWARD,
					Items.NETHERITE_SWORD,
					ModPotions.Potion_of_Annihilation
			);
		});





		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(
					Potions.AWKWARD,
					Items.REDSTONE_BLOCK,
					ModPotions.Potion_of_Absolute_Genesis
			);
		});

		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(
					Potions.AWKWARD,
					Items.CHEST,
					ModPotions.Potion_of_Surprise

			);
		});
	}
}