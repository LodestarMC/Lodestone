package team.lodestar.lodestone.modules.toolkit.item;

import net.minecraft.core.component.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.*;
import net.minecraft.world.flag.*;
import net.minecraft.world.food.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.*;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.*;
import team.lodestar.lodestone.modules.toolkit.creative_tab.CategorizedCreativeTab;

import java.util.*;
import java.util.function.Consumer;

@SuppressWarnings("NullableProblems")
public class LodestoneItemProperties extends Item.Properties {
    public static final Map<ResourceKey<CreativeModeTab>, List<ResourceLocation>> TAB_SORTING = new HashMap<>();

    public final ResourceKey<CreativeModeTab> tab;

    public LodestoneItemProperties(DeferredHolder<CreativeModeTab, CreativeModeTab> tab) {
        this(tab.getKey());
    }

    public LodestoneItemProperties(ResourceKey<CreativeModeTab> tab) {
        this.tab = tab;
    }

    public LodestoneItemProperties() {
        this.tab = null;
    }

    public LodestoneItemProperties attributes(Consumer<LodestoneItemAttributeBuilder> consumer) {
        var builder = LodestoneItemAttributeBuilder.create();
        builder.act(consumer);

        if (components == null || !components.map.containsKey(DataComponents.ATTRIBUTE_MODIFIERS)) {
            return attributes(builder.build());
        }
        var object = (ItemAttributeModifiers) components.map.get(DataComponents.ATTRIBUTE_MODIFIERS);
        builder.carryOverOriginal(object);
        return attributes(builder.build());
    }

    public static Item.Properties mergeAttributes(Item.Properties properties, Consumer<LodestoneItemAttributeBuilder> consumer) {
        var components = properties.components;
        var builder = LodestoneItemAttributeBuilder.create();
        builder.act(consumer);

        if (components == null || !components.map.containsKey(DataComponents.ATTRIBUTE_MODIFIERS)) {
            return properties.attributes(builder.build());
        }
        var object = (ItemAttributeModifiers) components.map.get(DataComponents.ATTRIBUTE_MODIFIERS);
        builder.carryOverOriginal(object);
        return properties.attributes(builder.build());
    }

    @Override
    public LodestoneItemProperties food(FoodProperties food) {
        return (LodestoneItemProperties)  super.food(food);
    }

    @Override
    public LodestoneItemProperties stacksTo(int maxStackSize) {
        return (LodestoneItemProperties)  super.stacksTo(maxStackSize);
    }

    @Override
    public LodestoneItemProperties durability(int maxDamage) {
        return (LodestoneItemProperties)  super.durability(maxDamage);
    }

    @Override
    public LodestoneItemProperties craftRemainder(Item craftingRemainingItem) {
        return (LodestoneItemProperties)  super.craftRemainder(craftingRemainingItem);
    }

    @Override
    public LodestoneItemProperties rarity(Rarity rarity) {
        return (LodestoneItemProperties)  super.rarity(rarity);
    }

    @Override
    public LodestoneItemProperties fireResistant() {
        return (LodestoneItemProperties)  super.fireResistant();
    }

    @Override
    public LodestoneItemProperties jukeboxPlayable(ResourceKey<JukeboxSong> song) {
        return (LodestoneItemProperties)  super.jukeboxPlayable(song);
    }

    @Override
    public LodestoneItemProperties setNoRepair() {
        return (LodestoneItemProperties)  super.setNoRepair();
    }

    @Override
    public LodestoneItemProperties requiredFeatures(FeatureFlag... requiredFeatures) {
        return (LodestoneItemProperties)  super.requiredFeatures(requiredFeatures);
    }

    @Override
    public <T> LodestoneItemProperties component(DataComponentType<T> component, T value) {
        return (LodestoneItemProperties)  super.component(component, value);
    }

    @Override
    public LodestoneItemProperties attributes(ItemAttributeModifiers attributes) {
        return (LodestoneItemProperties)  super.attributes(attributes);
    }

    public static void addToTabSorting(ResourceLocation itemId, Item.Properties properties) {
        if (properties instanceof LodestoneItemProperties lodestoneItemProperties) {
            if (lodestoneItemProperties.tab == null) {
                return;
            }
            TAB_SORTING.computeIfAbsent(lodestoneItemProperties.tab, (key) -> new ArrayList<>()).add(itemId);
        }
    }

    public static void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() instanceof CategorizedCreativeTab) {
            return;
        }
        var tabKey = event.getTabKey();
        if (TAB_SORTING.containsKey(tabKey)) {
            TAB_SORTING.get(tabKey).stream().map(BuiltInRegistries.ITEM::get)
                    .filter(s -> !event.getParentEntries().contains(s.getDefaultInstance()))
                    .forEach(event::accept);
        }
    }
}