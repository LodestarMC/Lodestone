package team.lodestar.lodestone.modules.core.easing;

public class EasingStep<T> {
    protected final T from, to;
    protected final Easing easing;
    protected final double duration;

    public EasingStep(T from, T to, Easing easing, double duration) {
        this.from = from;
        this.to = to;
        this.easing = easing;
        this.duration = duration;
    }

    public T getFrom() {
        return from;
    }

    public T getTo() {
        return to;
    }

    public Easing getEasing() {
        return easing;
    }

    public double getDuration() {
        return duration;
    }

    public static <T> EasingStepBuilder<T> create(T from, T to) {
        return new EasingStepBuilder<>(from, to);
    }

    public static class EasingStepBuilder<T> {

        protected final T from, to;
        protected Easing easing = Easing.LINEAR;
        protected double duration = 1;

        public EasingStepBuilder(T from, T to) {
            this.from = from;
            this.to = to;
        }

        public void setEasing(Easing easing) {
            this.easing = easing;
        }

        public void setDuration(double duration) {
            this.duration = duration;
        }

        public EasingStep<T> build() {
            return new EasingStep<>(from, to, easing, duration);
        }
    }
}
