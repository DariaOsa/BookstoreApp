public class Book {
    private String title;
    private String author;
    private String publisher;
    private int yearOfPublication;
    private double price;

    public Book(String title, String author, String publisher, int yearOfPublication, double price) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearOfPublication = yearOfPublication;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Title: " + title +
               ", Author: " + author +
               ", Publisher: " + publisher +
               ", Year: " + yearOfPublication +
               ", Price: $" + price;
    }
}

import java.util.ArrayList;
import java.util.Scanner;

public class BookstoreApp {

    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter book data (title,author,publisher,year,price).");
        System.out.println("Press Ctrl+D (Linux/Mac) or Ctrl+Z + Enter (Windows) when done.\n");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] data = line.split(",");

            String title = data[0];
            String author = data[1];
            String publisher = data[2];
            int yop = Integer.parseInt(data[3]);
            double price = Double.parseDouble(data[4]);

            Book book = new Book(title, author, publisher, yop, price);
            books.add(book);
        }

        scanner.close();

        double totalValue = 0;

        System.out.println("\nBooks in Store:");
        for (Book book : books) {
            System.out.println(book);
            totalValue += book.getPrice();
        }

        System.out.println("\nTotal value of books: $" + totalValue);
    }
}
//Paste this exactly into the Input section:
The Hobbit,J.R.R. Tolkien,HarperCollins,1937,12.99
1984,George Orwell,Secker & Warburg,1949,10.50
Clean Code,Robert C. Martin,Prentice Hall,2008,35.99
The Alchemist,Paulo Coelho,HarperOne,1988,14.25
Effective Java,Joshua Bloch,Addison-Wesley,2018,45.00

//Expected Output
Books in Store:
Title: The Hobbit, Author: J.R.R. Tolkien, Publisher: HarperCollins, Year: 1937, Price: $12.99
Title: 1984, Author: George Orwell, Publisher: Secker & Warburg, Year: 1949, Price: $10.5
Title: Clean Code, Author: Robert C. Martin, Publisher: Prentice Hall, Year: 2008, Price: $35.99
Title: The Alchemist, Author: Paulo Coelho, Publisher: HarperOne, Year: 1988, Price: $14.25
Title: Effective Java, Author: Joshua Bloch, Publisher: Addison-Wesley, Year: 2018, Price: $45.0

Total value of books: $118.73