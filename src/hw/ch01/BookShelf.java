package hw.ch01;
import java.util.Iterator;

public class BookShelf implements Iterable<Book> {
    private Book[] books;
    private int last = 0;

    public BookShelf(int maxsize) {
        this.books = new Book[maxsize];
    }

    public Book getBookAt(int index) {
        return books[index];
    }

    public void appendBook(Book book) {
        this.books[last] = book;
        last++;
    }

    public int getLength() {
        return last;
    }

    @Override
    public Iterator<Book> iterator() {
        return new BookShelfIterator(this);
    }

    // [2-1] 장르 필터 메소드 추가
    public Iterator<Book> iteratorByGenre(String genre) {
        return new GenreBookShelfIterator(this, genre);
    }
    // [2-2] 출판년도 역순 메소드 추가
    public Iterator<Book> iteratorByYear() {
        return new ReverseYearBookShelfIterator(this);
    }
}