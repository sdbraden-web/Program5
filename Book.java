import java.util.ArrayList;
import java.util.List;

/**
 * Stores the information for a book.
 *
 * @author KC Morgan
 * Class: CS1121, 
 * @version 1.0
 */
public class Book {

    /** Book title */
    private String title;

    /** Book author */
    private String author;

    /** Book ID */
    private int id;

    /** Book keywords */
    private List<String> keywords;

    /**
     * Creates an empty book.
     */
    public Book() {
        title = "";
        author = "";
        id = 0;
        keywords = new ArrayList<String>();
    }

    /**
     * Creates a book with its information.
     * @param title Book title
     * @param author Book author
     * @param id Book ID
     * @param keywords Book keywords
     */
    public Book(String title, String author, int id,
            List<String> keywords) {
        this.title = title;
        this.author = author;
        this.id = id;
        this.keywords = keywords;
    }

    /**
     * @return Book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * @param title New book title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * @return Book author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * @param author New book author
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * @return Book ID
     */
    public int getId() {
        return id;
    }

    /**
     * @param id New book ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return Book keywords
     */
    public List<String> getKeywords() {
        return keywords;
    }

    /**
     * @param keywords New book keywords
     */
    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }
}