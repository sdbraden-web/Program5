import java.io.FileNotFoundException;

/**
 * Tests the library program.
 *
 * @author KC Morgan
 * Class: CS1121
 * @version 1.0
 */
public class LibraryTest {

    /**
     * Tests the library methods.
     * @param args Command line arguments
     * @throws FileNotFoundException If the file is not found
     */
    public static void main(String[] args)
            throws FileNotFoundException {

        Library library = new Library();

        library.loadBooks("librarybooks.txt");

        System.out.println("Total books:");
        System.out.println(library.getAllBooks().size());

        System.out.println("Total keywords:");
        System.out.println(library.getAllKeywords().size());

        System.out.println("Book with ID 1:");
        System.out.println(library.getBookById(1).getTitle());

        System.out.println("Books by Frank Herbert:");
        System.out.println(
            library.getAllBooksByAuthor("Frank Herbert").size());

        System.out.println("Science Fiction books:");
        System.out.println(
            library.getAllBooksWithKeyword("Science Fiction").size());

        System.out.println("Harry Potter books:");
        System.out.println(
            library.getAllBooksWithTitleLike("Harry Potter").size());

        library.removeBook(library.getBookById(1));

        System.out.println("Books after removing one:");
        System.out.println(library.getAllBooks().size());
    }
}