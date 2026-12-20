package team.lodestar.lodestone.mixin.modules.toolkit.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.neoforged.neoforge.common.util.AttributeUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import team.lodestar.lodestone.modules.toolkit.attribute.BaseItemAttributeRegistry;

@Mixin(AttributeUtil.class)
public class AttributeUtilMixin {
    @WrapOperation(method = "applyTextFor",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/attributes/Attribute;getBaseId()Lnet/minecraft/resources/ResourceLocation;"))
    private static ResourceLocation waywardAttributes$markAttributeAsBase(Attribute instance, Operation<ResourceLocation> original, @Local(name = "modif") AttributeModifier modif) {
        var id = BaseItemAttributeRegistry.getBaseId(modif);
        return id.orElseGet(() -> original.call(instance));
    }
}