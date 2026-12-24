package team.lodestar.lodestone.modules.rendering.material;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.renderer.RenderStateShard;
import team.lodestar.lodestone.modules.rendering.uniform.UniformData;
import team.lodestar.lodestone.registry.client.LodestoneShaders;
import team.lodestar.lodestone.systems.rendering.StateShards;

import static net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS;
import static net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_PARTICLES;

public interface MaterialPreset {

    MaterialPreset PARTICLE = b -> b.texture(LOCATION_PARTICLES).shader(LodestoneShaders.LODESTONE_PARTICLE).format(DefaultVertexFormat.PARTICLE).lightmap();
    MaterialPreset BLOCK_PARTICLE = b -> b.texture(LOCATION_BLOCKS).shader(LodestoneShaders.LODESTONE_PARTICLE).format(DefaultVertexFormat.PARTICLE).lightmap();
    MaterialPreset BLOCK = b -> b.texture(LOCATION_BLOCKS).shader(LodestoneShaders.LODESTONE_TEXTURE).lightmap();
    MaterialPreset TEXT = b -> b.shader(LodestoneShaders.LODESTONE_TEXT);

    MaterialPreset TRANSLUCENT = LodestoneMaterialBuilder::translucent;
    MaterialPreset ADDITIVE = LodestoneMaterialBuilder::additive;

    MaterialPreset DEPTH_WRITE = b -> b.state(StateShards.DEPTH_WRITE);
    MaterialPreset COLOR_WRITE = b -> b.state(StateShards.COLOR_WRITE);


    MaterialPreset CULLING = LodestoneMaterialBuilder::cull;
    MaterialPreset LIGHTMAP = LodestoneMaterialBuilder::lightmap;

    LodestoneMaterialBuilder apply(LodestoneMaterialBuilder builder);

}
