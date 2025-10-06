package repository;

import model.Book;

import java.util.ArrayList;
import java.util.List;


public class BookRepository {
    private List<Book> books = new ArrayList<>();

    public List<Book> findAll(){
        return books;
    }

    public void save(Book book){
        books.add(book);
    }

    public void deleteById(int id){
        books.removeIf(book ->  book.getId() == id);
    }

    public Book findById(int id){
        return  books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);

    }

}
