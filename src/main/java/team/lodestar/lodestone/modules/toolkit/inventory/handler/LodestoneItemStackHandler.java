package team.lodestar.lodestone.modules.toolkit.inventory.handler;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.neoforged.neoforge.items.ItemStackHandler;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryGroupingSystem;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryInsertCondition;
import team.lodestar.lodestone.modules.toolkit.inventory.InventoryInteractionResult;
import team.lodestar.lodestone.modules.toolkit.inventory.ItemStackTransaction;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.*;

/**
 * An extension of the ItemStackHandler class, designed to work well when several inventories are relevant in a singular context, such as a block that stores multiple types of items in different lists.
 */
public class LodestoneItemStackHandler extends ItemStackHandler {

    protected final int slotCount;
    protected final int allowedItemSize;
    protected final InventoryGroupingSystem groupingSystem;
    protected final InventoryInsertCondition insertCondition;
    protected final Runnable contentsChangeBehavior;

    protected ArrayList<ItemStack> nonEmptyItemStacks = new ArrayList<>();

    private int filledSlots;

    public static LodestoneItemStackHandlerBuilder create() {
        return new LodestoneItemStackHandlerBuilder();
    }

    public LodestoneItemStackHandler(int slotCount, int allowedItemSize, InventoryGroupingSystem groupingSystem, InventoryInsertCondition insertCondition, Runnable contentsChangeBehavior) {
        super(slotCount);
        this.slotCount = slotCount;
        this.allowedItemSize = allowedItemSize;
        this.groupingSystem = groupingSystem;
        this.insertCondition = insertCondition;
        this.contentsChangeBehavior = contentsChangeBehavior;
    }

    public int getSlotCount() {
        return slotCount;
    }

    public int getAllowedItemSize() {
        return allowedItemSize;
    }

    public InventoryGroupingSystem getGroupingSystem() {
        return groupingSystem;
    }

    public InventoryInsertCondition getInsertCondition() {
        return insertCondition;
    }

    public NonNullList<ItemStack> getStacks() {
        return stacks;
    }

    public ArrayList<ItemStack> getNonEmptyStacks() {
        return nonEmptyItemStacks;
    }

    public boolean isEmpty() {
        return nonEmptyItemStacks.isEmpty();
    }

    public int getFilledSlotCount() {
        return filledSlots;
    }

    @Override
    public void onContentsChanged(int slot) {
        updateCaches();
        if (contentsChangeBehavior != null) {
            contentsChangeBehavior.run();
        }
    }

    @Override
    public int getSlots() {
        return slotCount;
    }

    @Override
    public int getSlotLimit(int slot) {
        return allowedItemSize;
    }

    @Override
    public boolean isItemValid(int slot, @Nonnull ItemStack stack) {
        if (insertCondition != null && !insertCondition.canInsert(stack)) {
            return false;
        }
        if (groupingSystem != null) {
            return groupingSystem.canInsert(stack, slot);
        }
        return true;
    }

    public boolean canPlayerInsert(int slot) {
        if (groupingSystem != null) {
            return groupingSystem.canPlayerInsert(slot);
        }
        return true;
    }

    public void updateCaches() {
        nonEmptyItemStacks.clear();
        filledSlots = 0;
        for (ItemStack stack : getStacks()) {
            if (stack.isEmpty()) {
                continue;
            }
            nonEmptyItemStacks.add(stack);
            filledSlots++;
        }
    }

    public void ensureSize() {
        int slots = getSlotCount();
        if (stacks.size() != slots) {
            var updated = NonNullList.withSize(slots, ItemStack.EMPTY);
            for (int i = 0; i < stacks.size(); i++) {
                if (i >= slots) {
                    continue;
                }
                updated.set(i, stacks.get(i));
            }
            stacks = updated;
        }
    }

    public void load(HolderLookup.Provider provider, CompoundTag compound) {
        load(provider, compound, "inventory");
    }

    public void load(HolderLookup.Provider provider, CompoundTag compound, String name) {
        ensureSize();
        deserializeNBT(provider, compound.getCompound(name));
        updateCaches();
    }

    public void save(HolderLookup.Provider provider, CompoundTag compound) {
        save(provider, compound, "inventory");
    }

