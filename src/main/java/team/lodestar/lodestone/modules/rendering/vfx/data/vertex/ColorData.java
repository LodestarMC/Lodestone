package team.lodestar.lodestone.modules.rendering.vfx.data.vertex;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormatElement;

import java.awt.*;

public class ColorData implements VertexData {

    float r = 1, g = 1, b = 1, a = 1;

    @Override
    public void write(VertexConsumer vertexConsumer) {
        vertexConsumer.setColor(r, g, b, a);
    }

    @Override
    public VertexFormatElement getElement() {
        return VertexFormatElement.COLOR;
    }

    public ColorData setRGBA(int rgba) {
        return setRGBA((rgba >> 16) & 0xFF, (rgba >> 8) & 0xFF, rgba & 0xFF, (rgba >> 24) & 0xFF);
    }

    public ColorData setRGBA(int rgb, int a) {
        return setRGBA((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF, a);
    }

    public ColorData setRGBA(int rgb, float a) {
        return setRGBA((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF).setAlpha(a);
    }

    public ColorData setRGBA(Color color) {
        return setRGBA(color.getRed(), color.getGreen(), color.getBlue());
    }

    public ColorData setRGBA(Color color, int a) {
        return setRGBA(color).setAlpha(a);
    }

    public ColorData setRGBA(Color color, float a) {
        return setRGBA(color).setAlpha(a);
    }

    public ColorData setRGBA(int r, int g, int b, int a) {
        return setRGBA(r, g, b).setAlpha(a);
    }

    public ColorData setRGBA(int r, int g, int b) {
        return setRGBA(r / 255f, g / 255f, b / 255f);
    }

    public ColorData setRGBA(float r, float g, float b, float a) {
        return setRGBA(r, g, b).setAlpha(a);
    }

    public ColorData setRGBA(float r, float g, float b) {
        this.r = r;
        this.g = g;
        this.b = b;
        return this;
    }

    public ColorData multiply(float scalar) {
        return multiply(scalar, scalar, scalar);
    }

    public ColorData multiply(float r, float g, float b) {
        return setRGBA(this.r * r, this.g * g, this.b * b);
    }

    public ColorData setAlpha(int a) {
        return setAlpha(a / 255f);
    }

    public ColorData setAlpha(float a) {
        this.a = a;
        return this;
    }

    public float getR() {
        return r;
    }

    public float getG() {
        return g;
    }

    public float getB() {
        return b;
    }

    public float getA() {
        return a;
    }
}
