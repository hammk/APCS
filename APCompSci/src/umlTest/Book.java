package umlTest;

 

public class Book {
    private String title;
    private int isbn;
    
    /**
     * Default constructor; sets Book's title and ISBN.
     * @param title - The title to set.
     * @param ISBN - The ISBN to set.
     */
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
