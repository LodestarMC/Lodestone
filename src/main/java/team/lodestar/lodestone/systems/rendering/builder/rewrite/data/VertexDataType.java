package team.lodestar.lodestone.systems.rendering.builder.rewrite.data;

import com.mojang.blaze3d.vertex.VertexFormatElement;

import java.util.function.Supplier;

public class VertexDataType<T extends VertexData> {

    public static VertexDataType<PositionData> POSITION = create(VertexFormatElement.POSITION, PositionData.class, PositionData::new);
    public static VertexDataType<ColorData> COLOR = create(VertexFormatElement.COLOR, ColorData.class, ColorData::new);
    public static VertexDataType<UVData> UV = create(VertexFormatElement.UV0, UVData.class, UVData::new);
    public static VertexDataType<LightData> LIGHT = create(VertexFormatElement.UV2, LightData.class, LightData::new);
    public static VertexDataType<NormalData> NORMAL = create(VertexFormatElement.NORMAL, NormalData.class, NormalData::new);

    private final VertexFormatElement element;
    private final Class<T> type;
    private final Supplier<T> defaultValue;

    public VertexDataType(VertexFormatElement element, Class<T> type, Supplier<T> defaultValue) {
        this.element = element;
        this.type = type;
        this.defaultValue = defaultValue;
    }

    public VertexFormatElement getElement() {
        return element;
    }

    public Class<T> getType() {
        return type;
    }

    public T createDefault() {
        return defaultValue.get();
    }

    public static <K extends VertexData> VertexDataType<K> create(VertexFormatElement element, Class<K> type, Supplier<K> defaultValue) {
        return new VertexDataType<>(element, type, defaultValue);
    }
}
