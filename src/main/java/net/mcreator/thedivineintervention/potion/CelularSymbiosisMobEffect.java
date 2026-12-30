
package net.mcreator.thedivineintervention.potion;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import java.util.List;
import java.util.ArrayList;

public class CelularSymbiosisMobEffect extends MobEffect {
	public CelularSymbiosisMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -6736897);
		this.addAttributeModifier(Attributes.ATTACK_DAMAGE, "ba3b082a-1ada-3cfc-aab8-3cd2b5d7f5ca", 0.09, AttributeModifier.Operation.ADDITION);
		this.addAttributeModifier(Attributes.ARMOR, "8395a105-c2c5-3df7-b1fe-55676466df02", 0.05, AttributeModifier.Operation.ADDITION);
	}

	@Override
	public List<ItemStack> getCurativeItems() {
		ArrayList<ItemStack> cures = new ArrayList<ItemStack>();
		return cures;
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}
