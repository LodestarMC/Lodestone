package team.lodestar.lodestone.modules.toolkit.attribute;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.Optional;

public class BaseItemAttributeRegistry {

    protected static final HashMap<ResourceLocation, BaseItemAttribute> REGISTRY = new HashMap<>();

    public static final BaseItemAttribute ATTACK_DAMAGE = register(Attributes.ATTACK_DAMAGE, Item.BASE_ATTACK_DAMAGE_ID, 1);
    public static final BaseItemAttribute ATTACK_SPEED = register(Attributes.ATTACK_SPEED, Item.BASE_ATTACK_SPEED_ID, 4);

    public static BaseItemAttribute register(Holder<Attribute> attribute, ResourceLocation id, double defaultPlayerBase) {
        return register(new BaseItemAttribute(attribute, id, defaultPlayerBase));
    }

    public static BaseItemAttribute register(BaseItemAttribute definition) {
        REGISTRY.put(definition.getBaseId(), definition);
        return definition;
    }

    public static Optional<ResourceLocation> getBaseId(AttributeModifier modif) {
        var id = modif.id();
        var attribute = REGISTRY.get(id);
        if (attribute != null) {
            return Optional.of(attribute.baseId);
        }
        return Optional.empty();
    }

    public static void init() {

    }
}
