package team.lodestar.lodestone.modules.toolkit.inventory.handler;

import team.lodestar.lodestone.modules.toolkit.inventory.InventoryInsertCondition;

public class LodestoneItemStackHandlerBuilder {

    public final int slotCount;
    public int allowedItemSize = 64;
    public InventoryInsertCondition insertCondition;
    public Runnable onContentsChanged;

    protected LodestoneItemStackHandlerBuilder(int slotCount) {
        this.slotCount = slotCount;
    }

    public LodestoneItemStackHandlerBuilder limitItemSize(int allowedItemSize) {
        this.allowedItemSize = allowedItemSize;
        return this;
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
        return new LodestoneItemStackHandler(slotCount, allowedItemSize, insertCondition, onContentsChanged);
    }
}