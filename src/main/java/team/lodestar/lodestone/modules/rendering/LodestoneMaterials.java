package team.lodestar.lodestone.modules.rendering;

import com.mojang.blaze3d.systems.*;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.resources.ResourceLocation;
import team.lodestar.lodestone.modules.rendering.material.LodestoneMaterial;
import team.lodestar.lodestone.modules.rendering.material.state.StateDataBuilder;
import team.lodestar.lodestone.modules.rendering.uniform.UniformDataBuilder;
import team.lodestar.lodestone.systems.rendering.rendeertype.*;
import team.lodestar.lodestone.modules.rendering.uniform.UniformData;

import static com.mojang.blaze3d.platform.GlStateManager.*;
import static team.lodestar.lodestone.modules.rendering.material.MaterialPreset.*;
import static team.lodestar.lodestone.modules.rendering.material.MaterialPreset.CULLING;
import static team.lodestar.lodestone.modules.rendering.material.MaterialPreset.LIGHTMAP;
import static team.lodestar.lodestone.modules.rendering.uniform.UniformData.*;
import static team.lodestar.lodestone.registry.client.LodestoneShaders.*;

@SuppressWarnings({"deprecation", "unused", "UnusedReturnValue"})
public class LodestoneMaterials {

    public static final Runnable TRANSPARENT_FUNCTION = () -> RenderSystem.blendFuncSeparate(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA);
    public static final Runnable ADDITIVE_FUNCTION = () -> RenderSystem.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE);

    public static final LodestoneMaterial ADDITIVE_PARTICLE = LodestoneMaterial.create("additive_particle", PARTICLE, ADDITIVE).build();
    public static final LodestoneMaterial ADDITIVE_BLOCK_PARTICLE = LodestoneMaterial.create("additive_block_particle", BLOCK_PARTICLE, ADDITIVE).build();
    public static final LodestoneMaterial ADDITIVE_BLOCK = LodestoneMaterial.create("additive_block", BLOCK, ADDITIVE).build();

    public static final LodestoneMaterial TRANSPARENT_PARTICLE = LodestoneMaterial.create("transparent_particle", PARTICLE, TRANSLUCENT).build();
    public static final LodestoneMaterial TRANSPARENT_BLOCK_PARTICLE = LodestoneMaterial.create("transparent_block_particle", BLOCK_PARTICLE, TRANSLUCENT).build();
    public static final LodestoneMaterial TRANSPARENT_BLOCK = LodestoneMaterial.create("transparent_block", BLOCK, TRANSLUCENT).build();

    public static final LodestoneMaterial LUMITRANSPARENT_PARTICLE = LodestoneMaterial.create("lumitransparent_particle", PARTICLE, TRANSLUCENT, LUMINESCENCE_AS_ALPHA).build();
    public static final LodestoneMaterial LUMITRANSPARENT_BLOCK_PARTICLE = LodestoneMaterial.create("lumitransparent_block_particle", BLOCK_PARTICLE, TRANSLUCENT, LUMINESCENCE_AS_ALPHA).build();
    public static final LodestoneMaterial LUMITRANSPARENT_BLOCK = LodestoneMaterial.create("lumitransparent_block", BLOCK, TRANSLUCENT, LUMINESCENCE_AS_ALPHA).build();

    public static final MaterialProvider CUTOUT_TEXTURE = new MaterialProvider("cutout_texture", LODESTONE_TEXTURE, CULLING, LIGHTMAP);
    public static final MaterialProvider DISTORTED_CUTOUT_TEXTURE = new MaterialProvider("distorted_cutout_texture", DISTORTED_TEXTURE, CULLING, LIGHTMAP);
    public static final MaterialProvider TRIANGLE_MAPPED_CUTOUT_TEXTURE = new MaterialProvider("triangle_mapped_cutout_texture", LODESTONE_TEXTURE, CULLING, LIGHTMAP);

    public static final MaterialProvider CUTOUT_TEXT = new MaterialProvider("cutout_text", TEXT, CULLING, LIGHTMAP);

    public static final MaterialProvider TRANSPARENT_TEXT = new MaterialProvider("transparent_text", TEXT, TRANSLUCENT, LIGHTMAP);
    public static final MaterialProvider ADDITIVE_TEXT = new MaterialProvider("additive_text", TEXT, TRANSLUCENT, LIGHTMAP);

    public static final MaterialProvider TRANSPARENT_TEXTURE = new MaterialProvider("transparent_texture", LODESTONE_TEXTURE, TRANSLUCENT, CULLING, LIGHTMAP);
    public static final MaterialProvider TRANSPARENT_DISTORTED_TEXTURE = new MaterialProvider("transparent_distorted_texture", DISTORTED_TEXTURE, TRANSLUCENT, CULLING, LIGHTMAP);
    public static final MaterialProvider TRANSPARENT_TEXTURE_TRIANGLE = new MaterialProvider("transparent_triangle_texture", TRIANGLE_TEXTURE, TRANSLUCENT, CULLING, LIGHTMAP);
    public static final MaterialProvider TRANSPARENT_TWO_SIDED_TEXTURE_TRIANGLE = new MaterialProvider("transparent_two_sided_triangle_texture", TWO_SIDED_TRIANGLE_TEXTURE, TRANSLUCENT, CULLING, LIGHTMAP);
    public static final MaterialProvider TRANSPARENT_ROUNDED_TEXTURE_TRIANGLE = new MaterialProvider("transparent_rounded_triangle_texture", ROUNDED_TRIANGLE_TEXTURE, TRANSLUCENT, CULLING, LIGHTMAP);
    public static final MaterialProvider TRANSPARENT_NINE_SLICE_TEXTURE = new MaterialProvider("transparent_nine_slice_texture", NINE_SLICE, TRANSLUCENT, CULLING, LIGHTMAP);
    public static final MaterialProvider TRANSPARENT_DISTORTED_NINE_SLICE_TEXTURE = new MaterialProvider("transparent_distorted_nine_slice_texture", DISTORTED_NINE_SLICE_TEXTURE, TRANSLUCENT, CULLING, LIGHTMAP);

    public static final MaterialProvider ADDITIVE_TEXTURE = new MaterialProvider("additive_texture", LODESTONE_TEXTURE, ADDITIVE, CULLING, LIGHTMAP);
    public static final MaterialProvider ADDITIVE_DISTORTED_TEXTURE = new MaterialProvider("additive_distorted_texture", DISTORTED_TEXTURE, ADDITIVE, CULLING, LIGHTMAP);
    public static final MaterialProvider ADDITIVE_TEXTURE_TRIANGLE = new MaterialProvider("additive_triangle_texture", TRIANGLE_TEXTURE, ADDITIVE, CULLING, LIGHTMAP);
    public static final MaterialProvider ADDITIVE_TWO_SIDED_TEXTURE_TRIANGLE = new MaterialProvider("additive_two_sided_triangle_texture", TWO_SIDED_TRIANGLE_TEXTURE, ADDITIVE, CULLING, LIGHTMAP);
    public static final MaterialProvider ADDITIVE_ROUNDED_TEXTURE_TRIANGLE = new MaterialProvider("additive_rounded_triangle_texture", ROUNDED_TRIANGLE_TEXTURE, ADDITIVE, CULLING, LIGHTMAP);
    public static final MaterialProvider ADDITIVE_NINE_SLICE_TEXTURE = new MaterialProvider("additive_nine_slice_texture", NINE_SLICE, ADDITIVE, CULLING, LIGHTMAP);
    public static final MaterialProvider ADDITIVE_DISTORTED_NINE_SLICE_TEXTURE = new MaterialProvider("additive_distorted_nine_slice_texture", DISTORTED_NINE_SLICE_TEXTURE, ADDITIVE, CULLING, LIGHTMAP);


    public static final LodestoneMaterial MATERIAL;

    static {
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath("mod", "texture");
        UniformDataBuilder uniformData = UniformData.create();
        StateDataBuilder stateData = StateDataBuilder.create();

        uniformData.setUniform("uniform", 1);
        stateData.set(RenderStateShard.TRANSLUCENT_TRANSPARENCY);

        TextureMaterialToken token = TextureMaterialToken.createToken(texture).withUniformData(uniformData).withStateData(stateData);
        MATERIAL = ADDITIVE_TWO_SIDED_TEXTURE_TRIANGLE.apply(token);
    }
}