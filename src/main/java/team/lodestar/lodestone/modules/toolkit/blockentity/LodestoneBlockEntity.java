package team.lodestar.lodestone.modules.toolkit.blockentity;

import com.mojang.serialization.Codec;
import net.minecraft.core.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;
import team.lodestar.lodestone.helpers.block.*;
import team.lodestar.lodestone.modules.toolkit.block.LodestoneEntityBlock;
import team.lodestar.lodestone.modules.toolkit.blockentity.LodestoneBlockEntityTicker.BlockEntityTickerAttachment;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple block entity with various methods normally found inside of Block delegated here from {@link LodestoneEntityBlock}
 */
@SuppressWarnings("NullableProblems")
public class LodestoneBlockEntity extends BlockEntity {

    List<BlockEntityTickerAttachment> tickers;

    public LodestoneBlockEntity(LodestoneBlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public final void attachTicker(@Nullable BlockEntityTickerAttachment ticker) {
        if (ticker == null) {
            return;
        }
        if (tickers == null) {
            tickers = new ArrayList<>();
        }
        tickers.add(ticker);
    }

    @Override
    public LodestoneBlockEntityType<?> getType() {
        return (LodestoneBlockEntityType<?>) super.getType();
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider pRegistries) {
        return this.saveWithoutMetadata(pRegistries);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public void onBreak(@Nullable Player player) {
    }

    public void onPlace(LivingEntity placer, ItemStack stack) {
    }

    public void onNeighborUpdate(BlockState state, BlockPos pos, BlockPos neighbor) {
    }

    public ItemStack onClone(BlockState state, HitResult target, BlockGetter level, BlockPos pos, Player player) {
        return state.getBlock().asItem().getDefaultInstance();
    }

    public ItemInteractionResult onUse(Player pPlayer, InteractionHand pHand) {
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    public InteractionResult onUseWithoutItem(Player pPlayer) {
        return InteractionResult.PASS;
    }

    public ItemInteractionResult onUseWithItem(Player pPlayer, ItemStack pStack, InteractionHand pHand) {
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    public void onEntityInside(BlockState state, Level level, BlockPos pos, Entity entity) {

    }

    public void serverTick(ServerLevel level) {

    }

    public void clientTick(Level level) {

    }

    public void commonTick(Level level) {
    }


    public void playSound(SoundEvent soundEvent) {
        playSound(soundEvent, 1);
    }

    public void playSound(SoundEvent soundEvent, float volume) {
        playSound(soundEvent, volume, 1);
    }

    public void playSound(SoundEvent soundEvent, float volume, float pitch) {
        level.playSound(null, worldPosition, soundEvent, SoundSource.BLOCKS, volume, pitch);
    }

    public void setDirty() {
        BlockStateHelper.updateState(level, worldPosition);
    }

    public void notifyObservers() {
        assert level != null;
        getBlockState().updateNeighbourShapes(level, worldPosition, 2);
    }

    public Block getBlock() {
        return getBlockState().getBlock();
    }
    public ContainerLevelAccess createContainerAccess() {
        assert level != null;
        return ContainerLevelAccess.create(level, getBlockPos());
    }

    public <T> void save(CompoundTag tag, Codec<T> codec, String name, @Nullable T value) {
        if (value != null) {
            codec.encodeStart(NbtOps.INSTANCE, value).result().ifPresent(nbt -> tag.put(name, nbt));
        }
    }

    public <T> T load(CompoundTag tag, Codec<T> codec, String name) {
        return codec.parse(NbtOps.INSTANCE, tag.get(name)).result().orElse(null);
    }
}