public class BookFactory {
    public static Book createBook(String type, String title, Printer printer) {
        return switch (type.toLowerCase()) {
            case "ebook" -> new EBook(title, printer);
            case "physical" -> new PhysicalBook(title, printer);
            case "historical" -> new HistoricalBook(title, printer);
            default -> throw new IllegalArgumentException("Unknown type");
        };
    }
}