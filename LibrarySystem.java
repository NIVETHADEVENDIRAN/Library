import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIssued(boolean issued) {
        isIssued = issued;
    }
}
class Member {
    private int memberId;
    private String name;
    private Book issuedBook;
    private LocalDate issueDate;
    private LocalDate dueDate;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public Book getIssuedBook() {
        return issuedBook;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIssuedBook(Book issuedBook) {
        this.issuedBook = issuedBook;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
public class LibrarySystem {

    static Scanner sc = new Scanner(System.in);
    static List<Book> books = new ArrayList<>();
    static List<Member> members = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Create Member");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Add Book");
            System.out.println("5. Remove Book");
            System.out.println("6. Update Book");
            System.out.println("7. Show All Books");
            System.out.println("8. Remove Member");
            System.out.println("9. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: createMember(); break;
                case 2: issueBook(); break;
                case 3: returnBook(); break;
                case 4: addBook(); break;
                case 5: removeBook(); break;
                case 6: updateBook(); break;
                case 7: showBooks(); break;
                case 8: removeMember(); break;
                case 9: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
    static void createMember() {
        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Member m : members) {
            if (m.getMemberId() == id) {
                System.out.println("Member ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        members.add(new Member(id, name));
        System.out.println("Member created successfully!");
    }
    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }
    static void issueBook() {
        System.out.print("Enter Member ID: ");
        int mid = sc.nextInt();

        Member member = findMember(mid);
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        if (member.getIssuedBook() != null) {
            System.out.println("Member already has a book!");
            return;
        }

        System.out.print("Enter Book ID: ");
        int bid = sc.nextInt();

        Book book = findBook(bid);
        if (book == null || book.isIssued()) {
            System.out.println("Book not available!");
            return;
        }

        member.setIssuedBook(book);
        book.setIssued(true);

        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate = issueDate.plusDays(7);

        member.setIssueDate(issueDate);
        member.setDueDate(dueDate);

        System.out.println("Book issued successfully!");
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Due Date: " + dueDate);
    }
    static void returnBook() {
        System.out.print("Enter Member ID: ");
        int mid = sc.nextInt();

        Member member = findMember(mid);
        if (member == null || member.getIssuedBook() == null) {
            System.out.println("No book to return!");
            return;
        }

        LocalDate returnDate = LocalDate.now();

        long lateDays = ChronoUnit.DAYS.between(member.getDueDate(), returnDate);
        int fine = 0;

        if (lateDays > 0) {
            fine = (int) lateDays * 10;
        }

        member.getIssuedBook().setIssued(false);
        member.setIssuedBook(null);

        System.out.println("Book returned successfully!");
        System.out.println("Return Date: " + returnDate);

        if (fine > 0) {
            System.out.println("Late by " + lateDays + " days");
            System.out.println("Fine: ₹" + fine);
        } else {
            System.out.println("No Fine!");
        }
    }
    static void showBooks() {
        for (Book b : books) {
            System.out.println("ID: " + b.getBookId() +
                    ", Title: " + b.getTitle() +
                    ", Author: " + b.getAuthor() +
                    ", Status: " + (b.isIssued() ? "Issued" : "Available"));
        }
    }
    static void removeBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        books.removeIf(b -> b.getBookId() == id);
        System.out.println("Book removed!");
    }
    static void updateBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Book book = findBook(id);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        System.out.print("Enter New Title: ");
        book.setTitle(sc.nextLine());

        System.out.print("Enter New Author: ");
        book.setAuthor(sc.nextLine());

        System.out.println("Book updated!");
    }

    static void removeMember() {
        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();

        members.removeIf(m -> m.getMemberId() == id);
        System.out.println("Member removed!");
    }

    static Book findBook(int id) {
        for (Book b : books) {
            if (b.getBookId() == id) return b;
        }
        return null;
    }

    static Member findMember(int id) {
        for (Member m : members) {
            if (m.getMemberId() == id) return m;
        }
        return null;
    }
}
