package team.lodestar.lodestone.modules.rendering.vfx.body.trail;

import com.mojang.blaze3d.vertex.*;
import team.lodestar.lodestone.modules.core.easing.EasingSequence;
import team.lodestar.lodestone.modules.rendering.material.LodestoneMaterial;
import team.lodestar.lodestone.modules.rendering.vfx.data.vertex.VertexDataType;
import team.lodestar.lodestone.modules.rendering.vfx.MaterialData;
import team.lodestar.lodestone.modules.rendering.vfx.body.VFXBody;
import team.lodestar.lodestone.modules.rendering.vfx.modifier.VertexModifier;

import static net.minecraft.util.Mth.lerp;
import static com.mojang.blaze3d.vertex.VertexFormat.Mode.*;
import static team.lodestar.lodestone.modules.rendering.vfx.data.VFXDataType.*;

public class TrailVFXBody extends VFXBody {

    private float[] spineX = new float[64];
    private float[] spineY = new float[64];
    private float[] spineZ = new float[64];
    private float[] perpX = new float[64];
    private float[] perpY = new float[64];
    private float[] perpZ = new float[64];

    private TrailDefinition definition;

    private EasingSequence width;

    private VertexFormat.Mode mode = QUADS;

    public static TrailVFXBody create(VertexFormat format) {
        return new TrailVFXBody(format);
    }

    protected TrailVFXBody(VertexFormat format) {
        super(format);
    }

    public TrailVFXBody setDefinition(TrailDefinition definition) {
        this.definition = definition;
        return this;
    }

    public TrailVFXBody setWidth(EasingSequence width) {
        this.width = width;
        return this;
    }

    @Override
    public TrailVFXBody setMaterial(LodestoneMaterial material) {
        return (TrailVFXBody) super.setMaterial(material);
    }

    @Override
    public TrailVFXBody addModifier(VertexModifier modifier) {
        return (TrailVFXBody) super.addModifier(modifier);
    }

    public TrailVFXBody setVertexFormatMode(VertexFormat.Mode mode) {
        if (mode != TRIANGLE_STRIP && mode != QUADS) {
            throw new IllegalArgumentException("TrailVFXBody only supports TRIANGLE_STRIP and QUADS vertex format modes.");
        }
        this.mode = mode;
        return this;
    }

    @Override
    public void render() {
        var camera = minecraft.gameRenderer.getMainCamera();
        var cameraPosition = camera.getPosition();
        double camX = cameraPosition.x;
        double camY = cameraPosition.y;
        double camZ = cameraPosition.z;

        int count = definition.getCount();
        if (count < 2) return;

        int spineCount = count + 1;

        if (spineCount > spineX.length) {
            int newSize = spineCount * 2;
            spineX = new float[newSize];
            spineY = new float[newSize];
            spineZ = new float[newSize];
            perpX = new float[newSize];
            perpY = new float[newSize];
            perpZ = new float[newSize];
        }

        double[] x = definition.getXPositions();
        double[] y = definition.getYPositions();
        double[] z = definition.getZPositions();
        double xv = definition.getXVelocity();
        double yv = definition.getYVelocity();
        double zv = definition.getZVelocity();

        for (int i = 0; i < spineCount; i++) {
            int last = count - 1;
            if (i < last) {
                int next = i + 1;
                spineX[i] = (float) (lerp(partialTicks, x[i], x[next]) - camX);
                spineY[i] = (float) (lerp(partialTicks, y[i], y[next]) - camY);
                spineZ[i] = (float) (lerp(partialTicks, z[i], z[next]) - camZ);
                continue;
            }
            double lastHx = x[last];
            double lastHy = y[last];
            double lastHz = z[last];
            double curX = lastHx + xv;
            double curY = lastHy + yv;
            double curZ = lastHz + zv;

            spineX[i] = (float) (lerp(partialTicks, lastHx, curX) - camX);
            spineY[i] = (float) (lerp(partialTicks, lastHy, curY) - camY);
            spineZ[i] = (float) (lerp(partialTicks, lastHz, curZ) - camZ);
        }

        int lastSpine = spineCount - 1;
        for (int i = 0; i < spineCount; i++) {
            float dx, dy, dz;

            if (i == 0) {
                dx = spineX[1] - spineX[0];
                dy = spineY[1] - spineY[0];
                dz = spineZ[1] - spineZ[0];
            } else {
                int prev = i - 1;
                if (i == lastSpine) {
                    dx = spineX[i] - spineX[prev];
                    dy = spineY[i] - spineY[prev];
                    dz = spineZ[i] - spineZ[prev];
                } else {
                    int next = i + 1;
                    dx = spineX[next] - spineX[prev];
                    dy = spineY[next] - spineY[prev];
                    dz = spineZ[next] - spineZ[prev];
                }
            }

            float px = spineY[i] * dz - spineZ[i] * dy;
            float py = spineZ[i] * dx - spineX[i] * dz;
            float pz = spineX[i] * dy - spineY[i] * dx;

            float len = (float) Math.sqrt(px * px + py * py + pz * pz);
            if (len > 0) {
                float delta = (float) i / lastSpine;
                float halfWidth = (float) width.easeValue(delta);
                perpX[i] = (px / len) * halfWidth;
                perpY[i] = (py / len) * halfWidth;
                perpZ[i] = (pz / len) * halfWidth;
            } else {
                perpX[i] = perpY[i] = perpZ[i] = 0;
            }
        }

        var position = access(VertexDataType.POSITION);
        var uv = access(VertexDataType.UV);
        var color = access(VertexDataType.COLOR);
        var light = access(VertexDataType.LIGHT);

        var buffer = access(TRAIL);
        for (int i = 0; i < spineCount; i++) {
            float delta = (float) i / lastSpine;
            float negativeX = spineX[i] - perpX[i];
            float negativeY = spineY[i] - perpY[i];
            float negativeZ = spineZ[i] - perpZ[i];
            float positiveX = spineX[i] + perpX[i];
            float positiveY = spineY[i] + perpY[i];
            float positiveZ = spineZ[i] + perpZ[i];

            buffer.setDelta(delta);
            if (this.mode == QUADS) {
                if (i > 0) {
                    position.set(positiveX, positiveY, positiveZ);
                    uv.setUV(1, delta);
                    placeVertex();

                    position.set(negativeX, negativeY, negativeZ);
                    uv.setUV(0, delta);
                    placeVertex();
                }

                if (i < lastSpine) {
                    position.set(negativeX, negativeY, negativeZ);
                    uv.setUV(0, delta);
                    placeVertex();

                    position.set(positiveX, positiveY, positiveZ);
                    uv.setUV(1, delta);
                    placeVertex();
                }
            } else if (mode == TRIANGLE_STRIP) {
                position.set(negativeX, negativeY, negativeZ);
                uv.setUV(0, delta);
                placeVertex();
                if (i == 0) placeVertex();

                position.set(positiveX, positiveY, positiveZ);
                uv.setUV(1, delta);
                placeVertex();
                if (i == lastSpine) placeVertex();
            }
        }
    }
}