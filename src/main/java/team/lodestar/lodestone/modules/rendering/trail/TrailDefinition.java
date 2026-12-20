package team.lodestar.lodestone.modules.rendering.trail;

public class TrailDefinition {
    private final int maxSegments;

    private final double[] xPositions;
    private final double[] yPositions;
    private final double[] zPositions;
    private double xVelocity, yVelocity, zVelocity;
    private int count;

    public TrailDefinition(int maxSegments) {
        this.maxSegments = maxSegments;

        this.xPositions = new double[maxSegments];
        this.yPositions = new double[maxSegments];
        this.zPositions = new double[maxSegments];
    }

    public void capturePosition(int x, int y, int z) {
        if (count == 0) {
            for (int i = 0; i < 3; i++) {
                xPositions[i] = x;
                yPositions[i] = y;
                zPositions[i] = z;
            }
            count = 3;
        } else if (count < maxSegments) {
            xPositions[count] = x;
            yPositions[count] = y;
            zPositions[count] = z;
            count = count + 1;
        } else {
            int last = maxSegments - 1;
            System.arraycopy(xPositions, 1, xPositions, 0, last);
            System.arraycopy(yPositions, 1, yPositions, 0, last);
            System.arraycopy(zPositions, 1, zPositions, 0, last);
            xPositions[last] = x;
            yPositions[last] = y;
            zPositions[last] = z;
        }
    }
    public void captureVelocity(double x, double y, double z) {
        xVelocity = x;
        yVelocity = y;
        zVelocity = z;
    }

    public double[] getXPositions() {
        return xPositions;
    }

    public double[] getYPositions() {
        return yPositions;
    }

    public double[] getZPositions() {
        return zPositions;
    }

    public double getXVelocity() {
        return xVelocity;
    }

    public double getYVelocity() {
        return yVelocity;
    }

    public double getZVelocity() {
        return zVelocity;
    }

    public int getCount() {
        return count;
    }
}