package team.lodestar.lodestone.modules.toolkit.inventory;

import net.minecraft.world.item.*;

public class ItemStackTransaction {

    public static final ItemStackTransaction EMPTY = new ItemStackTransaction(ItemStack.EMPTY, ItemStack.EMPTY, -1);

    private final ItemStack original;
    private final ItemStack updated;
    private final int slot;

    protected ItemStackTransaction(ItemStack original, ItemStack updated, int slot) {
        this.original = original;
        this.updated = updated;
        this.slot = slot;
    }

    public static ItemStackTransaction unchanged(ItemStack stack, int slot) {
        return new ItemStackTransaction(stack, stack, slot);
    }

    public static ItemStackTransaction updated(ItemStack original, ItemStack updated, int slot) {
        return new ItemStackTransaction(original, updated, slot);
    }

    public ItemStack getOriginal() {
        return original;
    }

    public ItemStack getUpdated() {
        return updated;
    }

    public ItemStack getNonEmpty() {
        var original = getOriginal();
        if (original.isEmpty()) {
            return getUpdated();
        }
        return original;
    }

    public int getSlot() {
        return slot;
    }

    public int getExchangedCount(int clamp) {
        int leftover = updated.getCount() - original.getCount();
        return Math.min(leftover, clamp);
    }

    public boolean wasChanged() {
        return !original.equals(updated);
    }
}
