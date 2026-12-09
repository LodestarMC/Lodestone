package team.lodestar.lodestone.modules.toolkit.inventory;

import net.minecraft.world.item.ItemStack;
import team.lodestar.lodestone.modules.toolkit.inventory.handler.LodestoneItemStackHandler;

public abstract class InventoryInsertCondition {

    public abstract boolean canInsert(LodestoneItemStackHandler inventory, ItemStack stack, int slot);
}
