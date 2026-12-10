package team.lodestar.lodestone.modules.toolkit.inventory.handler;

import net.minecraft.world.item.ItemStack;
import team.lodestar.lodestone.modules.toolkit.blockentity.LodestoneBlockEntity;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryGroupingSystem;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryInsertCondition;
import team.lodestar.lodestone.modules.toolkit.inventory.ItemStackHandlerItemDisplayData;

import java.util.function.BiPredicate;
import java.util.function.Function;

public class LodestoneItemStackBlockHandler extends LodestoneItemStackHandler {

    protected final LodestoneBlockEntity parent;
    protected ItemStackHandlerItemDisplayData displayData;

    public LodestoneItemStackBlockHandler(LodestoneBlockEntity parent, int slotCount, int allowedItemSize, InventoryGroupingSystem groupingSystem, InventoryInsertCondition insertCondition, Runnable contentsChangeBehavior) {
        super(slotCount, allowedItemSize, groupingSystem, insertCondition, contentsChangeBehavior);
        this.parent = parent;
    }

    public void attachDisplayData(Function<LodestoneItemStackBlockHandler, ItemStackHandlerItemDisplayData> displayData) {
        attachDisplayData(displayData.apply(this));
    }

    public void attachDisplayData(ItemStackHandlerItemDisplayData displayData) {
        assert this.displayData == null;
        this.displayData = displayData;
        parent.attachTicker(displayData);
    }

    @Override
    public void onContentsChanged(int slot) {
        super.onContentsChanged(slot);
        parent.setDirty();
        if (displayData != null) {
            displayData.onContentsChanged(slot);
        }
    }

    public LodestoneBlockEntity getParent() {
        return parent;
    }

    public ItemStackHandlerItemDisplayData getDisplayData() {
        return displayData;
    }
}
