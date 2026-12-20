package team.lodestar.lodestone.modules.toolkit.attribute;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;

public class BaseItemAttribute {

    protected final ResourceLocation baseId;
    protected final Holder<Attribute> attribute;
    protected final double defaultPlayerBase;

    public BaseItemAttribute(Holder<Attribute> attribute, double defaultPlayerBase) {
        this(attribute, attribute.getKey().location(), defaultPlayerBase);
    }
    public BaseItemAttribute(Holder<Attribute> attribute, ResourceLocation baseId, double defaultPlayerBase) {
        this.attribute = attribute;
        this.baseId = baseId;
        this.defaultPlayerBase = defaultPlayerBase;
    }

    public ResourceLocation getBaseId() {
        return baseId;
    }

    public Holder<Attribute> getAttribute() {
        return attribute;
    }

    public double getDefaultPlayerBase() {
        return defaultPlayerBase;
    }
}
