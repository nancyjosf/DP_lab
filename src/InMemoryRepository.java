import java.util.ArrayList;
import java.util.List;

public class InMemoryRepository implements BookRepository {
    private final List<Book> books = new ArrayList<>();

    @Override
    public void add(Book book) { books.add(book); }

    @Override
    public Book findByTitle(String title) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst().orElse(null);
    }

    @Override
    public List<Book> getAll() { return books; }
}