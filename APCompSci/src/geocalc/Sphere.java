package geocalc;

public class Sphere {
    private static int radius;
    
    /**
     * Default constructor; sets instance var radius.
     * @param nR - Radius to define sphere with.
     */
    public Sphere (int nR) {
        radius = nR;
    }
    
    /**
     * Returns sphere's volume.
     * @return (4/3) * pi * radius^3
     */
    public static double getVolume() {
        return ((4/3) * Math.PI * Math.pow(radius, 3));
    }
    
    /**
     * Returns sphere's surface area.
     * @return 4 * pi * radius^2
     */
    public static double getSurfaceArea() {
        return Math.pow(radius, 2) * Math.PI * 4;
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
