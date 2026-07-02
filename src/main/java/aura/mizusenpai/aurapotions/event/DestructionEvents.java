package aura.mizusenpai.aurapotions.event;

import aura.mizusenpai.aurapotions.effect.ModEffects;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DestructionEvents {

    private static final Map<UUID, Integer> ORBITAL_TIMER = new HashMap<>();
    private static double rotation = 0;

    public static void register() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {

            // Activate Potion
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                if (!player.hasStatusEffect(ModEffects.DESTRUCTION))
                    continue;

                ServerWorld world = player.getServerWorld();

                player.addStatusEffect(
                        new StatusEffectInstance(
                                StatusEffects.RESISTANCE,
                                20 * 10,
                                10
                        )
                );

                player.addStatusEffect(
                        new StatusEffectInstance(
                                StatusEffects.FIRE_RESISTANCE,
                                20 * 10,
                                0
                        )
                );

                spawnRing(world, player, 6.0, 32);
                spawnRing(world, player, 10.0, 32);
                spawnRing(world, player, 14.0, 32);

                ORBITAL_TIMER.put(player.getUuid(), 160);

                player.removeStatusEffect(ModEffects.DESTRUCTION);
            }

            rotation += 6;

            // Aura
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                Integer timer = ORBITAL_TIMER.get(player.getUuid());

                if (timer == null)
                    continue;

                if (timer <= 0) {
                    ORBITAL_TIMER.remove(player.getUuid());
                    continue;
                }

                ORBITAL_TIMER.put(player.getUuid(), timer - 1);

                ServerWorld world = player.getServerWorld();

                spawnAura(world, player, 1.5, 24);
                spawnAura(world, player, 2.5, 32);
                spawnAura(world, player, 3.5, 40);
            }

        });

    }

    private static void spawnRing(ServerWorld world,
                                  ServerPlayerEntity player,
                                  double radius,
                                  int amount) {

        for (int i = 0; i < amount; i++) {

            double angle = Math.toRadians((360D / amount) * i);

            double x = player.getX() + Math.cos(angle) * radius;
            double z = player.getZ() + Math.sin(angle) * radius;

            TntEntity tnt = new TntEntity(
                    world,
                    x,
                    player.getY() + 40,
                    z,
                    player
            );

            tnt.setFuse(40 + world.random.nextInt(40));

            world.spawnEntity(tnt);

        }

    }
    private static void spawnAura(ServerWorld world,
                                  ServerPlayerEntity player,
                                  double radius,
                                  int particles) {

        for (int i = 0; i < particles; i++) {

            double angle = Math.toRadians((360D / particles) * i + rotation);

            double x = player.getX() + Math.cos(angle) * radius;
            double z = player.getZ() + Math.sin(angle) * radius;
            double y = player.getY() + 1.0 + Math.sin(angle * 2) * 0.35;

            world.spawnParticles(
                    ParticleTypes.FLAME,
                    x,
                    y,
                    z,
                    1,
                    0,
                    0,
                    0,
                    0
            );

            world.spawnParticles(
                    ParticleTypes.LAVA,
                    x,
                    y,
                    z,
                    1,
                    0,
                    0,
                    0,
                    0
            );
        }
    }

}