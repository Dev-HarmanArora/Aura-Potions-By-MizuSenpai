package aura.mizusenpai.aurapotions.event;

import aura.mizusenpai.aurapotions.effect.ModEffects;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.GameMode;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AbsoluteGenesisEvents {

    private static final Map<UUID, GameMode> PREVIOUS_GAMEMODES = new HashMap<>();

    public static void register() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {

            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {

                UUID uuid = player.getUuid();

                if (player.hasStatusEffect(ModEffects.ABSOLUTE_GENESIS)) {

                    if (!PREVIOUS_GAMEMODES.containsKey(uuid)) {
                        PREVIOUS_GAMEMODES.put(uuid, player.interactionManager.getGameMode());
                    }

                    if (player.interactionManager.getGameMode() != GameMode.CREATIVE) {
                        player.changeGameMode(GameMode.CREATIVE);
                    }

                } else {

                    if (PREVIOUS_GAMEMODES.containsKey(uuid)) {

                        GameMode previous = PREVIOUS_GAMEMODES.remove(uuid);

                        if (player.interactionManager.getGameMode() != previous) {
                            player.changeGameMode(previous);
                        }

                    }

                }

            }

        });

    }

}