package team.lodestar.lodestone.modules.toolkit.inventory.handler;

import net.minecraft.world.item.ItemStack;
import team.lodestar.lodestone.modules.toolkit.blockentity.LodestoneBlockEntity;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryInsertCondition;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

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
    public LodestoneItemStackBlockHandlerBuilder onContentsChanged(Runnable contentsChangeBehavior) {
        return (LodestoneItemStackBlockHandlerBuilder) super.onContentsChanged(contentsChangeBehavior);
    }

    @Override
    public LodestoneItemStackBlockHandlerBuilder setInsertCondition(InventoryInsertCondition insertCondition) {
        return (LodestoneItemStackBlockHandlerBuilder) super.setInsertCondition(insertCondition);
    }

    @Override
    public LodestoneItemStackBlockHandler build() {
        return new LodestoneItemStackBlockHandler(parent, slotCount, allowedItemSize, insertCondition, onContentsChanged);
    }
}
