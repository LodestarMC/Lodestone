package team.lodestar.lodestone.systems.rendering.builder.rewrite.data;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import team.lodestar.lodestone.helpers.RenderHelper;

public class LightData implements VertexData {

    private int packedLight = RenderHelper.FULL_BRIGHT;

    @Override
    public void write(VertexConsumer consumer) {
        consumer.setLight(packedLight);
    }

    @Override
    public VertexFormatElement getElement() {
        return VertexFormatElement.UV2;
    }

    public LightData setLight(int packedLight) {
        this.packedLight = packedLight;
        return this;
    }

    public int getPackedLight() {
        return packedLight;
    }

    public LightData setLight(ClientLevel level, BlockPos pos) {
        @SuppressWarnings("deprecation") boolean hasChunk = level.hasChunkAt(pos);
        int light = hasChunk ? LevelRenderer.getLightColor(level, pos) : 0;
        return setLight(light);
    }
}
