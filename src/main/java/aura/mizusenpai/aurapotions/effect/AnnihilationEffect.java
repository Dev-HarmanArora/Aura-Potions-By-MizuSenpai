package aura.mizusenpai.aurapotions.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

public class AnnihilationEffect extends StatusEffect {

    public AnnihilationEffect() {
        super(
                StatusEffectCategory.BENEFICIAL,
                0xC00000
        );
    }
}