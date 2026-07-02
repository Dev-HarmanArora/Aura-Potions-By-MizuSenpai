package aura.mizusenpai.aurapotions.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

public class DestructionEffect extends StatusEffect {

    public DestructionEffect() {

        super(
                StatusEffectCategory.BENEFICIAL,
                0xFF4500
        );
    }

}