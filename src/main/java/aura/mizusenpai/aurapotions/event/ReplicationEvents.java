package aura.mizusenpai.aurapotions.event;

import aura.mizusenpai.aurapotions.effect.ModEffects;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;

public class ReplicationEvents {

    public static void register() {

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {

            if (!(damageSource.getAttacker() instanceof PlayerEntity player)) {
                return;
            }

            if (!player.hasStatusEffect(ModEffects.REPLICATION)) {
                return;
            }

            ServerWorld world = (ServerWorld) entity.getWorld();



            for (int i = 0; i < 32; i++) {

                Entity clone = entity.getType().create(world);

                if (clone != null) {
                    clone.refreshPositionAndAngles(
                            entity.getX(),
                            entity.getY(),
                            entity.getZ(),
                            entity.getYaw(),
                            entity.getPitch()
                    );

                    world.spawnEntity(clone);
                }
            }

            Item spawnEgg = null;

            if (entity.getType() == EntityType.COW) spawnEgg = Items.COW_SPAWN_EGG;
            else if (entity.getType() == EntityType.PIG) spawnEgg = Items.PIG_SPAWN_EGG;
            else if (entity.getType() == EntityType.SHEEP) spawnEgg = Items.SHEEP_SPAWN_EGG;
            else if (entity.getType() == EntityType.CHICKEN) spawnEgg = Items.CHICKEN_SPAWN_EGG;
            else if (entity.getType() == EntityType.ZOMBIE) spawnEgg = Items.ZOMBIE_SPAWN_EGG;
            else if (entity.getType() == EntityType.SKELETON) spawnEgg = Items.SKELETON_SPAWN_EGG;
            else if (entity.getType() == EntityType.CREEPER) spawnEgg = Items.CREEPER_SPAWN_EGG;
            else if (entity.getType() == EntityType.SPIDER) spawnEgg = Items.SPIDER_SPAWN_EGG;
            else if (entity.getType() == EntityType.ENDERMAN) spawnEgg = Items.ENDERMAN_SPAWN_EGG;
            else if (entity.getType() == EntityType.WITCH) spawnEgg = Items.WITCH_SPAWN_EGG;

            if (spawnEgg != null) {
                entity.dropStack(new ItemStack(spawnEgg, 32));
            }

        });

    }
}