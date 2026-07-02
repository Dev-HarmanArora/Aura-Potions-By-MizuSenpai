package aura.mizusenpai.aurapotions.effect;

import aura.mizusenpai.aurapotions.AuraPotionsByMizuSenpai;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import aura.mizusenpai.aurapotions.effect.SurpriseEffect;

public class ModEffects {

    public static final RegistryEntry<StatusEffect> SURPRISE =
            Registry.registerReference(
                    Registries.STATUS_EFFECT,
                    Identifier.of(AuraPotionsByMizuSenpai.MOD_ID, "surprise"),
                    new SurpriseEffect()
            );

    public static final RegistryEntry<StatusEffect> ABSOLUTE_GENESIS =
            Registry.registerReference(
                    Registries.STATUS_EFFECT,
                    Identifier.of(AuraPotionsByMizuSenpai.MOD_ID, "absolute_genesis"),
                    new AbsoluteGenesisEffect()
            );


    public static final RegistryEntry<StatusEffect> ANNIHILATION =
            Registry.registerReference(
                    Registries.STATUS_EFFECT,
                    Identifier.of(AuraPotionsByMizuSenpai.MOD_ID, "annihilation"),
                    new AnnihilationEffect()
            );

    public static final RegistryEntry<StatusEffect> TELEPORT =
            Registry.registerReference(
                    Registries.STATUS_EFFECT,
                    Identifier.of(AuraPotionsByMizuSenpai.MOD_ID, "teleport"),
                    new TeleportEffect()
            );
    public static final RegistryEntry<StatusEffect> DESTRUCTION =
            Registry.registerReference(
                    Registries.STATUS_EFFECT,
                    Identifier.of(AuraPotionsByMizuSenpai.MOD_ID, "destruction"),
                    new DestructionEffect()
            );
    public static final RegistryEntry<StatusEffect> REPLICATION =
            Registry.registerReference(
                    Registries.STATUS_EFFECT,
                    Identifier.of(AuraPotionsByMizuSenpai.MOD_ID, "replication"),
                    new ReplicationEffect()
            );

    public static final RegistryEntry<StatusEffect> SPELL =
            Registry.registerReference(
                    Registries.STATUS_EFFECT,
                    Identifier.of(AuraPotionsByMizuSenpai.MOD_ID, "spell"),
                    new SpellEffect()
            );

    public static void registerEffects() {
        AuraPotionsByMizuSenpai.LOGGER.info("Registering Effects...");
    }
}