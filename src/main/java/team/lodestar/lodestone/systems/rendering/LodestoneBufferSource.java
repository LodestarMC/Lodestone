package team.lodestar.lodestone.systems.rendering;

import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.jetbrains.annotations.NotNull;
import team.lodestar.lodestone.modules.rendering.LodestoneRenderingSystem;
import team.lodestar.lodestone.modules.rendering.material.LodestoneMaterial;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.SequencedMap;
import java.util.function.Supplier;

public class LodestoneBufferSource extends MultiBufferSource.BufferSource {
    protected final Supplier<ByteBufferBuilder> bufferSupplier;

    private final Collection<RenderType> additives = new HashSet<>();
    private final Collection<RenderType> nonAdditives = new HashSet<>();

    protected LodestoneBufferSource() {
        this(()->new ByteBufferBuilder(786432), new LinkedHashMap<>());
    }

    protected LodestoneBufferSource(Supplier<ByteBufferBuilder> bufferSupplier, SequencedMap<RenderType, ByteBufferBuilder> fixedBuffers) {
        super(bufferSupplier.get(), fixedBuffers);
        this.bufferSupplier = bufferSupplier;
    }

    public void endBatches(boolean additives) {
        Collection<RenderType> renderTypes = additives ? getAdditives() : getNonAdditives();
        for (RenderType type : renderTypes) {
            endBatch(type);
        }
    }

    @Override
    public @NotNull VertexConsumer getBuffer(@NotNull RenderType renderType) {
        prepareBuffer(renderType);
        return super.getBuffer(renderType);
    }

    private void prepareBuffer(@NotNull RenderType renderType) {
        if (fixedBuffers.containsKey(renderType)) {
            return;
        }
        fixedBuffers.put(renderType, bufferSupplier.get());
        if (renderType instanceof LodestoneMaterial material) {
            var group = material.isAdditive() ? additives : nonAdditives;
            group.add(renderType);
        }
    }

    @Override
    public void endBatch(@NotNull RenderType renderType) {
        LodestoneRenderingSystem.updateUniforms(renderType);
        super.endBatch(renderType);
        LodestoneRenderingSystem.resetUniforms(renderType);
    }

    public Collection<RenderType> getAdditives() {
        return additives;
    }

    public Collection<RenderType> getNonAdditives() {
        return nonAdditives;
    }
}
