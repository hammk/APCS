package contax;

public class Person {

    private int age;
    private String fName;
    private String lName;
    
    public Person(int age, String fN, String lN) {
        setAge(age);
        fName = fN;
        setLastName(lN);
    }
    
    public String getName() { return fName + " " + lName; }
    
    public int getAge() { return age; }
    
    public void setLastName(String lN) {
        if(lName.length() >= 4) lName = lN;
            else throw new IllegalArgumentException();
    }
    
    public void setAge(int age) {
        if(age > 18) this.age = age;
            else throw new IllegalArgumentException("Underage");
    }
    
    public String toString() { return getName() + " is " + getAge() + " old."; }
    
}
