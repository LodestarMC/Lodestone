package team.lodestar.lodestone.modules.toolkit.inventory;

import net.minecraft.world.item.ItemStack;
import team.lodestar.lodestone.modules.toolkit.inventory.handler.LodestoneItemStackHandler;

import java.util.Arrays;
import java.util.List;

public class InventoryGroupingSystem extends InventoryInsertCondition {

    protected final List<InventorySection> sections;

    public InventoryGroupingSystem(InventorySection... sections) {
        this.sections = Arrays.stream(sections).toList();
    }

    public void processSection(LodestoneItemStackHandler inventory, int sectionIndex, SectionConsumer consumer) {
        var section = sections.get(sectionIndex);
        int start = section.startSlot;
        int end = section.endSlot;
        for (int i = start; i <= end; i++) {
            consumer.processSlot(inventory, i);
        }
    }

    @Override
    public boolean canInsert(LodestoneItemStackHandler inventory, ItemStack stack, int slot) {
        for (InventorySection inventorySection : sections) {
            if (inventorySection.matches(slot)) {
                return inventorySection.canInsert(inventory, stack);
            }
        }
        return true;
    }


    public interface SectionConsumer {
        void processSlot(LodestoneItemStackHandler inventory, int index);
    }

    public static class InventorySection {
        protected final int startSlot, endSlot;

        public InventorySection(int slot) {
            this(slot, slot);
        }

        public InventorySection(int startSlot, int endSlot) {
            this.startSlot = startSlot;
            this.endSlot = endSlot;
        }

        public boolean canInsert(LodestoneItemStackHandler inventory, ItemStack stack) {
            return false;
        }

        public boolean matches(int slot) {
            return slot >= startSlot && slot <= endSlot;
        }
    }
}
