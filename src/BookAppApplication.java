import controller.BookController;

public class BookAppApplication {
    public static void main(String[] args) {
        BookController controller = new BookController();

        controller.run();   //start the App
    }
}
