class Book {
    String title;
    int price;

    // Default Constructor
    Book() {
        title = "Unknown";
        price = 0;
    }

    // Parameterized Constructor
    Book(String t, int p) {
        title = t;
        price = p;
    }

    // Overloaded Constructor
    Book(String t) {
        title = t;
        price = 500;
    }

    void display() {
        System.out.println(title + " " + price);
    }
}

// Driver Class
public class test {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Java", 300);
        Book b3 = new Book("Python");

        b1.display();
        b2.display();
        b3.display();
    }
}