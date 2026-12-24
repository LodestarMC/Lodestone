package team.lodestar.lodestone.modules.rendering.material.state;

import net.minecraft.client.renderer.RenderStateShard;

public class StateShardValue<T extends RenderStateShard> {

    private final T defaultValue;
    private T modifiedValue;

    public static <T extends RenderStateShard> StateShardValue<T> store(T defaultValue) {
        return new StateShardValue<>(defaultValue);
    }

    public StateShardValue(T defaultValue) {
        this.defaultValue = defaultValue;
    }

    public void set(T modifiedValue) {
        this.modifiedValue = modifiedValue;
    }

    public T getValue() {
        if (modifiedValue != null) {
            return modifiedValue;
        }
        return defaultValue;
    }

    public boolean isDefault() {
        return modifiedValue == null;
    }
}
