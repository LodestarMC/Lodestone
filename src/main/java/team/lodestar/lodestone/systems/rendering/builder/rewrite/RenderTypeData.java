package team.lodestar.lodestone.systems.rendering.builder.rewrite;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import team.lodestar.lodestone.modules.rendering.LodestoneRenderingSystem;
import team.lodestar.lodestone.systems.rendering.LodestoneRenderLayer;
import team.lodestar.lodestone.systems.rendering.rendeertype.LodestoneRenderTypeBuilder;

import javax.annotation.Nonnull;

public class RenderTypeData {

    protected LodestoneRenderLayer renderLayer = LodestoneRenderingSystem.DEFERRED_RENDER;
    protected MultiBufferSource bufferSource;

    protected RenderType renderType;

    public static RenderTypeData create(LodestoneRenderTypeBuilder builder) {
        return create(builder.getRenderType());
    }

    public static RenderTypeData create(RenderType renderType) {
        return new RenderTypeData(renderType);
    }

    protected RenderTypeData(RenderType renderType) {
        set(renderType);
    }

    public RenderTypeData setRenderLayer(LodestoneRenderLayer renderLayer) {
        this.renderLayer = renderLayer;
        return this;
    }

    public RenderTypeData setBufferSource(MultiBufferSource bufferSource) {
        this.bufferSource = bufferSource;
        return this;
    }

    public RenderTypeData set(LodestoneRenderTypeBuilder builder) {
        return set(builder.getRenderType());
    }

    public RenderTypeData set(RenderType renderType) {
        this.renderType = renderType;
        return this;
    }

    protected MultiBufferSource getBufferSource() {
        if (bufferSource == null) {
            bufferSource = renderLayer.getTarget();
        }
        return bufferSource;
    }

    public VertexConsumer getVertexConsumer() {
        return getBufferSource().getBuffer(renderType);
    }
}
