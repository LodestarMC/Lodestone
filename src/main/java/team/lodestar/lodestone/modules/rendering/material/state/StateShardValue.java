package team.lodestar.lodestone.modules.rendering.material.state;

import net.minecraft.client.renderer.RenderStateShard;

import java.util.Objects;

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

    public void merge(StateShardValue<T> other) {
        if (other.isDefault()) {
            return;
        }
        set(other.modifiedValue);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StateShardValue<?> that = (StateShardValue<?>) o;
        return Objects.equals(getValue(), that.getValue());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getValue());
    }
}
