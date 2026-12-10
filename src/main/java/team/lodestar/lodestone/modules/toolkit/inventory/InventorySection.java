package team.lodestar.lodestone.modules.toolkit.inventory;

import com.google.common.collect.ImmutableList;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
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

    public void processSlots(Consumer<SlotProcessor> consumer) {
        SlotProcessor processor = new SlotProcessor();
        for (int i = startSlot; i <= endSlot; i++) {
            processor.slotIndex = i;
            processor.sectionIndex = i - startSlot;
            consumer.accept(processor);
        }
    }

    public <T> List<T> mapSlots(IntFunction<T> mapping) {
        var result = new ArrayList<T>();
        processSlots(p -> result.add(mapping.apply(p.slotIndex)));
        return ImmutableList.copyOf(result);
    }

    public static class SlotProcessor {

        private int slotIndex, sectionIndex;

        public int getSlotIndex() {
            return slotIndex;
        }

        public int getSectionIndex() {
            return sectionIndex;
        }

        public void addSlot(LodestoneBlockEntityContainer<?> container, int x, int y) {
            container.addSlot(slotIndex, x, y);
        }
    }
}
