package team.lodestar.lodestone.systems.rendering.builder.rewrite.data;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import org.joml.Vector3f;

public class NormalData implements VertexData {

    protected Vector3f normal;
    protected PoseStack.Pose pose;

    public NormalData() {
        this(new Vector3f());
    }
    public NormalData(Vector3f normal) {
        this.normal = normal;
    }

    public NormalData setNormal(Vector3f normal) {
        this.normal = normal;
        return this;
    }

    public Vector3f getNormal() {
        return normal;
    }

    public NormalData setPose(PoseStack.Pose pose) {
        this.pose = pose;
        return this;
    }

    public NormalData clearPose() {
        return setPose(null);
    }

    @Override
    public void write(VertexConsumer consumer) {
        if (pose == null) {
            consumer.setNormal(normal.x, normal.y, normal.z);
            return;
        }
        consumer.setNormal(pose, normal.x, normal.y, normal.z);
    }

    @Override
    public VertexFormatElement getElement() {
        return VertexFormatElement.NORMAL;
    }
}
