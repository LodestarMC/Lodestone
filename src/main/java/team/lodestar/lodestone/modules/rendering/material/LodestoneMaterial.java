package team.lodestar.lodestone.modules.rendering.material;

import com.mojang.blaze3d.systems.*;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.renderer.*;
import org.jetbrains.annotations.ApiStatus;
import team.lodestar.lodestone.systems.rendering.StateShards;
import team.lodestar.lodestone.modules.rendering.uniform.UniformData;

import javax.annotation.*;
import java.util.*;
import java.util.function.Consumer;

public class LodestoneMaterial extends RenderType {

    private final HashMap<Object, LodestoneMaterial> copies = new HashMap<>();

    private final RenderType.CompositeState stateData;
    private final UniformData uniformData;

    private final RenderType.OutlineProperty outlineProperty;
    private final RenderType outline;

    private final boolean isAdditive;

    public static LodestoneMaterialBuilder create(String id) {
        return new LodestoneMaterialBuilder(id);
    }

    public static LodestoneMaterialBuilder create(String id, MaterialPreset... presets) {
        return create(id).apply(presets);
    }

    public static LodestoneMaterialBuilder create(String id, List<MaterialPreset> presets) {
        return create(id).apply(presets);
    }

    @ApiStatus.Internal
    protected LodestoneMaterial(LodestoneMaterialBuilder builder, CompositeState stateData, UniformData uniformData) {
        super(builder.id, builder.vertexFormat, builder.vertexMode, builder.bufferSize, builder.crumbling, builder.sorting,
                () -> setupState(stateData),
                () -> clearState(stateData));
        this.stateData = stateData;
        this.uniformData = uniformData;
        this.outline = builder.outline;
        this.outlineProperty = builder.outlineProperty;
        this.isAdditive = builder.additive;
    }

    public CompositeState getStateData() {
        return stateData;
    }

    public @Nullable UniformData getUniformData() {
        return uniformData;
    }

    public LodestoneMaterial dynamicCopy(Object key, Consumer<LodestoneMaterialBuilder> modifier) {
        if (!copies.containsKey(key)) {
            var builder = create(name);
            builder.copyFrom(stateData, uniformData, outline);
            modifier.accept(builder);
            copies.put(key, builder.build());
        }
        return copies.get(key);
    }

    public LodestoneMaterialBuilder modify() {
        return modify(name);
    }

    public LodestoneMaterialBuilder modify(String newId) {
        return new LodestoneMaterialBuilder(newId).copyFrom(stateData, uniformData, outline);
    }

    @Override
    public Optional<RenderType> outline() {
        return Optional.ofNullable(outline);
    }

    @Override
    public boolean isOutline() {
        return outlineProperty.equals(OutlineProperty.IS_OUTLINE);
    }

    @Override
    public String toString() {
        return "LodestoneMaterial[" + name + ":" + stateData + ":" + uniformData + "]";
    }

    @Override
    public void draw(MeshData meshData) {
        //TODO: Test whatever this was
        //I think there's a better way to do this, but this makes sure our depth writing is correct
        RenderSystem.depthMask(stateData.writeMaskState.writeDepth);
        this.setupRenderState();
        BufferUploader.drawWithShader(meshData);
        this.clearRenderState();
    }

    public boolean isAdditive() {
        return isAdditive;
    }

    private static void clearState(CompositeState state) {
        state.states.forEach(RenderStateShard::clearRenderState);
    }

    private static void setupState(CompositeState state) {
        state.states.forEach(RenderStateShard::setupRenderState);
    }
}