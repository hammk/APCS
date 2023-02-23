package contax;

public class Person {

    private int age;
    private String fName;
    private String lName;
    
    /**
     * Default constructor.
     * @param age - Age to set.
     * @param fN - First Name to set.
     * @param lN - Last Name to set.
     * @throws IllegalArgumentException if age is below 18 or last name has less than 4 characters.
     */
    public Person(int age, String fN, String lN) {
        setAge(age);
        fName = fN;
        setLastName(lN);
    }
    
    /**
     * @return Object's name.
     */
    public String getName() { return fName + " " + lName; }
    
    /**
     * @return Object's age.
     */
    public int getAge() { return age; }
    
    /**
     * Sets user's last name.
     * @param lN - last name to set.
     * @throws IllegalArgumentException if supplied last name is below 4 characters long.
     */
    public void setLastName(String lN) {
        if(lName.length() >= 4) lName = lN;
            else throw new IllegalArgumentException("Last Name too Short!");
    }
    
    /**
     * @param age - age to set.
     * @throws IllegalArgumentException if age is below 18.
     */
    public void setAge(int age) {
        if(age > 18) this.age = age;
            else throw new IllegalArgumentException("Underage!");
    }
    
    /**
     * @return State of the object.
     */
    public String toString() { return getName() + " is " + getAge() + " old."; }
    
}
