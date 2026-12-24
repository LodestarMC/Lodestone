package team.lodestar.lodestone.modules.rendering.material.state;

import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;

import java.util.Collection;

import static net.minecraft.client.renderer.RenderStateShard.*;
import static team.lodestar.lodestone.modules.rendering.material.state.StateShardValue.store;

@SuppressWarnings("UnusedReturnValue")
public class StateDataBuilder {

    private final StateShardValue<EmptyTextureStateShard> texture = store(NO_TEXTURE);
    private final StateShardValue<ShaderStateShard> shader = store(NO_SHADER);
    private final StateShardValue<TransparencyStateShard> transparency = store(NO_TRANSPARENCY);
    private final StateShardValue<DepthTestStateShard> depthTest = store(LEQUAL_DEPTH_TEST);
    private final StateShardValue<CullStateShard> cull = store(NO_CULL);
    private final StateShardValue<LightmapStateShard> lightmap = store(NO_LIGHTMAP);
    private final StateShardValue<OverlayStateShard> overlay = store(NO_OVERLAY);
    private final StateShardValue<LayeringStateShard> layering = store(NO_LAYERING);
    private final StateShardValue<OutputStateShard> output = store(MAIN_TARGET);
    private final StateShardValue<TexturingStateShard> texturing = store(DEFAULT_TEXTURING);
    private final StateShardValue<WriteMaskStateShard> writeMask = store(COLOR_DEPTH_WRITE);
    private final StateShardValue<LineStateShard> line = store(DEFAULT_LINE);
    private final StateShardValue<ColorLogicStateShard> colorLogic = store(NO_COLOR_LOGIC);

    public static StateDataBuilder create() {
        return new StateDataBuilder();
    }
    protected StateDataBuilder() {
    }

    public void setAll(Collection<RenderStateShard> data) {
        data.forEach(this::set);
    }

    public void set(RenderStateShard shard) {
        switch (shard) {
            case EmptyTextureStateShard s -> texture.set(s);
            case ShaderStateShard s -> shader.set(s);
            case TransparencyStateShard s -> transparency.set(s);
            case DepthTestStateShard s -> depthTest.set(s);
            case CullStateShard s -> cull.set(s);
            case LightmapStateShard s -> lightmap.set(s);
            case OverlayStateShard s -> overlay.set(s);
            case LayeringStateShard s -> layering.set(s);
            case OutputStateShard s -> output.set(s);
            case TexturingStateShard s -> texturing.set(s);
            case WriteMaskStateShard s -> writeMask.set(s);
            case LineStateShard s -> line.set(s);
            case ColorLogicStateShard s -> colorLogic.set(s);
            default -> throw new IllegalStateException("Unexpected value: " + shard);
        }
    }


    protected RenderType.CompositeState createCompositeState(boolean outline) {
        return createCompositeState(outline ? RenderType.OutlineProperty.AFFECTS_OUTLINE : RenderType.OutlineProperty.NONE);
    }

    public RenderType.CompositeState createCompositeState(RenderType.OutlineProperty outline) {
        return new RenderType.CompositeState(
                texture.getValue(),
                shader.getValue(),
                transparency.getValue(),
                depthTest.getValue(),
                cull.getValue(),
                lightmap.getValue(),
                overlay.getValue(),
                layering.getValue(),
                output.getValue(),
                texturing.getValue(),
                writeMask.getValue(),
                line.getValue(),
                colorLogic.getValue(),
                outline
        );
    }
}