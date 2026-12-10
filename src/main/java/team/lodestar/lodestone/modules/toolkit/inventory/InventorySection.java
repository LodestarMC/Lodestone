package team.lodestar.lodestone.modules.toolkit.inventory;

import com.google.common.collect.ImmutableList;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

public class InventorySection {
    protected final int startSlot, endSlot;

    protected InventoryInsertCondition insertCondition = InventoryInsertCondition.TRUE;

    public InventorySection(int slot) {
        this(slot, slot);
    }

    public InventorySection(int startSlot, int endSlot) {
        this.startSlot = startSlot;
        this.endSlot = endSlot;
    }

    public int getSlotCount() {
        return startSlot - endSlot + 1;
    }

    public InventorySection outputOnly() {
        return addInsertCondition(InventoryInsertCondition.FALSE);
    }

    public InventorySection addInsertCondition(InventoryInsertCondition insertCondition) {
        this.insertCondition = insertCondition;
        return this;
    }

    public boolean canInsert(ItemStack stack) {
        return insertCondition.canInsert(stack);
    }

    public boolean matches(int slot) {
        return slot >= startSlot && slot <= endSlot;
    }

    public void processSlots(InventoryGroupingSystem.SectionConsumer consumer) {
        for (int i = startSlot; i <= endSlot; i++) {
            consumer.processSlot(i, i - startSlot);
        }
    }

    public <T> List<T> mapSlots(IntFunction<T> mapping) {
        var result = new ArrayList<T>();
        for (int i = startSlot; i <= endSlot; i++) {
            result.add(mapping.apply(i));
        }
        return ImmutableList.copyOf(result);
    }
}
