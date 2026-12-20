package team.lodestar.lodestone.modules.core.easing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EasingSequence<T> {

    protected final EasingStep<T>[] steps;
    protected final double totalDuration;

    public EasingSequence(EasingStep<T>[] steps) {
        this.steps = steps;
        this.totalDuration = Arrays.stream(steps).mapToDouble(EasingStep::getDuration).sum();
    }

    public T computeValue(double delta) {
        return null;
    }

    //TODO: Builder
}
