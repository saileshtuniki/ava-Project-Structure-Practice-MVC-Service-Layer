package service;

import model.Book;
import repository.BookRepository;


public class BookService {
    private BookRepository repository = new BookRepository();


    public void addBook(Book book){
        repository.save(book);
    }

    public void showAllBooks(){
        for(Book book : repository.findAll()){
            System.out.println(book);
        }
    }

    public void deleteBook(int id){
        repository.deleteById(id);
    }

    public void findBook(int id){
        Book book = repository.findById(id);
        if(book != null){
            System.out.println("Found: "+ book);
        }else{
            System.out.println("Book not found");
        }
    }
}


