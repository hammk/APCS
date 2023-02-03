package squareInherit;

import java.awt.Rectangle;

/**
 * Subclass of the Rectangle superclass to represent a square.
 * Only one method, getArea()
 * @author humzahkha0143
 */

public class Square extends Rectangle {

    /**
     * Default constructor. 
     * (Precondition: X or Y do not represent the default top-left corner of the rectangle.)
     * @param x - X coordinate for the center of the square.
     * @param y - Y coordinate for the center of the square.
     * @param l - Side length of square.
     */
    public Square(int x, int y, int l) {
        super(0, 0, l, l);
        super.setFrameFromCenter(x, y, x + (l/2), y + (l/2));
    }
    
    /**
     * Squares the side length of the given square. 
     * (Precondition: Side length of square is not zero.)
     * @return width ^ 2
     */
    public int getArea() {
        return (int) Math.pow(super.width, 2);
    }

}
