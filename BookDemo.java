class Book {
    int bookId;
    String title;
    double price;

    // Default constructor
    Book() {
        bookId = 0;
        title = "Unknown";
        price = 0.0;
    }

    // Parameterized constructor
    Book(int id, String name, double p) {
        bookId = id;
        title = name;
        price = p;
    }

    // Overloaded constructor
    Book(int id, String name) {
        bookId = id;
        title = name;
        price = 500.0;
    }

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("----------------");
    }
}

public class BookDemo {
    public static void main(String[] args) {

        Book b1 = new Book();

        Book b2 = new Book(101, "Java Programming", 650.0);

        Book b3 = new Book(102, "Python Programming");

        b1.display();
        b2.display();
        b3.display();
    }
}