package humanInherit;
/**
 * This subclass (of Person) defines an instructor.
 * @author humzahkha0143
 */
public class Instructor extends Person {
    
    private double salary;

    /**
     * Default constructor; defining an instructor
     * based on the Person class with the addition
     * of their current salary.
     * @param n - Name to set.
     * @param y - Year of birth.
     * @param m - Major they are learning.
     */
    public Instructor(String n, int y, double s) {
        super(n, y);
        salary = s;
        // TODO Auto-generated constructor stub
    }
    
    /**
     * Overridden toString that returns defined instructor's instance vars.
     *  (Precondition: Name is the student's name and Major is the student's future major.)
     * @throws IllegalArgumentException if Name is empty.
     */
    public String toString(){
        if(name.isEmpty()) throw new IllegalArgumentException();
        return this.getClass().getSimpleName() + " Person Name: " + super.name + ", Birth Year: " + super.year + ", Salary: " + salary;
    }

}
