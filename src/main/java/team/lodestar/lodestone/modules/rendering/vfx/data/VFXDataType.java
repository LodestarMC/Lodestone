package team.lodestar.lodestone.modules.rendering.vfx.data;

import java.util.function.Supplier;

public class VFXDataType<T extends VFXData> {

    public static VFXDataType<TrailData> TRAIL = create(TrailData.class, TrailData::new);

    private final Class<T> type;
    private final Supplier<T> defaultValue;

    public VFXDataType(Class<T> type, Supplier<T> defaultValue) {
        this.type = type;
        this.defaultValue = defaultValue;
    }

    public Class<T> getType() {
        return type;
    }

    public T createDefault() {
        return defaultValue.get();
    }

    public static <K extends VFXData> VFXDataType<K> create(Class<K> type, Supplier<K> defaultValue) {
        return new VFXDataType<>(type, defaultValue);
    }
}
