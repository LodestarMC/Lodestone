package team.lodestar.lodestone.systems.rendering.builder.rewrite.data;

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

    public ColorData setColor(int rgba) {
        return setColor((rgba >> 16) & 0xFF, (rgba >> 8) & 0xFF, rgba & 0xFF, (rgba >> 24) & 0xFF);
    }

    public ColorData setColor(int rgb, int a) {
        return setColor((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF, a);
    }

    public ColorData setColor(int rgb, float a) {
        return setColor((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF).setAlpha(a);
    }

    public ColorData setColor(Color color) {
        return setColor(color.getRed(), color.getGreen(), color.getBlue());
    }

    public ColorData setColor(Color color, int a) {
        return setColor(color).setAlpha(a);
    }

    public ColorData setColor(Color color, float a) {
        return setColor(color).setAlpha(a);
    }

    public ColorData setColor(int r, int g, int b, int a) {
        return setColor(r, g, b).setAlpha(a);
    }

    public ColorData setColor(int r, int g, int b) {
        return setColor(r / 255f, g / 255f, b / 255f);
    }

    public ColorData setColor(float r, float g, float b, float a) {
        return setColor(r, g, b).setAlpha(a);
    }

    public ColorData setColor(float r, float g, float b) {
        this.r = r;
        this.g = g;
        this.b = b;
        return this;
    }

    public ColorData multiplyColor(float scalar) {
        return multiplyColor(scalar, scalar, scalar);
    }

    public ColorData multiplyColor(float r, float g, float b) {
        return setColor(this.r * r, this.g * g, this.b * b);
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
