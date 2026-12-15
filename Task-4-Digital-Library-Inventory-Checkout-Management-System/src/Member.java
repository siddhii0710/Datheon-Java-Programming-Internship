
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Member {

    private String memberId;
    private String name;
    private Map<String, LocalDate> borrowedBooks;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new HashMap<>();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public Map<String, LocalDate> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(String isbn, LocalDate dueDate) {
        borrowedBooks.put(isbn, dueDate);
    }

    public boolean returnBook(String isbn) {
        return borrowedBooks.remove(isbn) != null;
    }

    public LocalDate getDueDate(String isbn) {
        return borrowedBooks.get(isbn);
    }

    public void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + name);
        System.out.println("Borrowed Books: " + borrowedBooks.size());
    }
}
