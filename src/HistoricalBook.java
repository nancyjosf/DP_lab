public class HistoricalBook extends Book {
    public HistoricalBook(String title) {
        super(title);
    }

    @Override
    public String getBookType() {
        return "Historical Book";
    }
}