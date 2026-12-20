package team.lodestar.lodestone.systems.rendering.builder.rewrite.data;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormatElement;

public interface VertexData {

    void write(VertexConsumer consumer);

    VertexFormatElement getElement();
}
