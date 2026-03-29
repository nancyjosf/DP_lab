public class EBook extends Book {
    public EBook(String title, Printer printer) { super(title, printer); }
    @Override public String getBookType() { return "E-Book"; }

    @Override
    public boolean canBeBorrowedBy(User user) {
        return user.isPremium();
    }
}