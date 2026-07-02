package aura.mizusenpai.aurapotions.event;

import aura.mizusenpai.aurapotions.effect.ModEffects;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public class TeleportEvents {

    public static void register() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {

            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                if (!player.hasStatusEffect(ModEffects.TELEPORT))
                    continue;

                ServerWorld world = player.getServerWorld();

                HitResult hit = player.raycast(500.0D, 0.0F, false);

                if (hit.getType() == HitResult.Type.BLOCK) {

                    BlockHitResult block = (BlockHitResult) hit;

                    player.teleport(
                            world,
                            block.getBlockPos().getX() + 0.5,
                            block.getBlockPos().getY() + 1,
                            block.getBlockPos().getZ() + 0.5,
                            player.getYaw(),
                            player.getPitch()
                    );
                    // Enderman teleport sound
                    world.playSound(
                            null,
                            player.getBlockPos(),
                            net.minecraft.sound.SoundEvents.ENTITY_ENDERMAN_TELEPORT,
                            net.minecraft.sound.SoundCategory.PLAYERS,
                            1.0F,
                            1.0F
                    );

// Purple portal particles
                    world.spawnParticles(
                            net.minecraft.particle.ParticleTypes.PORTAL,
                            player.getX(),
                            player.getY() + 1,
                            player.getZ(),
                            180,
                            0.8,
                            1.0,
                            0.8,
                            0.25
                    );
                }

                player.removeStatusEffect(ModEffects.TELEPORT);
            }
        });
    }
}