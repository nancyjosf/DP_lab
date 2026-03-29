public abstract class Book implements Borrowable {
    protected String title;
    protected boolean isAvailable = true;
    protected Printer printer;

    public Book(String title, Printer printer) {
        this.title = title;
        this.printer = printer;
    }

    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }

    @Override
    public boolean canBeBorrowedBy(User user) {
        return true;
    }
}