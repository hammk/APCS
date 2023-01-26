package umlTest;

public class Person {
    
    private String name;
    private Book book;
    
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
     * 
     * @param bk
     * @return
     */
    public boolean hasRead(Book bk) {
        if(book.getTitle().equals(bk.getTitle())) return true;
        return false;
    }
    
}
