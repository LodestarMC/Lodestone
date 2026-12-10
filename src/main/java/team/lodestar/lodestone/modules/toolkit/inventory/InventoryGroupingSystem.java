package team.lodestar.lodestone.modules.toolkit.inventory;

import net.minecraft.world.item.ItemStack;
import team.lodestar.lodestone.modules.toolkit.inventory.InventorySection.SlotProcessor;
import team.lodestar.lodestone.modules.toolkit.inventory.handler.LodestoneItemStackHandler;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public class InventoryGroupingSystem {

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

    public List<ItemStack> getItemsInSection(LodestoneItemStackHandler inventory, int sectionIndex) {
        return sections.get(sectionIndex).mapSlots(inventory::getStackInSlot);
    }

    public void processSlots(int sectionIndex, Consumer<SlotProcessor> consumer) {
        var section = sections.get(sectionIndex);
        section.processSlots(consumer);
    }

    public <T> List<T> mapSlots(int sectionIndex, IntFunction<T> mapping) {
        var section = sections.get(sectionIndex);
        return section.mapSlots(mapping);
    }

    public boolean canInsert(ItemStack stack, int slot) {
        for (InventorySection inventorySection : sections) {
            if (inventorySection.matches(slot)) {
                return inventorySection.canInsert(stack);
            }
        }
        return true;
    }
}
