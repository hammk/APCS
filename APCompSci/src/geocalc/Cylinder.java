package geocalc;

public class Cylinder {
    private static int radius, height;
    
    /**
     * Default constructor; sets instance vars radius and height.
     * @param nR - New Radius
     * @param nH - New Height
     */
    public Cylinder (int nR, int nH) {
        radius = nR;
        height = nH;
    }
    
    /**
     * Returns volume of cylinder.
     * @return pi * r^2 * h
     */
    public static double getVolume() {
        return (Math.PI * Math.pow(radius, 2) * height);
    }
    
    /**
     * Returns surface area of cylinder.
     * @return pi * 2 * radius * (radius + height)
     */
    public static double getSurfaceArea() {
        return (Math.PI * 2 * radius * (radius + height));
    }
    
    /*
     *        ---------       /--
     *       / "HAPPY  \     /-\
     *      /  BIRSDAY  \   |. .|
     *      \  AP COMP  / ~ | V |
     *       \   SCI!" /    |----\ 
     *        ---------     |    ⁀⁀\
     *                      |       \
     *                      \\∖_____∕/
     *                        || ||
     *                      <=/ <=/
     */
}
