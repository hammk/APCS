package geocalc;

import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;

/**
 * A wrapper of sorts for the Cylinder, Cone, and Sphere classes.
 * Static versions of each shape class's methods provided (returning volume/surface area)
 * @author humzahkha0143
 */
public class Geometry {
    
    /**
     * Returns volume of a sphere with a given radius.
     * @param r - Sphere radius.
     * @return Sphere volume.
     * (Precondition: r > 0)
     * (Postcondition: return > 0)
     */
    public static double getSphereVolume(int r) {
        Sphere s1 = new Sphere (r);
        return s1.getVolume();
    }
    
    /**
     * Returns surface area of a sphere with a given radius.
     * @param r - Sphere radius.
     * @return Sphere surface area.
     * (Precondition: r > 0)
     * (Postcondition: return > 0)
     */
    public static double getSphereArea(int r) {
        Sphere s1 = new Sphere (r);
        return s1.getSurfaceArea();
    }
    
    /**
     * Returns volume of a cylinder with a given radius and height.
     * @param r - Cylinder radius.
     * @param h - Cylinder height.
     * @return Cylinder volume.
     * (Precondition: r > 0, h > 0)
     * (Postcondition: return > 0)
     */
    public static double getCylinderVolume(int r, int h) {
        Cylinder s2 = new Cylinder (r, h);
        return s2.getVolume();
    }
    
    /**
     * Returns surface area of a cylinder with a given radius and height.
     * @param r - Cylinder radius.
     * @param h - Cylinder height.
     * @return Cylinder surface area.
     * (Precondition: r > 0, h > 0)
     * (Postcondition: return > 0)
     */
    public static double getCylinderArea(int r, int h) {
        Cylinder s2 = new Cylinder (r, h);
        return s2.getSurfaceArea();
    }
    
    /**
     * Returns volume of a cone with a given radius and height.
     * @param r - Cone radius.
     * @param h - Cone height.
     * @return Cone volume.
     * (Precondition: r > 0, h > 0)
     * (Postcondition: return > 0)
     */
    public static double getConeVolume(int r, int h) {
        Cone s3 = new Cone (r, h);
        return s3.getVolume();
    }
    
    /**
     * Returns surface area of a cone with a given radius and height.
     * @param r - Cone radius.
     * @param h - Cone height.
     * @return Cone surface area.
     * (Precondition: r > 0, h > 0)
     * (Postcondition: return > 0)
     */
    public static double getConeArea(int r, int h) {
        Cone s3 = new Cone (r, h);
        return s3.getSurfaceArea();
    }
    
    /**
     * Uses Ellipse2D instance vars height and width to calculate area.
     * @param elpse - Ellipse2D.Double object
     * @return Area of ellipse.
     * (Precondition: elpse.height > 0, elpse.width > 0)
     * (Postcondition: return > 0)
     */
    public static double getEllipseArea(Ellipse2D.Double elpse) {
        return Math.PI * (elpse.height * elpse.width);
    }
    
    /**
     * Uses Rectangle instance vars height and width to return area.
     * @param rect - Rectangle object
     * @return Area of rectangle.
     * (Precondition: rect.width > 0, rect.height > 0)
     * (Postcondition: return > 0)
     */
    public static double getRectangleArea(Rectangle rect) {
        return rect.width * rect.height;
    }
    
    /**
     * Uses two points to determine slope.
     * (Precondition: pt1.x != pt2.x,)
     * @param pt1 - Point2D.Double object.
     * @param pt2 - Point2D.Double object.
     * @return -999 if pt1 position is same as pt2
     */
    public static double getSlope(Point2D.Double pt1, Point2D.Double pt2) {
        if(pt1.distance(pt2) > 0) {
            
            double ptx = 0;
            double pty = 0;
                if(pt2.x > pt1.x) ptx = pt2.x - pt1.x;
                    else if(pt2.x == pt1.x) return -999;
                    else ptx = pt1.x - pt2.x;
                
                if(pt2.y > pt1.y) pty = pt2.y - pt1.y;
                    else if(pt2.y == pt1.y) pty = 1;
                    else pty = pt1.y - pt2.y;
            return ptx/pty;
            
        }
        return -999.0;
    }
    
}
