import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    // Add book
    public void addBook(Book book) {
        books.add(book);
    }

    // Remove book
    public void removeBook(Book book) {
        books.remove(book);
    }

    // Search by title
    public void searchByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println(book);
            }
        }
    }

    // Search by author
    public void searchByAuthor(String author) {
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book);
            }
        }
    }

    // Search by genre
    public void searchByGenre(String genre) {
        for (Book book : books) {
            if (book.getGenre().equalsIgnoreCase(genre)) {
                System.out.println(book);
            }
        }
    }

    // Display all books
    public void displayAllBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    // Count books
    public int countBooks() {
        return books.size();
    }

    // Sort by title (Comparable)
    public void sortByTitle() {
        Collections.sort(books);
    }

    // Sort by author
    public void sortByAuthor() {
        Collections.sort(books, new AuthorComparator());
    }

    // Sort by publication year
    public void sortByYear() {
        Collections.sort(books, new YearComparator());
    }
}
