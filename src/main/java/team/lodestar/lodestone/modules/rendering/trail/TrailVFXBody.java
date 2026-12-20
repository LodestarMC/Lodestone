package team.lodestar.lodestone.modules.rendering.trail;

import com.mojang.blaze3d.vertex.*;
import team.lodestar.lodestone.modules.core.easing.EasingSequence;
import team.lodestar.lodestone.systems.rendering.builder.rewrite.VFXBody;
import team.lodestar.lodestone.systems.rendering.builder.rewrite.data.VertexDataType;

import static net.minecraft.util.Mth.lerp;

public class TrailVFXBody extends VFXBody {

    private float[] spineX = new float[256];
    private float[] spineY = new float[256];
    private float[] spineZ = new float[256];
    private float[] perpX = new float[256];
    private float[] perpY = new float[256];
    private float[] perpZ = new float[256];

    private TrailDefinition definition;

    private EasingSequence<Float> width;

    protected TrailVFXBody(VertexFormat format) {
        super(format);
    }

    public TrailVFXBody setDefinition(TrailDefinition definition) {
        this.definition = definition;
        return this;
    }

    public TrailVFXBody setWidth(EasingSequence<Float> width) {
        this.width = width;
        return this;
    }

    public void prepareMesh() {
        var camera = minecraft.gameRenderer.getMainCamera();
        var cameraPosition = camera.getPosition();
        double camX = cameraPosition.x;
        double camY = cameraPosition.y;
        double camZ = cameraPosition.z;
        var look = camera.getLookVector();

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
                spineX[i] = (float) (lerp(x[i], x[next], partialTicks) - camX);
                spineY[i] = (float) (lerp(y[i], y[next], partialTicks) - camY);
                spineZ[i] = (float) (lerp(z[i], z[next], partialTicks) - camZ);
                continue;
            }
            double lastHx = x[last];
            double lastHy = y[last];
            double lastHz = z[last];
            double curX = lastHx + xv;
            double curY = lastHy + yv;
            double curZ = lastHz + zv;

            spineX[i] = (float) (lerp(lastHx, curX, partialTicks) - camX);
            spineY[i] = (float) (lerp(lastHy, curY, partialTicks) - camY);
            spineZ[i] = (float) (lerp(lastHz, curZ, partialTicks) - camZ);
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

            float px = look.y() * dz - look.z() * dy;
            float py = look.z() * dx - look.x() * dz;
            float pz = look.x() * dy - look.y() * dx;

            float len = (float) Math.sqrt(px * px + py * py + pz * pz);
            if (len > 0) {
                float delta = (float) i / lastSpine;
                float halfWidth = width.computeValue(delta);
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
        for (int i = 0; i < spineCount; i++) {
            float delta = (float) i / lastSpine;
            float negativeX = spineX[i] - perpX[i];
            float negativeY = spineY[i] - perpY[i];
            float negativeZ = spineZ[i] - perpZ[i];
            float positiveX = spineX[i] + perpX[i];
            float positiveY = spineY[i] + perpY[i];
            float positiveZ = spineZ[i] + perpZ[i];

            position.set(negativeX, negativeY, negativeZ);
            uv.setUV(0, delta);
            placeVertex();

            position.set(positiveX, positiveY, positiveZ);
            uv.setU(1);
            placeVertex();

            if (i == lastSpine) {
                color.setAlpha(0);
                //Invisible Padding Data
                placeVertex();
                placeVertex();
            }
        }
    }
}