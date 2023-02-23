package contax;

/**
 * A Contact storing a person's email. Contact is a Person.
 * @author humzahkha0143
 */

public class Contact extends Person {

    String email;
    
    /**
     * Default constructor for a contact.
     * @param age - Given age.
     * @param fN - Given First Name.
     * @param lN - Given Last Name.
     */
    public Contact(int age, String fN, String lN) {
        super(age, fN, lN);
        if(lN.length() >= 4) email = fN.substring(1).toLowerCase() + lN.substring(3).toLowerCase() + "@apcs.edu";
        else throw new IllegalArgumentException("Invalid");
    }
    
    /**
     * @return Stored email 
     */
    public String getEMail() { return email; }
    
    /**
     * @return State of object.
     */
    public String toString() { return "This contact's email is " + email; }

}
