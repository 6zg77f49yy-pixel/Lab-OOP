import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    private static final Path FILE = Path.of("books.txt");

    public static void main(String[] args) {
        Book[] books = {
            new Book("Война и мир", "Толстой", 1869, 950.00, true),
            new Book("Идиот", "Достоевский", 1869, 520.50, false),
            new Book("Мастер и Маргарита", "Булгаков", 1967, 610.00, true),
            new Book("Евгений Онегин", "Пушкин", 1833, 340.00, true),
            new Book("Мёртвые души", "Гоголь", 1842, 415.90, false),
            new Book("Отцы и дети", "Тургенев", 1862, 380.00, true),
            new Book("Герой нашего времени", "Лермонтов", 1840, 299.90, true),
            new Book("Обломов", "Гончаров", 1859, 455.00, false),
            new Book("Тихий Дон", "Шолохов", 1940, 1120.00, true),
            new Book("Доктор Живаго", "Пастернак", 1957, 730.00, false),
            new Book("Двенадцать стульев", "Ильф и Петров", 1928, 470.00, true),
            new Book("Белая гвардия", "Булгаков", 1925, 390.50, true)
        };

        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println();
            System.out.println("1-по названию  2-по автору  3-по году  4-по цене");
            System.out.println("5-по наличию   6-показать   7-записать в файл  0-выход");
            System.out.print("Выбор: ");
            if (!in.hasNextLine()) return;
            switch (in.nextLine().trim()) {
                case "1" -> sortAndPrint(books, Comparator.comparing(Book::getTitle));
                case "2" -> sortAndPrint(books,
                        Comparator.comparing(Book::getAuthor).thenComparing(Book::getTitle));
                case "3" -> sortAndPrint(books, Comparator.comparingInt(Book::getYear));
                case "4" -> sortAndPrint(books, Comparator.comparingDouble(Book::getPrice));
                case "5" -> sortAndPrint(books,
                        Comparator.comparing(Book::isAvailable).reversed());
                case "6" -> print(books);
                case "7" -> save(books);
                case "0" -> { return; }
                default -> System.out.println("Нет такого пункта.");
            }
        }
    }

    private static void sortAndPrint(Book[] books, Comparator<Book> order) {
        Arrays.sort(books, order);
        print(books);
    }

    private static void print(Book[] books) {
        for (Book b : books) System.out.println(b);
    }

    private static void save(Book[] books) {
        try {
            Files.write(FILE, Arrays.stream(books).map(Book::toString).toList(),
                    StandardCharsets.UTF_8);
            System.out.println("Массив записан в " + FILE.toAbsolutePath().getFileName());
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
