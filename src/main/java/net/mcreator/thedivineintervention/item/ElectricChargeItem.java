
package net.mcreator.thedivineintervention.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class ElectricChargeItem extends Item {
	public ElectricChargeItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON));
	}
}
