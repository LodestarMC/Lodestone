package team.lodestar.lodestone.modules.toolkit.item;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import team.lodestar.lodestone.modules.toolkit.attribute.BaseItemAttribute;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE;

public class LodestoneItemAttributeBuilder {

    private final List<Entry> entries = new ArrayList<>();

    private EquipmentSlotGroup group = EquipmentSlotGroup.MAINHAND;
    private AttributeModifier.Operation operation = ADD_VALUE;

    public static LodestoneItemAttributeBuilder create() {
        return new LodestoneItemAttributeBuilder();
    }

    public LodestoneItemAttributeBuilder act(Consumer<LodestoneItemAttributeBuilder> consumer) {
        consumer.accept(this);
        return this;
    }

    public LodestoneItemAttributeBuilder setEquipmentSlot(EquipmentSlotGroup group) {
        this.group = group;
        return this;
    }

    public LodestoneItemAttributeBuilder setOperation(AttributeModifier.Operation operation) {
        this.operation = operation;
        return this;
    }

    public LodestoneItemAttributeBuilder setMissingValue(BaseItemAttribute baseAttribute, double amount) {
        if (entries.stream().anyMatch(e -> e.modifier().id().equals(baseAttribute.getBaseId()))) {
            return this;
        }
        return setValue(baseAttribute, amount, operation);
    }

    public LodestoneItemAttributeBuilder setValue(BaseItemAttribute baseAttribute, double amount) {
        return setValue(baseAttribute, amount, operation);
    }

    public LodestoneItemAttributeBuilder setValue(BaseItemAttribute baseAttribute, double amount, AttributeModifier.Operation modifier) {
        return setValue(baseAttribute.getAttribute().getDelegate(), new AttributeModifier(baseAttribute.getBaseId(), amount - baseAttribute.getDefaultPlayerBase(), modifier), group);
    }

    public LodestoneItemAttributeBuilder carryOverOriginal(ItemAttributeModifiers attributes) {
        entries.addAll(attributes.modifiers());
        return this;
    }

    public LodestoneItemAttributeBuilder setValue(Holder<Attribute> attribute, AttributeModifier modifier, EquipmentSlotGroup slot) {
        this.entries.add(new Entry(attribute, modifier, slot));
        return this;
    }

    public ItemAttributeModifiers build() {
        return new ItemAttributeModifiers(ImmutableList.copyOf(entries), true);
    }
}