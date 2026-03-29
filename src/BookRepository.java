import java.util.List;

public interface BookRepository {
    void add(Book book);
    Book findByTitle(String title);
    List<Book> getAll();
}