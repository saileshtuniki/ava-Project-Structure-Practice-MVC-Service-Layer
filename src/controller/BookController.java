package controller;

import model.Book;
import service.BookService;

public class BookController {

    private BookService service = new BookService();

    public void run(){

        //user actions
        service.addBook(new Book(1, "Clean Code", "Robert M"));
        service.addBook(new Book(2,"Effective Java", "Ram G"));

        System.out.println("All Books: ");
        service.showAllBooks();

        System.out.println("\nSearching for book with ID 2:");
        service.findBook(2);

        System.out.println("\nDeleting book with ID 1:");
        service.deleteBook(1);

        System.out.println("\nAll Books after Deletion:");
        service.showAllBooks();
    }

}
