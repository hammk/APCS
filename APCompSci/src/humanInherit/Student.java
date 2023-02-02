package humanInherit;

public class Student extends Person {
    
    private String major;
    
    public Student(String n, int y, String m) {
        super(n, y);
        major = m;
        // TODO Auto-generated constructor stub
    }
    
    public String toString() {
        return "Student Name: " + super.getName() + ", Birth Year: " + super.getYear() + ", Major: " + major;
    }
    
}
