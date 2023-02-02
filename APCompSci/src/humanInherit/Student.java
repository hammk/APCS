package humanInherit;
/**
 * This subclass (of Person) defines a Student.
 * @author humzahkha0143
 */
public class Student extends Person {
    
    private String major;
    
    /**
     * Default constructor; defining a student
     * based on the Person class with the addition
     * of their future major.
     * @param n - Name to set.
     * @param y - Year of birth.
     * @param m - Major they are learning.
     */
    public Student(String n, int y, String m) {
        super(n, y);
        major = m;
        // TODO Auto-generated constructor stub
    }
    
    /**
     * Overridden toString that returns defined student's instance vars.
     *  (Precondition: Name is the student's name and Major is the student's future major.)
     * @throws IllegalArgumentException if Name or Major are empty.
     */
    public String toString() {
        if(name.isEmpty()) throw new IllegalArgumentException();
        return this.getClass().getSimpleName() + " Person Name: " + super.name + ", Birth Year: " + super.year + ", Major: " + major;
    }
    
}
