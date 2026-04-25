package lms;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static Library library = new Library();
    private static Scanner scanner  = new Scanner(System.in);

    public static void main(String[] args) {
        printBanner();
        System.out.println("  Loading data from files...\n");
        library.loadData();
        System.out.println();

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("  Enter choice: ");
            switch (choice) {
                case 1: bookMenu();   break;
                case 2: memberMenu(); break;
                case 3: borrowMenu(); break;
                case 4:
                    library.runPeriodicEvaluation();
                    pauseForEnter();
                    break;
                case 5:
                    library.saveData();
                    System.out.println("\n  Goodbye! Thank you for using the Library Management System.\n");
                    running = false;
                    break;
                default:
                    System.out.println("  [ERROR] Invalid option. Enter a number between 1 and 5.\n");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("+==========================================+");
        System.out.println("|      LIBRARY MANAGEMENT SYSTEM           |");
        System.out.println("+==========================================+");
        System.out.println("|  1. Manage Books                         |");
        System.out.println("|  2. Manage Members                       |");
        System.out.println("|  3. Borrow / Return Books                |");
        System.out.println("|  4. Run Periodic Evaluation              |");
        System.out.println("|  5. Save and Exit                        |");
        System.out.println("+==========================================+");
    }

    private static void bookMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n  -- BOOK MANAGEMENT ----------------------");
            System.out.println("  1. Add Book");
            System.out.println("  2. View Book by ID");
            System.out.println("  3. Search Books by Title");
            System.out.println("  4. Update Book");
            System.out.println("  5. Delete Book");
            System.out.println("  6. List All Books");
            System.out.println("  0. Back to Main Menu");
            System.out.println("  -----------------------------------------");

            int choice = readInt("  Enter choice: ");
            switch (choice) {
                case 1: addBook();      break;
                case 2: viewBookById(); break;
                case 3: searchBooks();  break;
                case 4: updateBook();   break;
                case 5: deleteBook();   break;
                case 6: library.listAllBooks(); pauseForEnter(); break;
                case 0: back = true;    break;
                default: System.out.println("  [ERROR] Invalid option.\n");
            }
        }
    }

    private static void addBook() {
        System.out.println("\n  -- Add New Book --");
        String id     = readString("  Book ID    : ");
        String title  = readString("  Title      : ");
        String author = readString("  Author     : ");
        try {
            library.addBook(id, title, author);
        } catch (IllegalArgumentException e) {
            System.out.println("  [ERROR] " + e.getMessage());
        }
        pauseForEnter();
    }

    private static void viewBookById() {
        System.out.println("\n  -- View Book by ID --");
        String id = readString("  Enter Book ID: ");
        Book b = library.findBookById(id);
        if (b != null) System.out.println("\n" + b.getInfo());
        else System.out.println("  [ERROR] Book ID '" + id + "' not found.");
        pauseForEnter();
    }

    private static void searchBooks() {
        System.out.println("\n  -- Search Books by Title --");
        String keyword = readString("  Enter keyword: ");
        ArrayList<Book> results = library.findBooksByTitle(keyword);
        if (results.isEmpty()) {
            System.out.println("  No books matched '" + keyword + "'.");
        } else {
            System.out.println("\n  Found " + results.size() + " result(s):");
            for (Book b : results) System.out.println(b.getInfo());
        }
        pauseForEnter();
    }

    private static void updateBook() {
        System.out.println("\n  -- Update Book --");
        String id = readString("  Enter Book ID to update: ");
        System.out.println("  (Press Enter to keep the existing value)");
        String newTitle  = readString("  New Title  : ");
        String newAuthor = readString("  New Author : ");
        try {
            library.updateBook(id, newTitle, newAuthor);
        } catch (IllegalArgumentException e) {
            System.out.println("  [ERROR] " + e.getMessage());
        }
        pauseForEnter();
    }

    private static void deleteBook() {
        System.out.println("\n  -- Delete Book --");
        String id = readString("  Enter Book ID to delete: ");
        System.out.print("  Are you sure? (yes/no): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("yes")) library.deleteBook(id);
        else System.out.println("  Delete cancelled.");
        pauseForEnter();
    }

    private static void memberMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n  -- MEMBER MANAGEMENT --------------------");
            System.out.println("  1. Add Member");
            System.out.println("  2. View Member by ID");
            System.out.println("  3. Search Members by Name");
            System.out.println("  4. Update Member");
            System.out.println("  5. Delete Member");
            System.out.println("  6. List All Members");
            System.out.println("  0. Back to Main Menu");
            System.out.println("  -----------------------------------------");

            int choice = readInt("  Enter choice: ");
            switch (choice) {
                case 1: addMember();      break;
                case 2: viewMemberById(); break;
                case 3: searchMembers();  break;
                case 4: updateMember();   break;
                case 5: deleteMember();   break;
                case 6: library.listAllMembers(); pauseForEnter(); break;
                case 0: back = true;      break;
                default: System.out.println("  [ERROR] Invalid option.\n");
            }
        }
    }

    private static void addMember() {
        System.out.println("\n  -- Add New Member --");
        String id    = readString("  Member ID : ");
        String name  = readString("  Full Name : ");
        String email = readString("  Email     : ");
        try {
            library.addMember(id, name, email);
        } catch (IllegalArgumentException e) {
            System.out.println("  [ERROR] " + e.getMessage());
        }
        pauseForEnter();
    }

    private static void viewMemberById() {
        System.out.println("\n  -- View Member by ID --");
        String id = readString("  Enter Member ID: ");
        Member m = library.findMemberById(id);
        if (m != null) System.out.println("\n" + m.getInfo());
        else System.out.println("  [ERROR] Member ID '" + id + "' not found.");
        pauseForEnter();
    }

    private static void searchMembers() {
        System.out.println("\n  -- Search Members by Name --");
        String keyword = readString("  Enter keyword: ");
        ArrayList<Member> results = library.findMembersByName(keyword);
        if (results.isEmpty()) {
            System.out.println("  No members matched '" + keyword + "'.");
        } else {
            System.out.println("\n  Found " + results.size() + " result(s):");
            for (Member m : results) System.out.println(m.getInfo());
        }
        pauseForEnter();
    }

    private static void updateMember() {
        System.out.println("\n  -- Update Member --");
        String id = readString("  Enter Member ID to update: ");
        System.out.println("  (Press Enter to keep the existing value)");
        String newName  = readString("  New Name  : ");
        String newEmail = readString("  New Email : ");
        try {
            library.updateMember(id, newName, newEmail);
        } catch (IllegalArgumentException e) {
            System.out.println("  [ERROR] " + e.getMessage());
        }
        pauseForEnter();
    }

    private static void deleteMember() {
        System.out.println("\n  -- Delete Member --");
        String id = readString("  Enter Member ID to delete: ");
        System.out.print("  Are you sure? (yes/no): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("yes")) library.deleteMember(id);
        else System.out.println("  Delete cancelled.");
        pauseForEnter();
    }

    private static void borrowMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n  -- BORROW / RETURN ----------------------");
            System.out.println("  1. Borrow a Book");
            System.out.println("  2. Return a Book");
            System.out.println("  0. Back to Main Menu");
            System.out.println("  -----------------------------------------");

            int choice = readInt("  Enter choice: ");
            switch (choice) {
                case 1:
                    String mId1 = readString("  Member ID : ");
                    String bId1 = readString("  Book ID   : ");
                    library.borrowBook(mId1, bId1);
                    pauseForEnter();
                    break;
                case 2:
                    String mId2 = readString("  Member ID : ");
                    String bId2 = readString("  Book ID   : ");
                    library.returnBook(mId2, bId2);
                    pauseForEnter();
                    break;
                case 0: back = true; break;
                default: System.out.println("  [ERROR] Invalid option.\n");
            }
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("  [ERROR] Please enter a valid number.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static void pauseForEnter() {
        System.out.print("\n  Press Enter to continue...");
        scanner.nextLine();
        System.out.println();
    }

    private static void printBanner() {
        System.out.println();
        System.out.println("  +============================================+");
        System.out.println("  |      LIBRARY MANAGEMENT SYSTEM v1.0        |");
        System.out.println("  |      ICT711 - Group Project                 |");
        System.out.println("  |      King's Own Institute                   |");
        System.out.println("  +--------------------------------------------+");
        System.out.println("  |  Group Members:                             |");
        System.out.println("  |    Bikash Sapkota   | Aayush Bastola        |");
        System.out.println("  |    Arbin Hossain Safin | Pradip Paudel      |");
        System.out.println("  +============================================+");
        System.out.println();
    }
}