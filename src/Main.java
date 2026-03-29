public class Main {
    public static void main(String[] args) {
        // 1. Setup Dependencies
        Printer printer = new ConsolePrinter();
        NotificationService notifier = msg -> System.out.println("[Alert] " + msg);
        BookRepository repo = new InMemoryRepository();
        
        LibraryService library = LibraryService.getInstance(repo, notifier);

        repo.add(BookFactory.createBook("ebook", "Effective Java", printer));
        repo.add(BookFactory.createBook("physical", "Clean Architecture", printer));

        User nancy = new User.UserBuilder("Nancy")
                             .setPremium(false)
                             .build();

        library.processBorrow("Effective Java", nancy); 
    }
}