package team.lodestar.lodestone.modules.toolkit.inventory.handler;

import team.lodestar.lodestone.modules.toolkit.inventory.InventoryGroupingSystem;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryInsertCondition;

public class LodestoneItemStackHandlerBuilder {

    public int slotCount = 1;
    public int allowedItemSize = 64;
    public InventoryInsertCondition insertCondition;
    public Runnable onContentsChanged;

    public LodestoneItemStackHandlerBuilder setSlotCount(int slotCount) {
        this.slotCount = slotCount;
        return this;
    }

    public LodestoneItemStackHandlerBuilder limitItemSize(int allowedItemSize) {
        this.allowedItemSize = allowedItemSize;
        return this;
    }

    public LodestoneItemStackHandlerBuilder setInsertCondition(InventoryInsertCondition insertCondition) {
        this.insertCondition = insertCondition;
        if (insertCondition instanceof InventoryGroupingSystem system) {
            setSlotCount(system.getTotalSlots());
        }
        return this;
    }

    public LodestoneItemStackHandlerBuilder onContentsChanged(Runnable contentsChangeBehavior) {
        this.onContentsChanged = contentsChangeBehavior;
        return this;
    }

    public LodestoneItemStackHandler build() {
        return new LodestoneItemStackHandler(slotCount, allowedItemSize, insertCondition, onContentsChanged);
    }
}