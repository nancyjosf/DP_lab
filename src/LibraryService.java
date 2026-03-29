public class LibraryService {
    private static LibraryService instance;
    private final BookRepository repo;
    private final BorrowingProxy proxy;

    private LibraryService(BookRepository repo, NotificationService notifier) {
        this.repo = repo;
        this.proxy = new BorrowingProxy(notifier);
    }

    public static synchronized LibraryService getInstance(BookRepository repo, NotificationService notifier) {
        if (instance == null) {
            instance = new LibraryService(repo, notifier);
        }
        return instance;
    }

    public void addBook(Book book) {
        repo.add(book);
    }

    public void processBorrow(String title, User user) {
        Book book = repo.findByTitle(title);
        if (book != null) {
            proxy.attemptBorrow(book, user);
        } else {
            System.out.println("Book not found.");
        }
    }
}