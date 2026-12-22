package team.lodestar.lodestone.modules.core.easing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EasingSequence {

    protected final EasingStep[] steps;
    protected final double totalDuration;
    protected final double firstValue;
    protected final double lastValue;

    public EasingSequence(EasingStep[] steps) {
        this.steps = steps;
        this.totalDuration = Arrays.stream(steps).mapToDouble(EasingStep::getDuration).sum();
        this.firstValue = steps[0].getStart();
        this.lastValue = steps[steps.length-1].getGoal();
    }

    public double easeValue(double delta) {
        if (delta <= 0) {
            return firstValue;
        }
        if (delta >= 1) {
            return lastValue;
        }

        double duration = delta * totalDuration;


        for (EasingStep step : steps) {
            double weight = step.getDuration();
            if (duration <= weight) {
                double stepDelta = duration / weight;
                return step.lerp(stepDelta);
            }
            duration -= weight;
        }
        return lastValue;
    }

    public static EasingSequenceBuilder create() {
        return create(0);
    }

    public static EasingSequenceBuilder create(double firstValue) {
        return new EasingSequenceBuilder(firstValue);
    }

    public static class EasingSequenceBuilder {

        protected final List<EasingStep.EasingStepBuilder> unbaked = new ArrayList<>();
        protected double currentValue;

        protected EasingSequenceBuilder(double firstValue) {
            currentValue = firstValue;
        }

        public EasingStep.EasingStepBuilder then(double nextValue) {
            var builder = EasingStep.create(this).setStart(currentValue).setGoal(nextValue);
            unbaked.add(builder);
            currentValue = nextValue;
            return builder;
        }

        public EasingSequence build() {
            EasingStep[] array = unbaked.stream().map(EasingStep.EasingStepBuilder::build).toArray(EasingStep[]::new);
            return new EasingSequence(array);
        }
    }
}
