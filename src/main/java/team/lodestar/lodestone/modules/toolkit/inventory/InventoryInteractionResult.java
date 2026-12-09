package team.lodestar.lodestone.modules.toolkit.inventory;

import net.minecraft.world.item.*;

public record InventoryInteractionResult(
        InventoryItemStackTransaction internalChanges,
        InventoryItemStackTransaction externalChanges,
        InventoryInteractionResult.InteractionType interactionType) {

    public enum InteractionType {
        INSERT,
        EXTRACT
    }

    public static InventoryInteractionResultBuilder extract() {
        return create(InteractionType.EXTRACT);
    }

    public static InventoryInteractionResultBuilder insert() {
        return create(InteractionType.INSERT);
    }

    public static InventoryInteractionResultBuilder create(InteractionType interactionType) {
        return new InventoryInteractionResultBuilder(interactionType);
    }

    public boolean wasChanged() {
        return internalChanges.wasChanged() || externalChanges.wasChanged();
    }

    public ItemStack getTransferredItem() {
        return switch (interactionType()) {
            case INSERT -> internalChanges.getNonEmpty();
            case EXTRACT -> externalChanges.getNonEmpty();
        };
    }
}