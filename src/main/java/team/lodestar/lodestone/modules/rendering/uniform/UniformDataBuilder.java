package team.lodestar.lodestone.modules.rendering.uniform;

import org.apache.commons.lang3.ArrayUtils;

import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class UniformDataBuilder {
    protected final ConcurrentHashMap<String, Float[]> uniformValues = new ConcurrentHashMap<>();

    protected final ConcurrentHashMap<String, Integer> samplerValues = new ConcurrentHashMap<>();

    public UniformDataBuilder mergeChanges(UniformData data) {
        return mergeChanges(data.uniformValues, data.samplerValues);
    }

    public UniformDataBuilder mergeChanges(UniformDataBuilder data) {
        return mergeChanges(data.uniformValues, data.samplerValues);
    }

    public UniformDataBuilder mergeChanges(ConcurrentHashMap<String, Float[]> uniformValues, ConcurrentHashMap<String, Integer> samplerValues) {
        var builder = UniformData.create();
        for (String key : uniformValues.keySet()) {
            float[] primitive = ArrayUtils.toPrimitive(uniformValues.get(key));
            builder.setUniform(key, primitive);
        }
        for (String key : samplerValues.keySet()) {
            builder.setSampler(key, samplerValues.get(key));
        }
        return builder;
    }

    public UniformDataBuilder useLuminescenceAsAlpha() {
        return setUniform("LumiTransparency", 1f);
    }

    public UniformDataBuilder applyDepthFade() {
        return applyDepthFade(1.5f);
    }

    public UniformDataBuilder applyDepthFade(float value) {
        return setUniform("DepthFade", value);
    }

    public UniformDataBuilder setUniform(String uniformName, float... values) {
        uniformValues.put(uniformName, ArrayUtils.toObject(values));
        return this;
    }

    public UniformDataBuilder setUniform(String uniformName, Collection<Float> values) {
        uniformValues.put(uniformName, values.toArray(Float[]::new));
        return this;
    }

    public UniformDataBuilder setSampler(String samplerName, int textureId) {
        samplerValues.put(samplerName, textureId);
        return this;
    }

    public UniformData build() {
        return new UniformData(uniformValues, samplerValues);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UniformDataBuilder that)) {
            return false;
        }
        return UniformData.equals(uniformValues, samplerValues, that.uniformValues, that.samplerValues);
    }

    @Override
    public int hashCode() {
        return UniformData.hashCode(uniformValues, samplerValues);
    }
}
