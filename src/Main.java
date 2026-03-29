public class Main {
    public static void main(String[] args) {
        // 1. Setup Dependencies
        NotificationService notifier = msg -> System.out.println("[Alert] " + msg);
        BookRepository repo = new InMemoryRepository();
        
        LibraryService library = LibraryService.getInstance(repo, notifier);

        repo.add(BookFactory.createBook("ebook", "Effective Java"));
        repo.add(BookFactory.createBook("physical", "Clean Architecture"));

        User nancy = new User.UserBuilder("Nancy")
                             .setPremium(false)
                             .build();

        library.processBorrow("Effective Java", nancy); 
    }
}