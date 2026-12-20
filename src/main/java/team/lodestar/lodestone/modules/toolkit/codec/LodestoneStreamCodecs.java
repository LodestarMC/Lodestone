package team.lodestar.lodestone.modules.toolkit.codec;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.stream.Stream;

public class LodestoneStreamCodecs {
  public static final StreamCodec<ByteBuf, Vec3> VEC3 = StreamCodec.composite(
          ByteBufCodecs.DOUBLE, Vec3::x,
          ByteBufCodecs.DOUBLE, Vec3::y,
          ByteBufCodecs.DOUBLE, Vec3::z,
          Vec3::new);



  public static <B, O> StreamCodec<B, List<O>> knownSizeList(StreamCodec<B, O> codec, int amount) {
    return StreamCodec.of((buf, value) -> {
      for (int i = 0; i < amount; i++) {
        codec.encode(buf, value.get(i));
      }
    }, buf -> {
      ImmutableList.Builder<O> array = ImmutableList.builderWithExpectedSize(amount);
      for (int i = 0; i < amount; i++) {
        array.add(codec.decode(buf));
      }
      return array.build();
    });
  }

  public static final StreamCodec<ByteBuf, TagKey<Item>> ITEM_TAG_STREAM_CODEC = tagStreamCodec(Registries.ITEM);
  public static final StreamCodec<ByteBuf, TagKey<Block>> BLOCK_TAG_STREAM_CODEC = tagStreamCodec(Registries.BLOCK);
  public static final StreamCodec<ByteBuf, TagKey<EntityType<?>>> ENTITY_TAG_STREAM_CODEC = tagStreamCodec(Registries.ENTITY_TYPE);
  public static final StreamCodec<ByteBuf, TagKey<Fluid>> FLUID_TAG_STREAM_CODEC = tagStreamCodec(Registries.FLUID);

  public static final StreamCodec<ByteBuf, InteractionHand> INTERACTION_HAND_CODEC = ByteBufCodecs.VAR_INT.map(o -> o == 0 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND, Enum::ordinal);

  public static <T> StreamCodec<ByteBuf, TagKey<T>> tagStreamCodec(ResourceKey<Registry<T>> registry) {
    return ResourceLocation.STREAM_CODEC.map(o -> TagKey.create(registry, o), TagKey::location);
  }
}