package humanInherit;

public class Person {
    private String name;
    private int year;
    
    public Person(String n, int y) {
        setName(n);
        setYear(y);
    }
    
    public String toString() {
        return "Person Name: " + getName() + ", Birth Year: " + getYear();
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the year
     */
    public int getYear() {
        return year;
    }

    /**
     * @param year the year to set
     */
    public void setYear(int year) {
        this.year = year;
    }
    
}
