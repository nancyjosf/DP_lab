public abstract class Book implements Borrowable {
    protected String title;
    protected boolean isAvailable = true;

    public Book(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }

    @Override
    public boolean canBeBorrowedBy(User user) {
        return true;
    }
}