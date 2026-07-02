package aura.mizusenpai.aurapotions.potion;

import aura.mizusenpai.aurapotions.AuraPotionsByMizuSenpai;
import aura.mizusenpai.aurapotions.effect.ModEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

import net.minecraft.registry.Registry;

public class ModPotions {

    public static final RegistryEntry<Potion>  Potion_of_Replication = registerPotion("potion_of_replication",
            new Potion(new StatusEffectInstance(ModEffects.REPLICATION, 20 * 60 * 3, 0)));

    public static final RegistryEntry<Potion> Potion_of_Spell =
            registerPotion(
                    "potion_of_spell",
                    new Potion(
                            new StatusEffectInstance(
                                    ModEffects.SPELL,
                                    20 * 60 * 5,
                                    0
                            )
                    )
            );

    public static final RegistryEntry<Potion> Potion_of_Absolute_Genesis =
            registerPotion(
                    "potion_of_absolute_genesis",
                    new Potion(
                            new StatusEffectInstance(
                                    ModEffects.ABSOLUTE_GENESIS,
                                    20 * 5,
                                    0
                            )
                    )
            );


    public static final RegistryEntry<Potion> Potion_of_Surprise =
            registerPotion(
                    "potion_of_surprise",
                    new Potion(
                            new StatusEffectInstance(
                                    ModEffects.SURPRISE,
                                    20 * 60 * 3,
                                    0
                            )
                    )
            );
    public static final RegistryEntry<Potion> Potion_of_Annihilation =
            registerPotion(
                    "potion_of_annihilation",
                    new Potion(
                            new StatusEffectInstance(
                                    ModEffects.ANNIHILATION,
                                    20,
                                    0
                            )
                    )
            );
    public static final RegistryEntry<Potion> Potion_of_Teleport =
            registerPotion(
                    "potion_of_teleport",
                    new Potion(
                            new StatusEffectInstance(
                                    ModEffects.TELEPORT,
                                    20,
                                    0
                            )
                    )
            );
    public static final RegistryEntry<Potion> Potion_of_Destruction =
            registerPotion(
                    "potion_of_destruction",
                    new Potion(
                            new StatusEffectInstance(
                                    ModEffects.DESTRUCTION,
                                    20,
                                    0
                            )
                    )
            );

    private static RegistryEntry <Potion> registerPotion(String name, Potion potion) {
        return Registry.registerReference(Registries.POTION, Identifier.of(AuraPotionsByMizuSenpai.MOD_ID, name), potion);
    }


    public static void registerPotions() {
        AuraPotionsByMizuSenpai.LOGGER.info("Registering Mod Potions for " + AuraPotionsByMizuSenpai.MOD_ID);
    }
}
