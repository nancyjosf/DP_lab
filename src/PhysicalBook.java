public class PhysicalBook extends Book {
    public PhysicalBook(String title) { super(title); }
    @Override public String getBookType() { return "Physical Book"; }
}