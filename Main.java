public class Main {
    public static void main(String[] args) {

        Book b1 = new Book("Clean Code", "Robert Martin", "Programming", 2008);
        Book b2 = new Book("Clean Code", "Robert Martin", "Programming", 2008);
        Book b3 = new Book("Effective Java", "Joshua Bloch", "Programming", 2017);

        // Object comparison
        System.out.println(b1 == b2);        // false
        System.out.println(b1.equals(b2));   // true

        Library library = new Library();

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        System.out.println("\nAll books:");
        library.displayAllBooks();

        System.out.println("\nSearch by author:");
        library.searchByAuthor("Robert Martin");

        System.out.println("\nSorted by title:");
        library.sortByTitle();
        library.displayAllBooks();

        System.out.println("\nSorted by author:");
        library.sortByAuthor();
        library.displayAllBooks();

        System.out.println("\nSorted by year:");
        library.sortByYear();
        library.displayAllBooks();

        System.out.println("\nTotal books: " + library.countBooks());
    }
}
