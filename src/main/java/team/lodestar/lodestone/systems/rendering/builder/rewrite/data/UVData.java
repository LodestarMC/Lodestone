package team.lodestar.lodestone.systems.rendering.builder.rewrite.data;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormatElement;

public class UVData implements VertexData {

    float u, v;

    @Override
    public void write(VertexConsumer consumer) {
        consumer.setUv(u, v);
    }

    @Override
    public VertexFormatElement getElement() {
        return VertexFormatElement.UV;
    }

    public UVData setU(float u) {
        this.u = u;
        return this;
    }

    public UVData setV(float v) {
        this.v = v;
        return this;
    }

    public UVData setUV(float u, float v) {
        this.u = u;
        this.v = v;
        return this;
    }

    public float getU() {
        return u;
    }

    public float getV() {
        return v;
    }
}
