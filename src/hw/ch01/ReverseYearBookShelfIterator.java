package hw.ch01;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections; // ✅ 추가해야 함

public class ReverseYearBookShelfIterator implements Iterator<Book> {
    private List<Book> reverseBooks;
    private int index;

    public ReverseYearBookShelfIterator(BookShelf bookShelf) {
        this.reverseBooks = new ArrayList<>();
        for (int i = 0; i < bookShelf.getLength(); i++) {
            reverseBooks.add(bookShelf.getBookAt(i));
        }
        Collections.sort(reverseBooks, (b1, b2) -> b2.getYear() - b1.getYear());
    }

    @Override
    public boolean hasNext() {
        return index < reverseBooks.size();
    }

    @Override
    public Book next() {
        return reverseBooks.get(index++);
    }
}