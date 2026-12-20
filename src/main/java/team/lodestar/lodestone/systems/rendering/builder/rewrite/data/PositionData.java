package team.lodestar.lodestone.systems.rendering.builder.rewrite.data;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import org.joml.Vector3f;

public class PositionData implements VertexData {

    protected Vector3f position;
    protected PoseStack.Pose pose;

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
        consumer.addVertex(pose, position);
    }

    @Override
    public VertexFormatElement getElement() {
        return VertexFormatElement.POSITION;
    }

    public PositionData set(Vector3f position) {
        this.position = position;
        return this;
    }

    public PositionData set(float negativeX, float negativeY, float negativeZ) {
        position.set(negativeX, negativeY, negativeZ);
        return this;
    }

    public Vector3f getPosition() {
        return position;
    }

    public PositionData setPose(PoseStack.Pose pose) {
        this.pose = pose;
        return this;
    }

    public PoseStack.Pose getPose() {
        return pose;
    }

    public PositionData clearPose() {
        return setPose(null);
    }
}
