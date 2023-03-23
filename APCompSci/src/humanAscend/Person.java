package humanAscend;

/**
 * Represents a person's first and last name.
 * @author humzahkha0143
 *
 */

public class Person {
    
    private String fName;
    private String lName;
    
    public Person (String f, String l) {
        fName = f;
        lName = l;
    }
    
    public Person (String f) {
        fName = f;
        lName = "";
    }

    /**
     * @return the fName
     */
    public String getfName() {
        return fName;
    }

    /**
     * @param fName the fName to set
     */
    public void setfName(String fName) {
        this.fName = fName;
    }

    /**
     * @return the lName
     */
    public String getlName() {
        return lName;
    }

    /**
     * @param lName the lName to set
     */
    public void setlName(String lName) {
        this.lName = lName;
    }
    
    /**
     * returns data on person
     */
    public String toString() {
        if(lName.isEmpty()) return getfName();
        return getfName() + " " + getlName();
    }
    
    /*
     *        ---------        /--
     *       / "HAPPY  \      /-\
     *      /  BIRSDAY  \    |. .|
     *      \  AP COMP  / ~  | V |
     *       \   SCI!" /    /----\ 
     *        ---------     |    ⁀⁀\________
     *                      |       \/  /\ /
     *                      \∖_____∕/⁀⁀⁀⁀
     *                         || ||
     *                        <=/<=/
     */
    
}
