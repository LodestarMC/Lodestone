package team.lodestar.lodestone.modules.core.easing;

import static team.lodestar.lodestone.modules.core.easing.EasingSequence.*;

public class EasingStep {
    protected final double start, goal;
    protected final Easing easing;
    protected final double duration;

    public EasingStep(double start, double goal, Easing easing, double duration) {
        this.start = start;
        this.goal = goal;
        this.easing = easing;
        this.duration = duration;
    }

    public double lerp(double delta) {
        return easing.lerp(delta, start, goal);
    }

    public double getStart() {
        return start;
    }

    public double getGoal() {
        return goal;
    }

    public Easing getEasing() {
        return easing;
    }

    public double getDuration() {
        return duration;
    }

    public static EasingStepBuilder create() {
        return create(null);
    }

    public static EasingStepBuilder create(EasingSequenceBuilder parent) {
        return new EasingStepBuilder(parent);
    }


    public static class EasingStepBuilder {

        protected final EasingSequenceBuilder parent;

        protected double start, goal = 1;
        protected Easing easing = Easing.LINEAR;
        protected double duration = 1;

        public EasingStepBuilder(EasingSequenceBuilder parent) {
            this.parent = parent;
        }

        public EasingStepBuilder setStart(double start) {
            this.start = start;
            return this;
        }

        public EasingStepBuilder setGoal(double goal) {
            this.goal = goal;
            return this;
        }

        public EasingStepBuilder setEasing(Easing easing) {
            this.easing = easing;
            return this;
        }

        public EasingStepBuilder setDuration(double duration) {
            this.duration = duration;
            return this;
        }

        public EasingStep build() {
            return new EasingStep(start, goal, easing, duration);
        }

        public EasingStepBuilder then(double nextValue) {
            assert parent != null;
            return parent.then(nextValue);
        }

        public EasingSequence buildSequence() {
            assert parent != null;
            return parent.build();
        }
    }
}
