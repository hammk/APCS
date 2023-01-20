package geocalc;

/**
 * Class that defines a cone. Has two methods and two instance vars. (radius and height)
 * @author humzahkha0143
 */
public class Cone {
    private int radius, height;
    
    /**
     * Default constructor; sets instance vars radius and height.
     * @param nR - New Radius
     * @param nH - New Height
     */
    public Cone (int nR, int nH) {
        radius = nR;
        height = nH;
    }
    
    /**
     * Returns volume of cone.
     * (Precondition: radius > 0, height > 0)
     * (Postcondition: return value > 0)
     * @return pi * radius^2 * (height/3)
     */
    public double getVolume() {
        return (Math.PI * Math.pow(radius, 2) * (height/3.0));
    }
    
    /**
     * Returns surface area of cone.
     * (Precondition: radius > 0, height > 0)
     * (Postcondition: return value > 0)
     * @return pi * radius * (radius + sqrt(height^2 + radius^2))
     */
    public double getSurfaceArea() {
        double pyt = Math.sqrt(Math.pow(radius, 2) + Math.pow(height, 2));
        return Math.PI * radius * (radius + pyt);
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
