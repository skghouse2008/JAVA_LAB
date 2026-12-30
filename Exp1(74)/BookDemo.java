
package JAVA_PROGRAMS; 

class Book {

    int bookId;
    String bookName;
    double price;

    // Default Constructor
    Book() {
        bookId = 101;
        bookName = "Java";
        price = 450;
    }

    // Parameterized Constructor
    Book(int id, String name) {
        bookId = id;
        bookName = name;
        price = 500;
    }

    // Overloaded Constructor
    Book(int id, String name, double p) {
        bookId = id;
        bookName = name;
        price = p;
    }

    // Display Method
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}

// Driver Class
public class BookDemo {

    public static void main(String[] args) {

        // Default Constructor
        Book b1 = new Book();

        // Parameterized Constructor
        Book b2 = new Book(102, "Python");

        // Overloaded Constructor
        Book b3 = new Book(103, "C Programming", 350);

        // Display Details
        b1.display();
        b2.display();
        b3.display();
    }
}
