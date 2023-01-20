package geocalc;

/**
 * Class that defines a cylinder. Has two methods and two instance vars. (radius and height)
 * @author humzahkha0143
 */
public class Cylinder {
    private int radius, height;
    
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
     * (Precondition: radius > 0, height > 0)
     * (Postcondition: return value > 0)
     * @return pi * radius^2 * height
     */
    public double getVolume() {
        return (Math.PI * Math.pow(radius, 2) * height);
    }
    
    /**
     * Returns surface area of cylinder.
     * (Precondition: radius > 0, height > 0)
     * (Postcondition: return value > 0)
     * @return pi * 2 * radius * (radius + height)
     */
    public double getSurfaceArea() {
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
