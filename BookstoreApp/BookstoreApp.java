import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class BookstoreApp {

    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();

        try {
            File file = new File("books.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");

                String title = data[0];
                String author = data[1];
                String publisher = data[2];
                int year = Integer.parseInt(data[3]);
                double price = Double.parseDouble(data[4]);

                books.add(new Book(title, author, publisher, year, price));
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Test data file not found.");
            return;
        }

        double totalValue = 0;

        System.out.println("Bookstore Inventory:");
        System.out.println("---------------------");

        for (Book book : books) {
            System.out.println(book);
            totalValue += book.getPrice();
        }

        System.out.println("\nTotal inventory value: $" + totalValue);
    }
}