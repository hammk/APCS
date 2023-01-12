package webbInator;

/**
 * Class that represents ax + bx + c = 0
 * with methods for finding the slope and
 * seeing if a point is on the line.
 * @author humzahkha0143
 */
public class WebbLine {
    
    private int a;
    private int b;
    private int c;
    
    /**
     * Default constructor.
     * @param nA - New A to set
     * @param nB - New B to set
     * @param nC - New C to set
     */
    public WebbLine (int nA, int nB, int nC) {
        setA(nA);
        setB(nB);
        setC(nC);
    }
    
    /**
     * Does what it says.
     * @return instance var A
     */
    public int getA() {
        return a;
    }
    /**
     * Does what it says.
     * @param instance var A
     */
    public void setA(int a) {
        this.a = a;
    }
    /**
     * Does what it says.
     * @return instance var B
     */
    public int getB() {
        return b;
    }
    /**
     * Does what it says.
     * @param instance var B
     */
    public void setB(int b) {
        this.b = b;
    }
    /**
     * Does what it says.
     * @return instance var C
     */
    public int getC() {
        return c;
    }
    /**
     * Does what it says.
     * @param instance var C
     */
    public void setC(int c) {
        this.c = c;
    }
    
    /**
     * Performs (-a/b) to get the stored equation's slope
     * @return slope of ax + by + c
     */
    public double getSlope() {
        return (-1 * (double)a) / (double)b;
    }
    
    /**
     * Returns true/false if (A * pX) plus (B * pY) plus C is equal to zero.
     * @param pX - Point's X location.
     * @param pY - Point's Y location.
     */
    public boolean isOnLine(int pX, int pY) {
        if(((a * pX) + (b * pY) + c) == 0) return true;
        return false;
    }
    
    //public static void main(String args) {
    //    System.out.println("\n  ---------       /-- \n / \"HAPPY  \\     /-\\ \n/  BIRSDAY  \\   |. .|\n\\  AP COMP  / ~ | V |\n \\   SCI!\" /    |----\\ \n  ---------     |    ⁀⁀\\ \n                |       \\ \n                \\∖_____∕/\n                  || ||\n                 <=/ <=/\n");
    //}
    
}
