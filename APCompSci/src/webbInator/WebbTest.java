package webbInator;

public class WebbTest {

    public static void main(String[] args) {
        
        WebbLine line1 = new WebbLine(5, 4, -17);
        System.out.println(line1.getSlope());
        System.out.println(line1.isOnLine(5, -2));
        
        WebbLine line2 = new WebbLine(-25, 40, 30);
        System.out.println(line2.getSlope());
        System.out.println(line2.isOnLine(5, -2));

    }

}
