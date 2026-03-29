public class BookFactory {
    public static Book createBook(String type, String title) {
        return switch (type.toLowerCase()) {
            case "ebook" -> new EBook(title);
            case "physical" -> new PhysicalBook(title);
            case "historical" -> new HistoricalBook(title);
            default -> throw new IllegalArgumentException("Unknown type");
        };
    }
}