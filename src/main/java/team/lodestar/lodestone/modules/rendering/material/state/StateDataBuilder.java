package team.lodestar.lodestone.modules.rendering.material.state;

import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;

import java.util.*;

import static net.minecraft.client.renderer.RenderStateShard.*;

@SuppressWarnings("UnusedReturnValue")
public class StateDataBuilder {

    private final Set<RenderStateShard> stateChanges = new HashSet<>();

    public static StateDataBuilder create() {
        return new StateDataBuilder();
    }

    protected StateDataBuilder() {
    }

    public StateDataBuilder mergeChanges(StateDataBuilder otherBuilder) {
        this.stateChanges.addAll(otherBuilder.stateChanges);
        return this;
    }

    public StateDataBuilder shards(Collection<RenderStateShard> data) {
        data.forEach(this::shard);
        return this;
    }

    public StateDataBuilder shard(RenderStateShard shard) {
        stateChanges.add(shard);
        return this;
    }

    public RenderType.CompositeState createCompositeState(RenderType.OutlineProperty outline) {
        return new RenderType.CompositeState(
                getOrDefault(EmptyTextureStateShard.class, NO_TEXTURE),
                getOrDefault(ShaderStateShard.class, NO_SHADER),
                getOrDefault(TransparencyStateShard.class, NO_TRANSPARENCY),
                getOrDefault(DepthTestStateShard.class, LEQUAL_DEPTH_TEST),
                getOrDefault(CullStateShard.class, CULL),
                getOrDefault(LightmapStateShard.class, NO_LIGHTMAP),
                getOrDefault(OverlayStateShard.class, NO_OVERLAY),
                getOrDefault(LayeringStateShard.class, NO_LAYERING),
                getOrDefault(OutputStateShard.class, MAIN_TARGET),
                getOrDefault(TexturingStateShard.class, DEFAULT_TEXTURING),
                getOrDefault(WriteMaskStateShard.class, COLOR_DEPTH_WRITE),
                getOrDefault(LineStateShard.class, DEFAULT_LINE),
                getOrDefault(ColorLogicStateShard.class, NO_COLOR_LOGIC),
                outline
        );
    }

    private <T extends RenderStateShard> T getOrDefault(Class<T> type, T defaultValue) {
        for (RenderStateShard value : stateChanges) {
            if (!type.isInstance(value)) {
                continue;
            }
            return type.cast(value);
        }
        return defaultValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StateDataBuilder that = (StateDataBuilder) o;
        return Objects.equals(stateChanges, that.stateChanges);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(stateChanges);
    }
}