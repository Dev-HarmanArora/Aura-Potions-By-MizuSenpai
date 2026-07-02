package aura.mizusenpai.aurapotions.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

public class TeleportEffect extends StatusEffect {

    public TeleportEffect() {
        super(
                StatusEffectCategory.BENEFICIAL,
                0x2E8B57
        );
    }
}