package squareInherit;

import java.awt.Rectangle;

public class Square extends Rectangle {

    public Square(int x, int y, int l) {
        super(0, 0, l, l);
        super.setFrameFromCenter(x, y, x + (l/2), y + (l/2));
    }
    
    public double getArea() {
        return this.getWidth() * this.getHeight();
    }

}
