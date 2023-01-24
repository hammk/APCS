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
    
    /**
     * Default constructor; sets string instance vars fName, lName, major, and int instance var gradYear
     * (Precondition: gY > 2022)
     * (Postcondition: gradYear > 2022)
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
    }
    
    /**
     * (Precondition: fName.isEmpty == false, lName.isEmpty == false)
     * (Postcondition: return.isEmpty == false)
     * @return "Hamm Khan" - fName = "Hamm", lName = "Khan"
     */
    public String getName() {
        return fName + " " + lName;
    }
    
    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getGradYear() {
        return gradYear;
    }

    public void setGradYear(int gradYear) {
        this.gradYear = gradYear;
    }
    
}
