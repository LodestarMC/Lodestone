package team.lodestar.lodestone.modules.toolkit.inventory;

import net.minecraft.world.item.ItemStack;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class InventoryGroupingSystem extends InventoryInsertCondition {

    protected final List<InventorySection> sections;
    protected final int totalSlots;

    public InventoryGroupingSystem(InventorySection... sections) {
        this.sections = Arrays.stream(sections).toList();
        this.totalSlots = Arrays.stream(sections).mapToInt(InventorySection::getSlotCount).sum();
    }

    public List<InventorySection> getSections() {
        return sections;
    }

    public int getTotalSlots() {
        return totalSlots;
    }

    public void processSlots(int sectionIndex, SectionConsumer consumer) {
        var section = sections.get(sectionIndex);
        int start = section.startSlot;
        int end = section.endSlot;
        for (int i = start; i <= end; i++) {
            consumer.processSlot(i, i-start);
        }
    }

    @Override
    public boolean canInsert(ItemStack stack, int slot) {
        for (InventorySection inventorySection : sections) {
            if (inventorySection.matches(slot)) {
                return inventorySection.canInsert(stack);
            }
        }
        return true;
    }

    public interface SectionConsumer {
        void processSlot(int slotIndex, int sectionIndex);
    }

    public static class InventorySection {
        protected final int startSlot, endSlot;

        protected Predicate<ItemStack> insertCondition = s -> true;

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
            return addInsertCondition(s -> false);
        }

        public InventorySection addInsertCondition(Predicate<ItemStack> insertPredicate) {
            this.insertCondition = insertPredicate;
            return this;
        }

        public boolean canInsert(ItemStack stack) {
            return insertCondition.test(stack);
        }

        public boolean matches(int slot) {
            return slot >= startSlot && slot <= endSlot;
        }
    }
}
