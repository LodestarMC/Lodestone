package team.lodestar.lodestone.modules.toolkit.inventory;

public class InventoryInteractionResultBuilder {

    private final InventoryInteractionResult.InteractionType interactionType;
    private ItemStackTransaction internalChange;
    private ItemStackTransaction externalChange;

    public InventoryInteractionResultBuilder(InventoryInteractionResult.InteractionType interactionType) {
        this.interactionType = interactionType;
    }

    public InventoryInteractionResultBuilder internalChange(ItemStackTransaction internalChange) {
        this.internalChange = internalChange;
        return this;
    }

    public InventoryInteractionResultBuilder externalChange(ItemStackTransaction externalChange) {
        this.externalChange = externalChange;
        return this;
    }

    public InventoryInteractionResult build() {
        return new InventoryInteractionResult(internalChange, externalChange, interactionType);
    }

}
