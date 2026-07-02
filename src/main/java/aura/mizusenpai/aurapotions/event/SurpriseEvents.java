package aura.mizusenpai.aurapotions.event;

import aura.mizusenpai.aurapotions.effect.ModEffects;
import aura.mizusenpai.aurapotions.loot.AuraChestLoot;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class SurpriseEvents {

    public static void register() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {

            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                if (!player.hasStatusEffect(ModEffects.SURPRISE))
                    continue;

                ServerWorld world = player.getServerWorld();

                for (BlockPos pos : BlockPos.iterateOutwards(player.getBlockPos(), 6, 3, 6)) {

                    if (!world.getBlockState(pos).isOf(Blocks.CHEST))
                        continue;

                    // ONLY SINGLE CHESTS
                    if (world.getBlockState(pos).get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE)
                        continue;

                    BlockEntity blockEntity = world.getBlockEntity(pos);

                    if (!(blockEntity instanceof ChestBlockEntity chest))
                        continue;

                    // Already contains loot
                    if (!chest.isEmpty())
                        continue;

                    AuraChestLoot.fillChest(chest);

                    chest.markDirty();

                    world.spawnParticles(
                            ParticleTypes.ENCHANT,
                            pos.getX() + 0.5,
                            pos.getY() + 1,
                            pos.getZ() + 0.5,
                            80,
                            0.6,
                            0.6,
                            0.6,
                            0.05
                    );
                }
            }
        });
    }
}