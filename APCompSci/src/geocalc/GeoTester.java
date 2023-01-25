package geocalc;

import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Point2D.Double;

public class GeoTester {

    public static void main(String[] args) {
        
        System.out.println("Cone\n" + Geometry.getConeArea(3, 5));
        System.out.println(Geometry.getConeVolume(3, 5));
        System.out.println("Cylinder\n" + Geometry.getCylinderArea(3, 5));
        System.out.println(Geometry.getCylinderVolume(3, 5));
        System.out.println("Sphere\n" + Geometry.getSphereArea(3));
        System.out.println(Geometry.getSphereVolume(3) + "\n");
        
        System.out.println("2D\n" + Geometry.getEllipseArea(new Ellipse2D.Double(0.0, 0.0, 3.0, 5.0)));
        System.out.println(Geometry.getRectangleArea(new Rectangle(0, 0, 3, 5)) + "\n");
        
        System.out.println("Slope\n" + Geometry.getSlope(new Point2D.Double(3.0, 2.0), new Point2D.Double(4.0, 5.0)));
        System.out.println(Geometry.getSlope(new Point2D.Double(3,5), new Point2D.Double(3,5)));
        System.out.println(Geometry.getSlope(new Point2D.Double(3,5), new Point2D.Double(5,5)));
    }

}
