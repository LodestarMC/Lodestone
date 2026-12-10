package team.lodestar.lodestone.modules.toolkit.inventory;

import net.minecraft.world.item.ItemStack;

public interface InventoryInsertCondition {

    InventoryInsertCondition TRUE = stack -> true;
    InventoryInsertCondition FALSE = stack -> false;

    boolean canInsert(ItemStack stack);
}
