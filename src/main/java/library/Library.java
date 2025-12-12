package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private FileHandler fileHandler = new FileHandler();

    public Library() {
        books = fileHandler.loadBooks();
        members = fileHandler.loadMembers();
        System.out.println("Library Loaded: " + books.size() + " books, " + members.size() + " members");
    }

    public void addBook(Book book) {
        books.add(book);
        fileHandler.saveBooks(books);
        System.out.println("Book added!");
    }

    public void removeBook(String isbn) {
        Book b = findBook(isbn);
        if (b != null) {
            books.remove(b);
            fileHandler.saveBooks(books);
            System.out.println("Book removed!");
        } else System.out.println("Book not found.");
    }

    public void registerMember(Member m) {
        members.add(m);
        fileHandler.saveMembers(members);
        System.out.println("Member registered!");
    }

    public Book findBook(String isbn) {
        return books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst().orElse(null);
    }

    public Member findMember(String id) {
        return members.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    public void borrowBook(String isbn, String memberId) {
        Book book = findBook(isbn);
        Member member = findMember(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid book or member.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Book already borrowed.");
            return;
        }

        book.setAvailable(false);
        book.setBorrowedBy(memberId);
        book.setDueDate(LocalDate.now().plusDays(14));
        member.borrowBook(isbn);

        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);

        System.out.println("Borrowed! Due date: " + book.getDueDate());
    }

    public void returnBook(String isbn, String memberId) {
        Book book = findBook(isbn);
        Member member = findMember(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid book/member.");
            return;
        }

        book.setAvailable(true);
        book.setBorrowedBy(null);
        book.setDueDate(null);
        member.returnBook(isbn);

        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);

        System.out.println("Book returned successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) System.out.println("No books available.");
        else books.forEach(System.out::println);
    }

    public void statistics() {
        long available = books.stream().filter(Book::isAvailable).count();
        long borrowed = books.size() - available;
        long overdue = books.stream().filter(b -> !b.isAvailable() && b.isOverdue()).count();

        System.out.println("\n=== STATISTICS ===");
        System.out.println("Total books: " + books.size());
        System.out.println("Available: " + available);
        System.out.println("Borrowed: " + borrowed);
        System.out.println("Overdue: " + overdue);
        System.out.println("Members: " + members.size());
    }
}
