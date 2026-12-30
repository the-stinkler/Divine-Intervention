
package net.mcreator.thedivineintervention.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.thedivineintervention.init.TheDivineInterventionModItems;

public class AmmonitanPickaxeItem extends PickaxeItem {
	public AmmonitanPickaxeItem() {
		super(new Tier() {
			public int getUses() {
				return 1164;
			}

			public float getSpeed() {
				return 12f;
			}

			public float getAttackDamageBonus() {
				return 2f;
			}

			public int getLevel() {
				return 3;
			}

			public int getEnchantmentValue() {
				return 42;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(TheDivineInterventionModItems.AMMONITE.get()));
			}
		}, 1, -2f, new Item.Properties());
	}
}
