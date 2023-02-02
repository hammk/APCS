package humanInherit;

public class Instructor extends Person {
    
    private double salary;

    public Instructor(String n, int y, double s) {
        super(n, y);
        salary = s;
        // TODO Auto-generated constructor stub
    }
    
    public String toString(){
        return "Instructor Name: " + getName() + ", Birth Year: " + getYear() + ", Salary: " + salary;
    }

}
