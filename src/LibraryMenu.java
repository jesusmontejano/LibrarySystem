
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class LibraryMenu {
    private Library library;
    private UserInteractionLogger logger = new UserInteractionLogger();
    private LibrarySerializer serializer = new LibrarySerializer();  // Added serializer

    public LibraryMenu(Library library) {
        this.library = library;

        // Load the library data when the program starts
        List<Book> books = serializer.loadLibrary("src/resources/data/library.ser");
        if (books != null) {
            library.setBooks(books);
            System.out.println("Library loaded successfully.");
        } else {
            System.out.println("No saved library found. Loading default books.");
            library.loadBooks("src/resources/data/books.txt");
        }
    }

    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);
        boolean isOn = true;

        List<Book> books = library.getBooks();
        while (isOn) {
            System.out.println("Welcome to the Library!");
            System.out.println("What would you like to do: ");
            System.out.println("1. View all books");
            System.out.println("2. Search for a book");
            System.out.println("3. Sort books");
            System.out.println("4. Exit Program");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    library.viewAllBooks();
                    logger.logViewAllBooks();
                    break;
                case 2:
                    System.out.println("Please enter the keyword to search for: ");
                    String keyword = scanner.next();
                    Book book = library.searchBookByKeyword(keyword);
                    System.out.println(book.toString());
                    logger.logSearch(keyword);
                    break;
                case 3:
                    System.out.println("How should the books be sorted by?");
                    System.out.println("1. Title");
                    System.out.println("2. Author");
                    System.out.println("3. Publication Year");
                    int sortChoice = scanner.nextInt();
                    switch (sortChoice) {
                        case 1:
                            Comparator<Book> byTitle = Comparator.comparing(Book::getTitle);
                            SortUtil.insertionSort(books, byTitle);
                            logger.logSort("Insertion Sort");
                            System.out.println(books);
                            break;
                        case 2:
                            Comparator<Book> byAuthor = Comparator.comparing(Book::getAuthor);
                            SortUtil.bubbleSort(books, byAuthor);
                            logger.logSort("BubbleSort");
                            System.out.println(books);
                            break;
                        case 3:
                            Comparator<Book> byPublicationYear = Comparator.comparing(Book::getPublicationYear);
                            SortUtil.quickSort(books, byPublicationYear, 0, books.size() - 1);
                            logger.logSort("QuickSort");
                            System.out.println(books);
                            break;
                        default:
                            System.out.println("Incorrect choice");
                            break;

                    }
                case 4:
                    System.out.println("Thanks for visiting!");
                    serializer.saveLibrary(books, "src/resources/data/library.ser");
                    isOn = false;
                    break;
                default:
                    System.out.println("Incorrect option. Try again.");
                    break;

            }


        }
    }

}
