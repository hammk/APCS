package umlTest;

 

public class Book {
    private String title;
    private int isbn;
    
    public Book (String title, int ISBN) {
        this.title = title;
        this.isbn = ISBN;
    }
    
    /** 
     * @return the title
     */
    public String getTitle() {
        return title;
    }
    
    /**
     * @return the isbn
     */
    public int getIsbn() {
        return isbn;
    }
    
}
