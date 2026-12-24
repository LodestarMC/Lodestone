package team.lodestar.lodestone.systems.rendering.rendeertype;

import team.lodestar.lodestone.modules.rendering.material.LodestoneMaterialBuilder;
import team.lodestar.lodestone.modules.rendering.material.state.StateDataBuilder;
import team.lodestar.lodestone.modules.rendering.uniform.UniformDataBuilder;

import java.util.*;

public class ConfiguredTextureMaterialToken extends TextureMaterialToken {

    private StateDataBuilder stateData;
    private UniformDataBuilder uniformData;

    protected ConfiguredTextureMaterialToken(TextureMaterialToken token) {
        super(token.getTexture());
    }

    @Override
    protected void writeTokenData(LodestoneMaterialBuilder builder) {
        if (stateData != null) {
            builder.mergeChanges(stateData);
        }
        if (uniformData != null) {
            builder.mergeChanges(uniformData);
        }
        super.writeTokenData(builder);
    }

    @Override
    public ConfiguredTextureMaterialToken withStateData(StateDataBuilder data) {
        if (stateData != null) {
            stateData.mergeChanges(data);
        }
        else {
            stateData = data;
        }
        return this;
    }

    @Override
    public ConfiguredTextureMaterialToken withUniformData(UniformDataBuilder data) {
        if (uniformData != null) {
            uniformData.mergeChanges(data);
        }
        else {
            uniformData = data;
        }
        return this;
    }

    @Override
    public ConfiguredTextureMaterialToken configure() {
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ConfiguredTextureMaterialToken that = (ConfiguredTextureMaterialToken) o;
        boolean equalUniform = Objects.equals(uniformData, that.uniformData);
        boolean equalModifier = Objects.equals(stateData, that.stateData);
        return equalUniform && equalModifier;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), uniformData, stateData);
    }
}