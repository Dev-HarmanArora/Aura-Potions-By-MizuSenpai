package aura.mizusenpai.aurapotions.event;

import aura.mizusenpai.aurapotions.effect.ModEffects;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class AnnihilationEvents {

    public static void register() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {

            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                if (!player.hasStatusEffect(ModEffects.ANNIHILATION))
                    continue;

                ServerWorld world = player.getServerWorld();

                world.getEntitiesByClass(
                        LivingEntity.class,
                        player.getBoundingBox().expand(32),
                        entity -> entity != player && !(entity instanceof PlayerEntity)
                ).forEach(entity -> entity.kill());

                player.removeStatusEffect(ModEffects.ANNIHILATION);
            }
        });
    }
}