package aura.mizusenpai.aurapotions.event;

import aura.mizusenpai.aurapotions.effect.ModEffects;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.*;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;

public class SpellEvents {

    public static void register() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {

            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                if (!player.hasStatusEffect(ModEffects.SPELL)) {
                    continue;
                }

                Registry<Enchantment> enchantmentRegistry =
                        player.getRegistryManager().get(RegistryKeys.ENCHANTMENT);

                var sharpness = enchantmentRegistry.entryOf(Enchantments.SHARPNESS);
                var efficiency = enchantmentRegistry.entryOf(Enchantments.EFFICIENCY);
                var protection = enchantmentRegistry.entryOf(Enchantments.PROTECTION);
                var power = enchantmentRegistry.entryOf(Enchantments.POWER);
                var infinity = enchantmentRegistry.entryOf(Enchantments.INFINITY);
                var flame = enchantmentRegistry.entryOf(Enchantments.FLAME);
                var quickCharge = enchantmentRegistry.entryOf(Enchantments.QUICK_CHARGE);
                var multishot = enchantmentRegistry.entryOf(Enchantments.MULTISHOT);
                var piercing = enchantmentRegistry.entryOf(Enchantments.PIERCING);
                var loyalty = enchantmentRegistry.entryOf(Enchantments.LOYALTY);
                var channeling = enchantmentRegistry.entryOf(Enchantments.CHANNELING);
                var impaling = enchantmentRegistry.entryOf(Enchantments.IMPALING);
                var unbreaking = enchantmentRegistry.entryOf(Enchantments.UNBREAKING);
                var mending = enchantmentRegistry.entryOf(Enchantments.MENDING);

                for (ItemStack stack : player.getInventory().main) {

                    if (stack.isEmpty()) continue;

                    ItemEnchantmentsComponent.Builder builder =
                            new ItemEnchantmentsComponent.Builder(
                                    stack.getOrDefault(
                                            DataComponentTypes.ENCHANTMENTS,
                                            ItemEnchantmentsComponent.DEFAULT
                                    )
                            );

                    if (stack.getItem() instanceof SwordItem) {

                        builder.set(sharpness, 10);
                        builder.set(unbreaking, 10);
                        builder.set(mending, 1);

                    } else if (stack.getItem() instanceof PickaxeItem) {

                        builder.set(efficiency, 10);
                        builder.set(unbreaking, 10);
                        builder.set(mending, 1);

                    } else if (stack.getItem() instanceof AxeItem) {

                        builder.set(sharpness, 10);
                        builder.set(efficiency, 10);
                        builder.set(unbreaking, 10);
                        builder.set(mending, 1);

                    } else if (stack.getItem() instanceof ShovelItem) {

                        builder.set(efficiency, 10);
                        builder.set(unbreaking, 10);
                        builder.set(mending, 1);

                    } else if (stack.getItem() instanceof HoeItem) {

                        builder.set(efficiency, 10);
                        builder.set(unbreaking, 10);
                        builder.set(mending, 1);

                    } else if (stack.getItem() instanceof BowItem) {

                        builder.set(power, 10);
                        builder.set(infinity, 1);
                        builder.set(flame, 1);
                        builder.set(unbreaking, 10);

                    } else if (stack.getItem() instanceof CrossbowItem) {

                        builder.set(quickCharge, 5);
                        builder.set(multishot, 1);
                        builder.set(piercing, 10);
                        builder.set(unbreaking, 10);

                    } else if (stack.getItem() instanceof TridentItem) {

                        builder.set(loyalty, 10);
                        builder.set(channeling, 1);
                        builder.set(impaling, 10);
                        builder.set(unbreaking, 10);
                        builder.set(mending, 1);

                    } else if (stack.getItem() instanceof ArmorItem) {

                        builder.set(protection, 10);
                        builder.set(unbreaking, 10);
                        builder.set(mending, 1);

                    }

                    stack.set(
                            DataComponentTypes.ENCHANTMENTS,
                            builder.build()
                    );
                }
            }
        });
    }
}