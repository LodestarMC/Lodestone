package team.lodestar.lodestone.modules.rendering.vfx.body;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import team.lodestar.lodestone.modules.rendering.LodestoneRenderingSystem;
import team.lodestar.lodestone.modules.rendering.material.LodestoneMaterial;
import team.lodestar.lodestone.modules.rendering.vfx.data.vertex.VertexDataType;
import team.lodestar.lodestone.modules.rendering.vfx.modifier.VertexModifier;
import team.lodestar.lodestone.modules.rendering.vfx.MaterialData;
import team.lodestar.lodestone.modules.rendering.vfx.data.VFXData;
import team.lodestar.lodestone.modules.rendering.vfx.data.VFXDataType;
import team.lodestar.lodestone.modules.rendering.vfx.data.vertex.VertexData;
import team.lodestar.lodestone.systems.rendering.LodestoneRenderLayer;

import java.util.ArrayList;
import java.util.List;

public abstract class VFXBody {

    protected final Minecraft minecraft = Minecraft.getInstance();

    private final VertexFormat format;
    private final VertexData[] dataArray;
    private final List<VFXData> dataBuffer;

    private final List<VertexModifier> modifiers = new ArrayList<>();
    private LodestoneMaterial material;
    private MultiBufferSource buffer;

    protected float partialTicks;

    protected VFXBody(VertexFormat format) {
        this.format = format;
        this.dataArray = new VertexData[format.getElements().size()];
        this.dataBuffer = new ArrayList<>();
        setBuffer(LodestoneRenderingSystem.DEFERRED_RENDER);
    }

    public abstract void render();

    public void getData(VertexData data) {
        int index = getElementIndex(data);
        dataArray[index] = data;
    }

    public VFXBody setMaterial(LodestoneMaterial material) {
        this.material = material;
        return this;
    }

    public VFXBody addModifier(VertexModifier modifier) {
        modifiers.add(modifier);
        return this;
    }

    public void setBuffer(LodestoneRenderLayer layer) {
        this.buffer = layer.getTarget();
    }

    public void setBuffer(MultiBufferSource buffer) {
        this.buffer = buffer;
    }

    @SuppressWarnings("unchecked")
    public <T extends VertexData> T access(VertexDataType<T> dataType) {
        int index = getElementIndex(dataType);
        if (dataArray[index] == null) {
            dataArray[index] = dataType.createDefault();
        }
        return (T) dataArray[index];
    }

    @SuppressWarnings("unchecked")
    public <T extends VFXData> T access(VFXDataType<T> dataType) {
        for (VFXData vfxData : dataBuffer) {
            if (dataType.getType().isInstance(vfxData)) {
                return (T) vfxData;
            }
        }
        T data = dataType.createDefault();
        dataBuffer.add(data);
        return data;
    }

    public VFXBody set(VertexData data) {
        int index = getElementIndex(data);
        dataArray[index] = data;
        return this;
    }

    public void placeVertex() {
        assert material != null;
        for (VertexModifier modifier : modifiers) {
            modifier.modifyVFXBody(this);
        }
        var vertexConsumer = buffer.getBuffer(material);
        for (VertexData vertexData : dataArray) {
            vertexData.write(vertexConsumer);
        }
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
