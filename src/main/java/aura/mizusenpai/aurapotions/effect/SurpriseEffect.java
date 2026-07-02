package aura.mizusenpai.aurapotions.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

public class SurpriseEffect extends StatusEffect {

    public SurpriseEffect() {
        super(
                StatusEffectCategory.BENEFICIAL,
                0x40E0D0
        );
    }
}