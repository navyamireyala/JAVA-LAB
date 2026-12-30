class Book {
    String title;
    String author;
    int price;

    // Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0;
    }

    // Parameterized Constructor
    Book(String t, String a, int p) {
        title = t;
        author = a;
        price = p;
    }

    // Overloaded Constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 500;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("----------------");
    }
}

// Driver Class
public class BookDemo {
    public static void main(String[] args) {

        // Default Constructor
        Book b1 = new Book();

        // Parameterized Constructor
        Book b2 = new Book("Java", "James", 600);

        // Overloaded Constructor
        Book b3 = new Book("Python", "Guido");

        b1.display();
        b2.display();
        b3.display();
    }
}