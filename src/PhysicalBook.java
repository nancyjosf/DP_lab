public class PhysicalBook extends Book {
    public PhysicalBook(String title, Printer printer) { super(title, printer); }
    @Override public String getBookType() { return "Physical Book"; }
}