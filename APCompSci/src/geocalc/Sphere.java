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
     * (Precondition: nR > 0)
     * (Postcondition: radius > 0)
     */
    public Sphere (int nR) {
        radius = nR;
    }
    
    /**
     * Solves (4/3) * pi * radius^3.
     * (Precondition: radius > 0)
     * (Postcondition: return value > 0)
     * @return Volume of defined Sphere.
     */
    public double getVolume() {
        return ((4/3) * Math.PI * Math.pow(radius, 3));
    }
    
    /**
     * Solves 4 * pi * radius^2.
     * (Precondition: radius > 0
     * (Postcondition: return value > 0))
     * @return Surface area of defined Sphere.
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
