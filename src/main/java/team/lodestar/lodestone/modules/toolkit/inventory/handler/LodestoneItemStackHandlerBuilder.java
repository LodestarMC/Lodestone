package team.lodestar.lodestone.modules.toolkit.inventory.handler;

import team.lodestar.lodestone.modules.toolkit.inventory.InventoryGroupingSystem;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryInsertCondition;

public class LodestoneItemStackHandlerBuilder {

    public int slotCount = 1;
    public int allowedItemSize = 64;
    public InventoryGroupingSystem groupingSystem;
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

    public LodestoneItemStackHandlerBuilder setGroupingSystem(InventoryGroupingSystem groupingSystem) {
        this.groupingSystem = groupingSystem;
        return setSlotCount(groupingSystem.getTotalSlots());
    }

    public LodestoneItemStackHandlerBuilder setInsertCondition(InventoryInsertCondition insertCondition) {
        this.insertCondition = insertCondition;
        return this;
    }

    public LodestoneItemStackHandlerBuilder onContentsChanged(Runnable contentsChangeBehavior) {
        this.onContentsChanged = contentsChangeBehavior;
        return this;
    }

    public LodestoneItemStackHandler build() {
        return new LodestoneItemStackHandler(slotCount, allowedItemSize, groupingSystem, insertCondition, onContentsChanged);
    }
}