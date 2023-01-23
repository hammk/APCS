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
     * (Precondition: nR > 0, nH > 0)
     * (Postcondition: radius > 0, height > 0)
     */
    public Cylinder (int nR, int nH) {
        radius = nR;
        height = nH;
    }
    
    /**
     * Solves pi * radius^2 * height.
     * (Precondition: radius > 0, height > 0)
     * (Postcondition: return value > 0)
     * @return Volume of Cylinder 
     */
    public double getVolume() {
        return (Math.PI * Math.pow(radius, 2) * height);
    }
    
    /**
     * Solves pi * 2 * radius * (radius + height).
     * (Precondition: radius > 0, height > 0)
     * (Postcondition: return value > 0)
     * @return Returns surface area of cylinder.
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
