package team.lodestar.lodestone.systems.rendering.rendeertype;

import net.minecraft.client.renderer.*;
import net.minecraft.resources.*;
import team.lodestar.lodestone.modules.rendering.material.LodestoneMaterialBuilder;
import team.lodestar.lodestone.modules.rendering.material.state.StateDataBuilder;
import team.lodestar.lodestone.modules.rendering.uniform.UniformData;
import team.lodestar.lodestone.modules.rendering.uniform.UniformDataBuilder;

import java.util.*;

/**
 * A token representing a texture-unique material
 * Each unique token will create a unique render type and as such tokens are cached depending on the texture.
 */
public class TextureMaterialToken {

    private static final HashMap<ResourceLocation, TextureMaterialToken> CACHED_TEXTURE_TOKENS = new HashMap<>();
    private static final HashMap<RenderStateShard.TextureStateShard, TextureMaterialToken> CACHED_STATE_TOKENS = new HashMap<>();

    private final ResourceLocation texture;

    public static TextureMaterialToken createToken(ResourceLocation texture) {
        return CACHED_TEXTURE_TOKENS.computeIfAbsent(texture, TextureMaterialToken::new);
    }

    public static TextureMaterialToken createToken(RenderStateShard.TextureStateShard texture) {
        return CACHED_STATE_TOKENS.computeIfAbsent(texture, TextureMaterialToken::new);
    }

    protected TextureMaterialToken(RenderStateShard.TextureStateShard texture) {
        this(texture.cutoutTexture().orElseThrow());
    }

    public TextureMaterialToken(ResourceLocation texture) {
        this.texture = texture;
    }

    protected void writeTokenData(LodestoneMaterialBuilder builder) {
        builder.texture(this);
    }

    public ConfiguredTextureMaterialToken withStateData(RenderStateShard... data) {
        return withStateData(Arrays.asList(data));
    }

    public ConfiguredTextureMaterialToken withStateData(Collection<RenderStateShard> data) {
        var builder = StateDataBuilder.create();
        builder.shards(data);
        return withStateData(builder);
    }

    public ConfiguredTextureMaterialToken withStateData(StateDataBuilder data) {
        return configure().withStateData(data);
    }

    public ConfiguredTextureMaterialToken withUniformData(UniformData data) {
        return withUniformData(data.modify());
    }

    public ConfiguredTextureMaterialToken withUniformData(UniformDataBuilder data) {
        return configure().withUniformData(data);
    }

    protected ConfiguredTextureMaterialToken configure() {
        return new ConfiguredTextureMaterialToken(this);
    }

    public ResourceLocation getTexture() {
        return texture;
    }

    @Override
    public String toString() {
        return "RenderTypeToken{texture=" + texture + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TextureMaterialToken that = (TextureMaterialToken) o;
        return Objects.equals(texture, that.texture);
    }

    @Override
    public int hashCode() {
        return Objects.hash(texture);
    }
}