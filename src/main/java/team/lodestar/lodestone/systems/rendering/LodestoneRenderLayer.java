package team.lodestar.lodestone.systems.rendering;

import team.lodestar.lodestone.modules.rendering.LodestoneRenderingSystem;

public class LodestoneRenderLayer {

    protected final LodestoneBufferSource target;
    protected final LodestoneBufferSource particleTarget;
    protected final LodestoneBufferSource trailTarget;

    public LodestoneRenderLayer() {
        this.target = new LodestoneBufferSource();
        this.particleTarget = new LodestoneBufferSource();
        this.trailTarget = new LodestoneBufferSource();
    }

    public void endBatches() {
        particleTarget.endBatches(false);
        target.endBatches(false);

        LodestoneRenderingSystem.clearModelViewMatrix();

        trailTarget.endBatches(false);
        trailTarget.endBatches(true);

        LodestoneRenderingSystem.restoreModelViewMatrix();

        target.endBatches(true);
        particleTarget.endBatches(true);
   }

    public LodestoneBufferSource getTarget() {
        return target;
    }

    public LodestoneBufferSource getParticleTarget() {
        return particleTarget;
    }

    public LodestoneBufferSource getTrailTarget() {
        return trailTarget;
    }
}