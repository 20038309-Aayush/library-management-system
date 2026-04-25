package lms;

import java.util.ArrayList;
import java.util.Iterator;
import java.io.*;

public class Library {

    private ArrayList<Book>   books;
    private ArrayList<Member> members;

    private static final String BOOKS_FILE   = "books.csv";
    private static final String MEMBERS_FILE = "members.csv";

    public Library() {
        books   = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void loadData() {
        loadBooks();
        loadMembers();
    }

    private void loadBooks() {
        try (BufferedReader br = new BufferedReader(new FileReader(BOOKS_FILE))) {
            String line;
            int lineNum = 0;
            while ((line = br.readLine()) != null) {
                lineNum++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                try {
                    books.add(Book.fromCsv(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("  [WARN] Skipping bad book at line " + lineNum + ": " + e.getMessage());
                }
            }
            System.out.println("  Loaded " + books.size() + " book(s) from " + BOOKS_FILE);
        } catch (FileNotFoundException e) {
            System.out.println("  [INFO] " + BOOKS_FILE + " not found. Starting with empty list.");
        } catch (IOException e) {
            System.out.println("  [ERROR] Could not read " + BOOKS_FILE + ": " + e.getMessage());
        }
    }

    private void loadMembers() {
        try (BufferedReader br = new BufferedReader(new FileReader(MEMBERS_FILE))) {
            String line;
            int lineNum = 0;
            while ((line = br.readLine()) != null) {
                lineNum++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                try {
                    members.add(Member.fromCsv(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("  [WARN] Skipping bad member at line " + lineNum + ": " + e.getMessage());
                }
            }
            System.out.println("  Loaded " + members.size() + " member(s) from " + MEMBERS_FILE);
        } catch (FileNotFoundException e) {
            System.out.println("  [INFO] " + MEMBERS_FILE + " not found. Starting with empty list.");
        } catch (IOException e) {
            System.out.println("  [ERROR] Could not read " + MEMBERS_FILE + ": " + e.getMessage());
        }
    }

    public void saveData() {
        saveBooks();
        saveMembers();
        System.out.println("  Data saved successfully.");
    }

    private void saveBooks() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKS_FILE))) {
            for (Book b : books) {
                bw.write(b.toCsv());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("  [ERROR] Could not save " + BOOKS_FILE + ": " + e.getMessage());
        }
    }

    private void saveMembers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member m : members) {
                bw.write(m.toCsv());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("  [ERROR] Could not save " + MEMBERS_FILE + ": " + e.getMessage());
        }
    }

    public boolean addBook(String id, String title, String author) {
        if (findBookById(id) != null) {
            System.out.println("  [ERROR] A book with ID '" + id + "' already exists.");
            return false;
        }
        books.add(new Book(id, title, author));
        System.out.println("  Book added: " + title);
        return true;
    }

    public Book findBookById(String id) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    public ArrayList<Book> findBooksByTitle(String keyword) {
        ArrayList<Book> results = new ArrayList<>();
        for (Book b : books) {
            if (b.getName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }

    public boolean updateBook(String id, String newTitle, String newAuthor) {
        Book b = findBookById(id);
        if (b == null) {
            System.out.println("  [ERROR] Book ID '" + id + "' not found.");
            return false;
        }
        if (!newTitle.isEmpty())  b.setName(newTitle);
        if (!newAuthor.isEmpty()) b.setAuthor(newAuthor);
        System.out.println("  Book updated successfully.");
        return true;
    }

    public boolean deleteBook(String id) {
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equalsIgnoreCase(id)) {
                it.remove();
                System.out.println("  Book ID '" + id + "' deleted.");
                return true;
            }
        }
        System.out.println("  [ERROR] Book ID '" + id + "' not found.");
        return false;
    }

    public void listAllBooks() {
        if (books.isEmpty()) { System.out.println("  No books in the system."); return; }
        System.out.println("\n  -- All Books (" + books.size() + ") --");
        for (Book b : books) System.out.println(b.getInfo());
    }

    public boolean addMember(String id, String name, String email) {
        if (findMemberById(id) != null) {
            System.out.println("  [ERROR] A member with ID '" + id + "' already exists.");
            return false;
        }
        members.add(new Member(id, name, email));
        System.out.println("  Member added: " + name);
        return true;
    }

