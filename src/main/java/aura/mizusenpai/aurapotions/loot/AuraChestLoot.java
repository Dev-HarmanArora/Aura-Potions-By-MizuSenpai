package aura.mizusenpai.aurapotions.loot;

import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.random.Random;

import java.util.HashSet;
import java.util.Set;

public class AuraChestLoot {

    private static final Random RANDOM = Random.create();

    public static final Item[] LOOT = {

            Items.DIAMOND,
            Items.EMERALD,
            Items.GOLD_INGOT,
            Items.IRON_INGOT,
            Items.REDSTONE,
            Items.LAPIS_LAZULI,
            Items.COPPER_INGOT,
            Items.NETHERITE_SCRAP,
            Items.ANCIENT_DEBRIS,
            Items.NETHER_STAR,
            Items.BEACON,
            Items.ENCHANTED_GOLDEN_APPLE,
            Items.ELYTRA,
            Items.TRIDENT,
            Items.SHULKER_SHELL,
            Items.TOTEM_OF_UNDYING,
            Items.EXPERIENCE_BOTTLE,
            Items.DIAMOND_BLOCK,
            Items.EMERALD_BLOCK,
            Items.NETHERITE_BLOCK,
            Items.ALLAY_SPAWN_EGG,
            Items.IRON_GOLEM_SPAWN_EGG,
            Items.VILLAGER_SPAWN_EGG,
            Items.COMMAND_BLOCK,
            Items.CHAIN_COMMAND_BLOCK,
            Items.REPEATING_COMMAND_BLOCK,
            Items.BARRIER,
            Items.STRUCTURE_BLOCK,
            Items.STRUCTURE_VOID,
            Items.LIGHT,
            Items.DRAGON_EGG
    };

    public static void fillChest(ChestBlockEntity chest) {

        chest.clear();

        Set<Integer> usedSlots = new HashSet<>();

        while (usedSlots.size() < 16) {

            int slot = RANDOM.nextInt(27);

            if (!usedSlots.add(slot))
                continue;

            Item item = LOOT[RANDOM.nextInt(LOOT.length)];

            chest.setStack(slot, new ItemStack(item, getAmount(item)));
        }

        chest.markDirty();
    }

    private static int getAmount(Item item){

        if(item==Items.ELYTRA) return 1;
        if(item==Items.TRIDENT) return 1;
        if(item==Items.DRAGON_EGG) return 1;

        if(item==Items.NETHER_STAR)
            return RANDOM.nextBetween(1,3);

        if(item==Items.NETHERITE_SCRAP)
            return RANDOM.nextBetween(1,16);

        if(item==Items.ENCHANTED_GOLDEN_APPLE)
            return RANDOM.nextBetween(1,8);

        if(item==Items.TOTEM_OF_UNDYING)
            return RANDOM.nextBetween(1,32);

        return RANDOM.nextBetween(4,64);
    }

}