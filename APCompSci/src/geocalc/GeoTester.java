package geocalc;

public class GeoTester {

    public static void main(String[] args) {
        
        System.out.println("Cone\n" + Geometry.getConeArea(3, 5));
        System.out.println(Geometry.getConeVolume(3, 5));
        System.out.println("Cylinder\n" + Geometry.getCylinderArea(3, 5));
        System.out.println(Geometry.getCylinderVolume(3, 5));
        System.out.println("Sphere\n" + Geometry.getSphereArea(3));
        System.out.println(Geometry.getSphereVolume(3));

    }

}
