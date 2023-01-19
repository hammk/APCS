package geocalc;

public class GeoTester {

    public static void main(String[] args) {
        
        Cone c1 = new Cone(3,5);
        System.out.println(c1.getSurfaceArea());
        System.out.println(c1.getVolume());
        
        Cylinder c2 = new Cylinder(3,5);
        System.out.println(c2.getSurfaceArea());
        System.out.println(c2.getVolume());
        
        Sphere c3 = new Sphere(5);
        System.out.println(c3.getSurfaceArea());
        System.out.println(c3.getVolume());

    }

}
