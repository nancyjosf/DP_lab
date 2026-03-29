public class HistoricalBook extends Book {
    public HistoricalBook(String title, Printer printer) {
        super(title, printer);
    }

    @Override
    public String getBookType() {
        return "Historical Book";
    }
}