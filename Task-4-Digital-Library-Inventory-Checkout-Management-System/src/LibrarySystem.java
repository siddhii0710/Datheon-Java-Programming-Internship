
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LibrarySystem {

    private static final int LOAN_PERIOD_DAYS = 14;
    private static final double DAILY_FINE = 5.0;

    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();

    private Scanner scanner = new Scanner(System.in);

    public void loadBooks(String filename) {

        try (BufferedReader reader = new BufferedReader(
                new FileReader(filename))) {

            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String isbn = data[0].trim();
                String title = data[1].trim();
                String author = data[2].trim();
                String genre = data[3].trim();
                int year = Integer.parseInt(data[4].trim());
                int copies = Integer.parseInt(data[5].trim());

                Book book = new Book(
                        isbn, title, author, genre, year, copies);

                books.put(isbn, book);
            }

            System.out.println("Books loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading dataset: " + e.getMessage());
        }
    }

    public void displayBooks() {

        System.out.println("\n===== LIBRARY BOOK CATALOG =====");

        for (Book book : books.values()) {
            book.displayBook();
            System.out.println("-------------------------");
        }
    }

    public void searchBooks() {

        System.out.print("Enter title, author, or availability: ");
        String keyword = scanner.nextLine().trim().toLowerCase();

        boolean found = false;

        for (Book book : books.values()) {

            if (book.getTitle().toLowerCase().contains(keyword)
                    || book.getAuthor().toLowerCase().contains(keyword)
                    || (keyword.equals("available")
                    && book.getCopiesAvailable() > 0)
                    || (keyword.equals("unavailable")
                    && book.getCopiesAvailable() == 0)) {

                book.displayBook();
                System.out.println("-------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    public void addMember() {

        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine().trim();

        if (id.isEmpty() || members.containsKey(id)) {
            System.out.println("Invalid or existing Member ID.");
            return;
        }

        System.out.print("Enter Member Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Member name cannot be empty.");
            return;
        }

        Member member = new Member(id, name);
        members.put(id, member);

        System.out.println("Member registered successfully!");
    }

    public void checkoutBook() {

        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();

        Member member = members.get(memberId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine().trim();

        Book book = books.get(isbn);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (member.getBorrowedBooks().containsKey(isbn)) {
            System.out.println("Member has already borrowed this book.");
            return;
        }

        if (!book.checkoutBook()) {
            System.out.println("No copies available.");
            return;
        }

        LocalDate checkoutDate = LocalDate.now();
        LocalDate dueDate = checkoutDate.plusDays(LOAN_PERIOD_DAYS);

        member.borrowBook(isbn, dueDate);

        System.out.println("Book checked out successfully!");
        System.out.println("Checkout Date: " + checkoutDate);
        System.out.println("Due Date: " + dueDate);
    }

    public void returnBook() {

        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();

        Member member = members.get(memberId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine().trim();

        Book book = books.get(isbn);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        LocalDate dueDate = member.getDueDate(isbn);

        if (dueDate == null) {
            System.out.println("This member has not borrowed this book.");
            return;
        }

        LocalDate returnDate = LocalDate.now();

        long overdueDays = Math.max(
                0, ChronoUnit.DAYS.between(dueDate, returnDate));

        double fine = overdueDays * DAILY_FINE;

        member.returnBook(isbn);
        book.returnBook();

        System.out.println("Book returned successfully!");
        System.out.println("Return Date: " + returnDate);
        System.out.println("Overdue Days: " + overdueDays);
        System.out.println("Late Fee: Rs. " + fine);
    }

    public void displayMembers() {

        System.out.println("\n===== REGISTERED MEMBERS =====");

        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (Member member : members.values()) {
            member.displayMember();
            System.out.println("-------------------------");
        }
    }

    public void start() {

        loadBooks("books_catalog.csv");

        int choice = 0;

        do {
            System.out.println("\n===== DIGITAL LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Search Books");
            System.out.println("3. Register Member");
            System.out.println("4. Checkout Book");
            System.out.println("5. Return Book");
            System.out.println("6. Display Members");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    displayBooks();
                    break;

                case 2:
                    searchBooks();
                    break;

                case 3:
                    addMember();
                    break;

                case 4:
                    checkoutBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    displayMembers();
                    break;

                case 7:
                    System.out.println("Thank you for using the library system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);

        scanner.close();
    }

    public static void main(String[] args) {

        LibrarySystem library = new LibrarySystem();
        library.start();
    }
}
