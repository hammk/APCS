package geocalc;

/**
 * Class that defines a sphere. Has two methods and one instance var. (radius)
 * @author humzahkha0143
 */
public class Sphere {
    private int radius;
    
    /**
     * Default constructor; sets instance var radius.
     * @param nR - Radius to define sphere with.
     */
    public Sphere (int nR) {
        radius = nR;
    }
    
    /**
     * Returns sphere's volume.
     * (Precondition: radius > 0)
     * (Postcondition: return value > 0)
     * @return (4/3) * pi * radius^3
     */
    public double getVolume() {
        return ((4/3) * Math.PI * Math.pow(radius, 3));
    }
    
    /**
     * Returns sphere's surface area.
     * (Precondition: radius > 0
     * (Postcondition: return value > 0))
     * @return 4 * pi * radius^2
     */
    public double getSurfaceArea() {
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
