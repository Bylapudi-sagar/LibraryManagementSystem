package elevateLabs_task3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        User user = null; // Declare outside for access in summary
        int userId = 0;   // Store for summary

        try {
            //  Add books from user input
            System.out.print("How many books do you want to add? ");
            int bookCount = sc.nextInt();
            sc.nextLine(); // clear newline

            for (int i = 0; i < bookCount; i++) {
                System.out.println("\nEnter details for Book " + (i + 1));
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Book Title: ");
                String title = sc.nextLine();

                System.out.print("Enter Book Author: ");
                String author = sc.nextLine();

                library.addBook(new Book(id, title, author));
            }

            //  User info
            System.out.print("\nEnter your user ID: ");
            userId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            user = new User(userId, name);

            //  Issue books
            while (true) {
                System.out.print("Enter Book ID to issue (or 0 to stop): ");
                int issueId = sc.nextInt();

                if (issueId == 0) break;

                library.issueBook(issueId, user);
            }

            //  Return books
            while (true) {
                System.out.print("Enter Book ID to return (or 0 to stop): ");
                int returnId = sc.nextInt();

                if (returnId == 0) break;

                library.returnBook(returnId, user);
            }

        } catch (InputMismatchException ime) {
            System.out.println(" Invalid input. Please enter correct data.");
        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
        } finally {
            sc.close();
        }

        //  Transaction Summary
        if (user != null) {
            System.out.println("\n Transaction Summary for " + user.getName() + " (User ID: " + userId + ")");

            if (!user.getIssuedBooks().isEmpty()) {
                System.out.println(" Books still issued to you:");
                for (Book book : user.getIssuedBooks()) {
                    System.out.println(" - " + book.getTitle() + " by " + book.getAuthor());
                }
                System.out.println("\n Please return the above books on time to avoid penalties.");
            } else {
                System.out.println(" All books have been returned. Thank you!");
            }

            System.out.println("\n Thank you for using our Library Management System.");
        }
    }
}
