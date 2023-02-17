package contax;

public class Contact extends Person {

    String email;
    
    public Contact(int age, String fN, String lN) {
        super(age, fN, lN);
        email = fN.substring(1).toLowerCase() + lN.substring(3).toLowerCase() + "@apcs.edu";
    }
    
    public String getEMail() { return email; }
    
    public String toString() { return ""; }

}
