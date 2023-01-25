package collegeStudents;

public class CGTest {

    public static void main(String[] args) {
        
        CollegeStudent st1 = new CollegeStudent("", "", "", 2020);
        CollegeStudent st2 = new CollegeStudent("Hamm", "Khan", "Computer Science and Design", 2027);
        System.out.println(st1.getId());
        //System.out.println(st1.getGradYear());
        //System.out.println(st1.getMajor());
        //System.out.println(st1.getName());
        System.out.println(st2.getId());
        System.out.println(st2.getGradYear());
        System.out.println(st2.getMajor());
        System.out.println(st2.getName());
        System.out.println(st2.toString());

    }

}