    public Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getId().equalsIgnoreCase(id)) return m;
        }
        return null;
    }

    public ArrayList<Member> findMembersByName(String keyword) {
        ArrayList<Member> results = new ArrayList<>();
        for (Member m : members) {
            if (m.getName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(m);
            }
        }
        return results;
    }

    public boolean updateMember(String id, String newName, String newEmail) {
        Member m = findMemberById(id);
        if (m == null) {
            System.out.println("  [ERROR] Member ID '" + id + "' not found.");
            return false;
        }
        if (!newName.isEmpty())  m.setName(newName);
        if (!newEmail.isEmpty()) m.setEmail(newEmail);
        System.out.println("  Member updated successfully.");
        return true;
    }

    public boolean deleteMember(String id) {
        Iterator<Member> it = members.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equalsIgnoreCase(id)) {
                it.remove();
                System.out.println("  Member ID '" + id + "' deleted.");
                return true;
            }
        }
        System.out.println("  [ERROR] Member ID '" + id + "' not found.");
        return false;
    }

    public void listAllMembers() {
        if (members.isEmpty()) { System.out.println("  No members in the system."); return; }
        System.out.println("\n  -- All Members (" + members.size() + ") --");
        for (Member m : members) System.out.println(m.getInfo());
    }

    public boolean borrowBook(String memberId, String bookId) {
        Member m = findMemberById(memberId);
        Book   b = findBookById(bookId);

        if (m == null) { System.out.println("  [ERROR] Member not found."); return false; }
        if (b == null) { System.out.println("  [ERROR] Book not found.");   return false; }

        if (m.hasOverdue()) {
            System.out.println("  [ERROR] " + m.getName() + " has overdue items. Return all books before borrowing again.");
            return false;
        }
        if (!b.isAvailable()) {
            System.out.println("  [ERROR] '" + b.getName() + "' is currently borrowed by another member.");
            return false;
        }
        if (!m.borrowBook(bookId)) {
            System.out.println("  [ERROR] " + m.getName() + " has reached their borrow limit of " + m.getBorrowLimit() + " book(s).");
            return false;
        }

        b.setAvailable(false);
        System.out.println("  '" + b.getName() + "' borrowed by " + m.getName()
            + ". (" + m.getBorrowedBookIds().size() + "/" + m.getBorrowLimit() + " books used)");
        return true;
    }

    public boolean returnBook(String memberId, String bookId) {
        Member m = findMemberById(memberId);
        Book   b = findBookById(bookId);

        if (m == null) { System.out.println("  [ERROR] Member not found."); return false; }
        if (b == null) { System.out.println("  [ERROR] Book not found.");   return false; }

        if (!m.getBorrowedBookIds().contains(bookId)) {
            System.out.println("  [ERROR] " + m.getName() + " has not borrowed book ID '" + bookId + "'.");
            return false;
        }

        m.returnBook(bookId);
        b.setAvailable(true);

        if (m.getBorrowedBookIds().isEmpty() && m.hasOverdue()) {
            m.setHasOverdue(false);
            System.out.println("  All books returned. Overdue flag cleared for " + m.getName() + ".");
        }
        System.out.println("  '" + b.getName() + "' returned by " + m.getName() + ". Thank you!");
        return true;
    }

    public void runPeriodicEvaluation() {
        System.out.println("\n  ====================================================");
        System.out.println("           PERIODIC EVALUATION REPORT");
        System.out.println("  ====================================================");

        int rewardCount = 0, warningCount = 0, penaltyCount = 0;

        for (Member m : members) {
            int borrowed = m.getBorrowedBookIds().size();
            System.out.println("\n  Member  : " + m.getName() + " (ID: " + m.getId() + ")");
            System.out.println("  Borrowed: " + borrowed + " book(s)  |  Limit: " + m.getBorrowLimit());

            if (borrowed == 0) {
                m.applyReward();
                System.out.println("  Status  : GOOD STANDING");
                System.out.println("  Action  : REWARD APPLIED - limit raised to "
                    + m.getBorrowLimit() + " | Trusted Member status granted.");
                rewardCount++;
            } else if (borrowed <= 2) {
                System.out.println("  Status  : ACTIVE BORROWER");
                System.out.println("  Action  : Reminder sent - please return books on time.");
                warningCount++;
            } else {
                m.applyPenalty();
                System.out.println("  Status  : OVERDUE WARNING");
                System.out.println("  Action  : PENALTY APPLIED - borrowing suspended | Trusted status revoked.");
                penaltyCount++;
            }
        }

        System.out.println("\n  ----------------------------------------------------");
        System.out.printf("  Summary: %d reward(s) | %d reminder(s) | %d penalty/penalties.%n",
            rewardCount, warningCount, penaltyCount);
        System.out.println("  Note: Changes saved when you exit.");
        System.out.println("  ====================================================\n");
    }
}