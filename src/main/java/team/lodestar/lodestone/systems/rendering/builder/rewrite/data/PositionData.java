package team.lodestar.lodestone.systems.rendering.builder.rewrite.data;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class PositionData implements VertexData {

    protected Vector3f position;
    protected Matrix4f pose;

    public PositionData() {
        this(new Vector3f());
    }

    public PositionData(Vector3f position) {
        this.position = position;
    }

    @Override
    public void write(VertexConsumer consumer) {
        if (pose == null) {
            consumer.addVertex(position);
            return;
        }
        consumer.addVertex(pose, position.x, position.y, position.z);
    }

    @Override
    public VertexFormatElement getElement() {
        return VertexFormatElement.POSITION;
    }

    public PositionData set(Vector3f position) {
        this.position = position;
        return this;
    }

    public PositionData set(float x, float y, float z) {
        position.set(x, y, z);
        return this;
    }

    public Vector3f getPosition() {
        return position;
    }

    public PositionData setPose(PoseStack pose) {
        return setPose(pose.last());
    }

    public PositionData setPose(PoseStack.Pose pose) {
        return setPose(pose.pose());
    }

    public PositionData setPose(Matrix4f pose) {
        this.pose = pose;
        return this;
    }

    public Matrix4f getPose() {
        return pose;
    }
}
