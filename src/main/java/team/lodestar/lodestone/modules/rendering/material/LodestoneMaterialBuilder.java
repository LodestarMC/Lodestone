package team.lodestar.lodestone.modules.rendering.material;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.RenderType.OutlineProperty;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import team.lodestar.lodestone.modules.rendering.material.state.StateDataBuilder;
import team.lodestar.lodestone.systems.rendering.rendeertype.TextureMaterialToken;
import team.lodestar.lodestone.systems.rendering.shader.ShaderHolder;
import team.lodestar.lodestone.modules.rendering.uniform.UniformData;
import team.lodestar.lodestone.modules.rendering.uniform.UniformDataBuilder;

import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.function.Supplier;

import static net.minecraft.client.renderer.RenderStateShard.*;

@SuppressWarnings({"unused", "UnusedReturnValue"})
public class LodestoneMaterialBuilder {

    final String id;

    VertexFormat vertexFormat = DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP;
    Mode vertexMode = Mode.QUADS;

    boolean crumbling = false;
    boolean sorting = true;
    boolean additive = false;
    int bufferSize = 256;

    StateDataBuilder stateBuilder = StateDataBuilder.create();
    UniformDataBuilder uniformBuilder = UniformData.create();

    OutlineProperty outlineProperty = OutlineProperty.NONE;
    RenderType outline;

    public LodestoneMaterialBuilder(String id) {
        this.id = id;
    }

    public LodestoneMaterialBuilder(String id, CompositeState state, UniformData uniform, RenderType outline) {
        this(id);
        for (RenderStateShard shard : state.states) {
            state(shard);
        }
        outline(outline, state.outlineProperty);
        uniformBuilder.mergeChanges(uniform);
    }

    public StateDataBuilder getStateData() {
        return stateBuilder;
    }

    public Optional<UniformDataBuilder> getUniformData() {
        return Optional.ofNullable(uniformBuilder);
    }

    public LodestoneMaterialBuilder apply(MaterialPreset... presets) {
        return apply(Arrays.asList(presets));
    }

    public LodestoneMaterialBuilder apply(Collection<MaterialPreset> presets) {
        for (MaterialPreset preset : presets) {
            preset.apply(this);
        }
        return this;
    }

    public LodestoneMaterialBuilder mergeChanges(StateDataBuilder stateData) {
        stateBuilder.mergeChanges(stateData);
        return this;
    }

    public LodestoneMaterialBuilder mergeChanges(UniformDataBuilder uniformData) {
        uniformBuilder.mergeChanges(uniformData);
        return this;
    }

    public LodestoneMaterialBuilder mergeChanges(UniformData uniformData) {
        uniformBuilder.mergeChanges(uniformData);
        return this;
    }

    public LodestoneMaterialBuilder texture(TextureMaterialToken token) {
        return texture(token.getTexture());
    }

    public LodestoneMaterialBuilder texture(ResourceLocation texture) {
        return state(new TextureStateShard(texture, false, false));
    }

    public LodestoneMaterialBuilder shader(ShaderHolder holder) {
        return state(holder.getShard());
    }

    public LodestoneMaterialBuilder shader(ShaderInstance instance) {
        return shader(()->instance);
    }

    public LodestoneMaterialBuilder shader(Supplier<ShaderInstance> shader) {
        return state(new ShaderStateShard(shader));
    }

    public LodestoneMaterialBuilder cull() {
        return state(CULL);
    }

    public LodestoneMaterialBuilder lightmap() {
        return state(LIGHTMAP);
    }

    public LodestoneMaterialBuilder translucent() {
        additive = false;
        return state(TRANSLUCENT_TRANSPARENCY);
    }

    public LodestoneMaterialBuilder additive() {
        additive = true;
        return state(ADDITIVE_TRANSPARENCY);
    }

    public LodestoneMaterialBuilder state(RenderStateShard shard) {
        stateBuilder.shard(shard);
        return this;
    }

    public LodestoneMaterialBuilder uniform(UniformDataBuilder data) {
        uniformBuilder.mergeChanges(data);
        return this;
    }

    public LodestoneMaterialBuilder uniform(UniformData data) {
        uniformBuilder.mergeChanges(data);
        return this;
    }

    public LodestoneMaterialBuilder format(VertexFormat vertexFormat) {
        this.vertexFormat = vertexFormat;
        return this;
    }

    public LodestoneMaterialBuilder mode(Mode vertexMode) {
        this.vertexMode = vertexMode;
        return this;
    }

    public LodestoneMaterialBuilder bufferSize(int bufferSize) {
        this.bufferSize = bufferSize;
        return this;
    }

    public LodestoneMaterialBuilder outline(RenderType outline, OutlineProperty outlineProperty) {
        this.outline = outline;
        this.outlineProperty = outlineProperty;
        return this;
    }

    public LodestoneMaterial build() {
        var state = stateBuilder.createCompositeState(outlineProperty);
        var uniform = uniformBuilder.build();
        return new LodestoneMaterial(this, state, uniform);
    }
}