package team.lodestar.lodestone.modules.rendering.vfx.data.vertex;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormatElement;

public interface VertexData {

    void write(VertexConsumer consumer);

    VertexFormatElement getElement();
}
