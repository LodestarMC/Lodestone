package team.lodestar.lodestone.systems.rendering.wrapper;

import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.renderer.*;
import team.lodestar.lodestone.systems.rendering.rendeertype.*;

public class LodestoneBufferWrapper implements MultiBufferSource {

    public final MaterialProvider provider;
    public final MultiBufferSource buffer;

    public LodestoneBufferWrapper(MaterialProvider provider, MultiBufferSource buffer) {
        this.provider = provider;
        this.buffer = buffer;
    }

    @Override
    public VertexConsumer getBuffer(RenderType renderType) {
        if (renderType instanceof RenderType.CompositeRenderType composite && composite.state.textureState instanceof RenderStateShard.TextureStateShard textureState) {
            var material = provider.apply(TextureMaterialToken.createToken(textureState));
            return buffer.getBuffer(material);
        }
        return buffer.getBuffer(renderType);
    }
}