    public void save(HolderLookup.Provider provider, CompoundTag compound, String name) {
        compound.put(name, serializeNBT(provider));
    }

    public void clear() {
        ensureSize();
        for (int i = 0; i < getSlotCount(); i++) {
            setStackInSlot(i, ItemStack.EMPTY);
        }
    }

    public void dumpItems(Level level, BlockPos pos) {
        dumpItems(level, pos.getCenter());
    }

    public void dumpItems(Level level, Vec3 pos) {
        ensureSize();
        for (int i = 0; i < getSlotCount(); i++) {
            if (!getStackInSlot(i).isEmpty()) {
                level.addFreshEntity(new ItemEntity(level, pos.x(), pos.y(), pos.z(), getStackInSlot(i)));
                setStackInSlot(i, ItemStack.EMPTY);
            }
        }
    }

    public final boolean interact(ServerLevel level, Player player, InteractionHand hand) {
        var result = performInteraction(level, player, hand);
        return result.map(InventoryInteractionResult::wasChanged).orElse(false);
    }

    public final Optional<InventoryInteractionResult> performInteraction(ServerLevel level, Player player, InteractionHand hand) {
        return performInteraction(level, player, player.getItemInHand(hand));
    }

    public Optional<InventoryInteractionResult> performInteraction(ServerLevel level, Player player, ItemStack heldStack) {
        updateCaches();
        if (heldStack.isEmpty()) {
            var optional = extractItem(level);
            optional.ifPresent(result -> ItemHandlerHelper.giveItemToPlayer(player, result.externalChanges().getUpdated()));
            return optional;
        } else {
            return insertItem(level, heldStack);
        }
    }

    public Optional<InventoryInteractionResult> extractItem(ServerLevel level) {
        return extractItem(level, ItemStack::getCount);
    }

    public Optional<InventoryInteractionResult> extractItem(ServerLevel level, int amount) {
        return extractItem(level, s -> amount);
    }

    public Optional<InventoryInteractionResult> extractItem(ServerLevel level, Function<ItemStack, Integer> amount) {
        if (isEmpty()) {
            return Optional.empty();
        }
        var toExtract = nonEmptyItemStacks.getLast();
        int slot = stacks.indexOf(toExtract);
        var extracted = amount.apply(toExtract);
        var simulated = extractItem(slot, extracted, true);
        if (simulated.equals(ItemStack.EMPTY)) {
            return Optional.empty();
        }
        var taken = extractItem(slot, extracted, false);
        var leftover = taken.copyWithCount(taken.getCount() - extracted);

        var builder = InventoryInteractionResult.extract()
                .internalChange(ItemStackTransaction.updated(toExtract, leftover, slot))
                .externalChange(ItemStackTransaction.updated(ItemStack.EMPTY, taken, slot));
        var result = builder.build();
        processResult(level, result);
        return Optional.of(result);
    }

    public Optional<InventoryInteractionResult> insertItem(ServerLevel level, ItemStack stack) {
        var simulated = insertItem(level, stack, true);
        if (simulated.isEmpty()) {
            return simulated;
        }
        var result = simulated.get();
        int count = result.internalChanges().getExchangedCount(getAllowedItemSize());
        var input = stack.split(count);
        return insertItem(level, input, false);
    }

    protected Optional<InventoryInteractionResult> insertItem(ServerLevel level, ItemStack stack, boolean simulate) {
        if (stack.isEmpty()) {
            return Optional.empty();
        }
        var remaining = stack.copy();
        var builder = InventoryInteractionResult.insert();
        for (int i = 0; i < getSlots(); i++) {
            var current = getStackInSlot(0);
            var previous = remaining.getCount();
            remaining = insertItem(i, remaining, simulate);
            int addedCount = previous - remaining.getCount();
            var inserted = stack.copyWithCount(addedCount);
            builder.internalChange(ItemStackTransaction.updated(current, inserted, i));
            if (remaining.isEmpty()) {
                break;
            }
        }
        if (!remaining.isEmpty()) {
            return Optional.empty();
        }
        builder.externalChange(ItemStackTransaction.updated(stack, remaining, -1));
        var result = builder.build();
        processResult(level, result);
        return Optional.of(result);
    }

    protected void processResult(ServerLevel level, InventoryInteractionResult result) {

    }
}