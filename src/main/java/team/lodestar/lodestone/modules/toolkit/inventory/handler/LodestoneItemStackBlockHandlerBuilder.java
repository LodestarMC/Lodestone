package team.lodestar.lodestone.modules.toolkit.inventory.handler;

import team.lodestar.lodestone.modules.toolkit.blockentity.LodestoneBlockEntity;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryGroupingSystem;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryInsertCondition;

public class LodestoneItemStackBlockHandlerBuilder extends LodestoneItemStackHandlerBuilder{

    protected final LodestoneBlockEntity parent;

    protected LodestoneItemStackBlockHandlerBuilder(LodestoneBlockEntity parent) {
        this.parent = parent;
    }

    @Override
    public LodestoneItemStackBlockHandlerBuilder setSlotCount(int slotCount) {
        return (LodestoneItemStackBlockHandlerBuilder) super.setSlotCount(slotCount);
    }

    @Override
    public LodestoneItemStackBlockHandlerBuilder limitItemSize(int allowedItemSize) {
        return (LodestoneItemStackBlockHandlerBuilder) super.limitItemSize(allowedItemSize);
    }

    @Override
    public LodestoneItemStackBlockHandlerBuilder setGroupingSystem(InventoryGroupingSystem groupingSystem) {
        return (LodestoneItemStackBlockHandlerBuilder) super.setGroupingSystem(groupingSystem);
    }

    @Override
    public LodestoneItemStackBlockHandlerBuilder setInsertCondition(InventoryInsertCondition insertCondition) {
        return (LodestoneItemStackBlockHandlerBuilder) super.setInsertCondition(insertCondition);
    }

    @Override
    public LodestoneItemStackBlockHandlerBuilder onContentsChanged(Runnable contentsChangeBehavior) {
        return (LodestoneItemStackBlockHandlerBuilder) super.onContentsChanged(contentsChangeBehavior);
    }

    @Override
    public LodestoneItemStackBlockHandler build() {
        return new LodestoneItemStackBlockHandler(parent, slotCount, allowedItemSize, groupingSystem, insertCondition, onContentsChanged);
    }
}
