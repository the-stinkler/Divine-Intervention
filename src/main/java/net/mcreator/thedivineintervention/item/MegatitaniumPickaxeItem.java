
package net.mcreator.thedivineintervention.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.thedivineintervention.init.TheDivineInterventionModItems;

public class MegatitaniumPickaxeItem extends PickaxeItem {
	public MegatitaniumPickaxeItem() {
		super(new Tier() {
			public int getUses() {
				return 2380;
			}

			public float getSpeed() {
				return 16f;
			}

			public float getAttackDamageBonus() {
				return 4f;
			}

			public int getLevel() {
				return 3;
			}

			public int getEnchantmentValue() {
				return 70;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(TheDivineInterventionModItems.TITANIUM_INGOT.get()));
			}
		}, 1, 11f, new Item.Properties());
	}
}
