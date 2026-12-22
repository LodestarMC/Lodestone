package team.lodestar.lodestone.systems.rendering.builder.rewrite;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.phys.Vec3;
import team.lodestar.lodestone.systems.rendering.builder.rewrite.data.*;

public abstract class VFXBody {

    protected final Minecraft minecraft = Minecraft.getInstance();

    private final VertexFormat format;
    private final VertexData[] dataArray;
    private RenderTypeData renderData;

    protected float partialTicks;

    protected VFXBody(VertexFormat format) {
        this.format = format;
        this.dataArray = new VertexData[format.getElements().size()];
    }

    public abstract void render();

    public void getData(VertexData data) {
        int index = getElementIndex(data);
        dataArray[index] = data;
    }

    public VFXBody setRenderData(RenderTypeData renderData) {
        this.renderData = renderData;
        return this;
    }

    @SuppressWarnings("unchecked")
    public <T extends VertexData> T access(VertexDataType<T> dataType) {
        int index = getElementIndex(dataType);
        if (dataArray[index] == null) {
            dataArray[index] = dataType.createDefault();
        }
        return (T) dataArray[index];
    }

    public VFXBody set(VertexData data) {
        int index = getElementIndex(data);
        dataArray[index] = data;
        return this;
    }

    public void placeVertex() {
        assert renderData != null;
        var vertexConsumer = renderData.getVertexConsumer();
        for (VertexData vertexData : dataArray) {
            vertexData.write(vertexConsumer);
        }
    }

    protected Vec3 getCameraPosition() {
        return minecraft.gameRenderer.getMainCamera().getPosition();
    }

    private int getElementIndex(VertexData data) {
        return getElementIndex(data.getElement());
    }

    private int getElementIndex(VertexDataType<?> dataType) {
        return getElementIndex(dataType.getElement());
    }

    private int getElementIndex(VertexFormatElement element) {
        int index = format.getElements().indexOf(element);
        assert index != -1;
        return index;
    }
}
