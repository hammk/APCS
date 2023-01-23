package geocalc;

/**
 * A wrapper of sorts for the Cylinder, Cone, and Sphere classes.
 * Static versions of each shape class's methods provided (returning volume/surface area)
 * @author humzahkha0143
 */
public class Geometry {
    
    /**
     * Returns volume of a sphere with a given radius.
     * @param r - Sphere radius.
     * @return Sphere volume.
     * (Precondition: r > 0)
     * (Postcondition: return > 0)
     */
    public static double getSphereVolume(int r) {
        Sphere s1 = new Sphere (r);
        return s1.getVolume();
    }
    
    /**
     * Returns surface area of a sphere with a given radius.
     * @param r - Sphere radius.
     * @return Sphere surface area.
     * (Precondition: r > 0)
     * (Postcondition: return > 0)
     */
    public static double getSphereArea(int r) {
        Sphere s1 = new Sphere (r);
        return s1.getSurfaceArea();
    }
    
    /**
     * Returns volume of a cylinder with a given radius and height.
     * @param r - Cylinder radius.
     * @param h - Cylinder height.
     * @return Cylinder volume.
     * (Precondition: r > 0, h > 0)
     * (Postcondition: return > 0)
     */
    public static double getCylinderVolume(int r, int h) {
        Cylinder s2 = new Cylinder (r, h);
        return s2.getVolume();
    }
    
    /**
     * Returns surface area of a cylinder with a given radius and height.
     * @param r - Cylinder radius.
     * @param h - Cylinder height.
     * @return Cylinder surface area.
     * (Precondition: r > 0, h > 0)
     * (Postcondition: return > 0)
     */
    public static double getCylinderArea(int r, int h) {
        Cylinder s2 = new Cylinder (r, h);
        return s2.getSurfaceArea();
    }
    
    /**
     * Returns volume of a cone with a given radius and height.
     * @param r - Cone radius.
     * @param h - Cone height.
     * @return Cone volume.
     * (Precondition: r > 0, h > 0)
     * (Postcondition: return > 0)
     */
    public static double getConeVolume(int r, int h) {
        Cone s3 = new Cone (r, h);
        return s3.getVolume();
    }
    
    /**
     * Returns surface area of a cone with a given radius and height.
     * @param r - Cone radius.
     * @param h - Cone height.
     * @return Cone surface area.
     * (Precondition: r > 0, h > 0)
     * (Postcondition: return > 0)
     */
    public static double getConeArea(int r, int h) {
        Cone s3 = new Cone (r, h);
        return s3.getSurfaceArea();
    }
}
