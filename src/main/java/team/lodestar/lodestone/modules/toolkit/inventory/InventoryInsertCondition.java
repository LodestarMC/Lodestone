package team.lodestar.lodestone.modules.toolkit.inventory;

import net.minecraft.world.item.ItemStack;

public abstract class InventoryInsertCondition {

    public abstract boolean canInsert(ItemStack stack, int slot);
}
