package team.lodestar.lodestone.systems.rendering.rendeertype;

import team.lodestar.lodestone.modules.rendering.material.LodestoneMaterial;
import team.lodestar.lodestone.modules.rendering.material.LodestoneMaterialBuilder;
import team.lodestar.lodestone.modules.rendering.material.MaterialPreset;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

/**
 * A provider for creating {@link LodestoneMaterial} instances.
 * The cache is based on a {@link TextureMaterialToken}, which consists of a texture, leading to a different render type.
 * Materials are cached to allow for non-static, dynamic render type instances to be created
 * Two static instances created with the exact same token
 * Designed for use with render types that utilize a texture.
 */
public class MaterialProvider {

    private final String id;
    private final List<MaterialPreset> presets;
    private final ConcurrentHashMap<TextureMaterialToken, LodestoneMaterial> cache;

    public MaterialProvider(String id, MaterialPreset... presets) {
        this(id, Arrays.asList(presets));
    }

    public MaterialProvider(String id, List<MaterialPreset> presets) {
        this.id = id;
        this.presets = presets;
        this.cache = new ConcurrentHashMap<>();
    }

    /**
     * Creates a new {@link LodestoneMaterial} using the provided token and builder.
     * @param token the token to create the render type with
     * @return the created {@link LodestoneMaterial}
     */
    public LodestoneMaterial apply(TextureMaterialToken token) {
        if (cache.containsKey(token)) {
            return cache.get(token);
        }
        var builder = LodestoneMaterial.create(id, presets);
        token.bakeData(builder);

        var material = builder.build();
        cache.put(token, material);
        return material;
    }
}