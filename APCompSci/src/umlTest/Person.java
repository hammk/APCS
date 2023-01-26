package umlTest;

public class Person {
    
    private String name;
    private Book book;
    
    /**
     * (Precondition: name.isEmpty() == false)
     * @return The stored name.
     */
    public String getName() {
        return name;
    }
    /**
     * (Precondition: name.isEmpty() == false)
     * @param name - The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * If the person's book ISBN is the same as
     * the given book's ISBN, he/she has read it
     * and the method returns true. If not, return false.
     * @param bk - Book object.
     * @return
     */
    public boolean hasRead(Book bk) {
        if(book.getIsbn() == bk.getIsbn()) return true;
        return false;
    }
    
}
