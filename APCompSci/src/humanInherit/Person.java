package humanInherit;
/**
 * This class defines a person.
 * @author humzahkha0143
 */
public class Person {
    
    public String name;
    public int year;
    
    /**
     * Default constructor; defining a person
     * by their name and year of birth.
     * (Precondition: Name represent's person's name, Year represents the year they were born.)
     * @param n - Name to set.
     * @param y - Year to set.
     */
    public Person(String n, int y) {
        name = n;
        year = y;
    }
    
    /**
     * Overridden toString that returns defined person's instance vars.
     *  (Precondition: Name is the person's name, and Year is their birthyear.)
     * @throws IllegalArgumentException if Name is empty.
     */
    public String toString() {
        if(name.isEmpty()) throw new IllegalArgumentException();
        return "Person Name: " + name + ", Birth Year: " + year;
    }
    
    /*
     *        ---------        /--
     *       / "HAPPY  \      /-\
     *      /  BIRSDAY  \    |. .|
     *      \  AP COMP  / ~  | V |
     *       \   SCI!" /    /----\ 
     *        ---------     |    ⁀⁀\________
     *                      |       \/  /\ /
     *                      \\∖_____∕/⁀⁀⁀⁀
     *                          || ||
     *                        <=/ <=/
     */
    
}
