package team.lodestar.lodestone.modules.toolkit.inventory;

import com.google.common.collect.ImmutableList;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.ArrayUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public class InventorySection {
    protected final int startSlot, endSlot;

    protected InventoryInsertCondition insertCondition = InventoryInsertCondition.TRUE;
    protected boolean accessibleByPlayer = true;

    public InventorySection(int slot) {
        this(slot, slot);
    }

    public InventorySection(int startSlot, int endSlot) {
        this.startSlot = startSlot;
        this.endSlot = endSlot;
    }

    public int getSlotCount() {
        return endSlot - startSlot + 1;
    }

    public InventorySection addInsertCondition(InventoryInsertCondition insertCondition) {
        this.insertCondition = insertCondition;
        return this;
    }

    public InventorySection disablePlayerAccess() {
        this.accessibleByPlayer = false;
        return this;
    }

    public boolean canInsert(ItemStack stack) {
        return insertCondition == null || insertCondition.canInsert(stack);
    }

    public boolean matches(int slot) {
        return slot >= startSlot && slot <= endSlot;
    }

    public void processSlots(Consumer<SlotProcessor> consumer) {
        SlotProcessor processor = new SlotProcessor();
        for (int i = startSlot; i <= endSlot; i++) {
            processor.slotIndex = i;
            processor.relativeIndex = i - startSlot;
            consumer.accept(processor);
        }
    }

    public <T> List<T> mapSlots(IntFunction<T> mapping) {
        var result = new ArrayList<T>();
        processSlots(p -> result.add(mapping.apply(p.slotIndex)));
        return ImmutableList.copyOf(result);
    }

    public int[] getSlotArray() {
        return ArrayUtils.toPrimitive(mapSlots(s -> s).toArray(Integer[]::new));
    }

    public static class SlotProcessor {

        private int slotIndex, relativeIndex;

        public int getSlotIndex() {
            return slotIndex;
        }

        public int getRelativeIndex() {
            return relativeIndex;
        }

        public void addSlot(LodestoneBlockEntityContainer<?> container, int x, int y) {
            container.addSlot(slotIndex, x, y);
        }
    }
}
