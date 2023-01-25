package collegeStudents;

/**
 * Class to represent a student attending college. Has methods for
 * returning/setting a student's graduation year and major, along
 * with ones that return a student's name and ID number and a
 * toString replacement.
 * @author humzahkha0143
 */
public class CollegeStudent {
    
    private String fName;
    private String lName;
    private String major;  
    private int gradYear;
    private int id;
    private static int counter;
    
    /**
     * Default constructor; sets string instance vars fName, lName, major, and int instance vars gradYear and incremented id
     * (Precondition: gY > 2022, nI > 0)
     * (Postcondition: gradYear > 2022, id > 0)
     * @param nF - New First Name
     * @param nL - New Last Name
     * @param mJ - New Major
     * @param gY - New Grad Year
     */
    public CollegeStudent(String nF, String nL, String mJ, int gY) {
        fName = nF;
        lName = nL;
        major = mJ;
        gradYear = gY;
        id = counter++;
    }
    
    /**
     * (Precondition: fName.isEmpty == false, lName.isEmpty == false)
     * (Postcondition: return.isEmpty == false)
     * @return "Hamm Khan" - fName = "Hamm", lName = "Khan"
     */
    public String getName() {
        if(fName.isEmpty() || lName.isEmpty())
            throw new IllegalArgumentException();
        return fName + " " + lName;
    }
    
    /**
     * (Precondition: major.isEmpty == false)
     * (Postcondition: return.isEmpty == false)
     * @return major
     */
    public String getMajor() {
        if(major.isEmpty())
            throw new IllegalArgumentException();
        return major;
    }
    
    /**
     * (Precondition: major.isEmpty == false)
     * @param major - Major to set.
     */
    public void setMajor(String major) {
        this.major = major;
    }
    
    /**
     * (Precondition: gradYear > 2022)
     * (Postcondition: return > 2022)
     * @return gradYear
     */
    public int getGradYear() {
        if(gradYear <= 2022)
            throw new IllegalArgumentException();
        return gradYear;
    }

    /**
     * (Precondition: gradYear > 2022)
     * @param gradYear - year to set 
     */
    public void setGradYear(int gradYear) {
        if(gradYear <= 2022)
            throw new IllegalArgumentException();
        this.gradYear = gradYear;
    }

    /**
     * (Precondition: id > 0)
     * @return id
     */
    public int getId() {
        return id;
    }
    
    /**
     * Overwrites toString with one that returns information about a student.
     */
    public String toString() {
        return "Name: " + getName() + "\nMajor: " + major + "\nGraduation Year: " + gradYear + "\nStudent ID: " + id;
    }
    
}
