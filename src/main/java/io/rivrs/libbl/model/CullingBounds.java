package io.rivrs.libbl.model;

/**
 * Volume an entity is drawn in, as seen by the visibility task: an axis aligned box given by its center,
 * relative to the entity location, and its half extents. Rotations are ignored, the box has to be large
 * enough to hold the entity whichever way it faces.
 * <p>
 * The field of view test uses the sphere around the box ({@link #radius()}), the line of sight test
 * the box itself.
 */
public record CullingBounds(double centerX, double centerY, double centerZ,
                            double halfX, double halfY, double halfZ) {

    private static final double INV_SQRT_3 = 1.0D / Math.sqrt(3.0D);

    public CullingBounds {
        halfX = Math.abs(halfX);
        halfY = Math.abs(halfY);
        halfZ = Math.abs(halfZ);
    }

    /**
     * Box standing on the entity location, as vanilla hitboxes do.
     */
    public static CullingBounds standing(double width, double height) {
        return new CullingBounds(0.0D, height * 0.5D, 0.0D, width * 0.5D, height * 0.5D, width * 0.5D);
    }

    /**
     * Cube whose bounding sphere has the given radius, for an entity only known by its center and radius.
     */
    public static CullingBounds sphere(double centerX, double centerY, double centerZ, double radius) {
        double half = radius * INV_SQRT_3;
        return new CullingBounds(centerX, centerY, centerZ, half, half, half);
    }

    /**
     * Scaled around the entity location, as the {@code scale} attribute does.
     */
    public CullingBounds scale(double factor) {
        if (factor == 1.0D)
            return this;
        return new CullingBounds(this.centerX * factor, this.centerY * factor, this.centerZ * factor,
                this.halfX * factor, this.halfY * factor, this.halfZ * factor);
    }

    public CullingBounds offset(double x, double y, double z) {
        if (x == 0.0D && y == 0.0D && z == 0.0D)
            return this;
        return new CullingBounds(this.centerX + x, this.centerY + y, this.centerZ + z, this.halfX, this.halfY, this.halfZ);
    }

    /**
     * Radius of the sphere around the box, centered on the box center.
     */
    public double radius() {
        return Math.sqrt(this.halfX * this.halfX + this.halfY * this.halfY + this.halfZ * this.halfZ);
    }
}
