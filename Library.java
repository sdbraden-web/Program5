import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * Stores and searches for books in the library.
 *
 * @author KC Morgan
 * @Kcmorgan@mtu.edu
 * @author shanon braden
 * @sdbraden@mtu.edu
 * Class: CS1121
 * @date 12/10/2026
 * @version 1.0
 */
public class Library {

    /** List of books */
    private List<Book> books;

    /**
     * Creates an empty library.
     */
    public Library() {
        books = new ArrayList<Book>();
    }

    /**
     * Creates a library from a list of books.
     * @param books List of books
     */
    public Library(List<Book> books) {
        this.books = new ArrayList<Book>(books);
    }  /**
     * Reads books from a file and adds them to the library.
     * @param fileName Name of the file
     * @throws FileNotFoundException If the file is not found
     */
    public void loadBooks(String fileName) throws FileNotFoundException {

        Scanner scanner = new Scanner(new File(fileName));

        int amount = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < amount; i++) {

            int id = Integer.parseInt(scanner.nextLine().trim());
            String title = scanner.nextLine().trim();
            String author = scanner.nextLine().trim();
            String[] words = scanner.nextLine().split(",");

            List<String> keywords = new ArrayList<String>();

            for (int j = 0; j < words.length; j++) {
                keywords.add(words[j].trim());
            }

            Book book = new Book(title, author, id, keywords);
            books.add(book);
        }

        scanner.close();
    }

    /**
     * Returns a copy of all books.
     * @return List of books
     */
    public List<Book> getAllBooks() {
        return new ArrayList<Book>(books);
    }

    /**
     * Removes a book from the library.
     * @param book Book being removed
     */
    public void removeBook(Book book) {
        books.remove(book);
    }

    /**
     * Finds a book by its ID.
     * @param id Book ID
     * @return Matching book or null if not found
     */
    public Book getBookById(int id) {

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                return books.get(i);
            }
        }

        return null;
    }

    /**
     * Gets all keywords without duplicates.
     * @return List of keywords
     */
    public List<String> getAllKeywords() {

        List<String> keywords = new ArrayList<String>();

        for (Book book : books) {
            for (String word : book.getKeywords()) {
                if (!keywords.contains(word)) {
                    keywords.add(word);
                }
            }
        }

        return keywords;
    }

    /**
     * Finds books written by an author.
     * @param author Name of the author
     * @return List of matching books
     */
    public List<Book> getAllBooksByAuthor(String author) {

        List<Book> results = new ArrayList<Book>();

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                results.add(book);
            }
        }

        return results;
    }

    /**
     * Finds books with a specific keyword.
     * @param keyword Keyword being searched for
     * @return List of matching books
     */
    public List<Book> getAllBooksWithKeyword(String keyword) {

        List<Book> results = new ArrayList<Book>();

        for (Book book : books) {
            for (String word : book.getKeywords()) {
                if (word.equalsIgnoreCase(keyword)) {
                    results.add(book);
                    break;
                }
            }
        }

        return results;
    }

    /**
     * Finds books containing part of a title.
     * @param title Title being searched for
     * @return List of matching books
     */
    public List<Book> getAllBooksWithTitleLike(String title) {

        List<Book> results = new ArrayList<Book>();

        for (Book book : books) {
            String bookTitle = book.getTitle().toLowerCase();

            if (bookTitle.contains(title.toLowerCase())) {
                results.add(book);
            }
        }

        return results;
    }
}