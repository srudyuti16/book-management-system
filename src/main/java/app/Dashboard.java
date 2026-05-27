package app;

import dao.BookDAO;
import dao.BookDAOImpl;
import exception.BookException;
import model.Book;

import java.util.List;
import java.util.Scanner;

public class Dashboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAOImpl();

        while (true) {

            System.out.println("""
                    
                    ==============================
                       BOOK MANAGEMENT SYSTEM
                    ==============================
                    1. Add Book
                    2. View Book By ID
                    3. View All Books
                    4. Update Book
                    5. Delete Book
                    6. Exit
                    ==============================
                    Enter Choice:
                    """);

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1 -> {
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        Book book = new Book(id, title, author, price, category);
                        dao.addBook(book);
                    }

                    case 2 -> {
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();

                        Book book = dao.getBookById(id);
                        System.out.println(book);
                    }

                    case 3 -> {
                        List<Book> books = dao.getAllBooks();

                        if (books.isEmpty()) {
                            System.out.println("No Books Available");
                        } else {
                            books.forEach(System.out::println);
                        }
                    }

                    case 4 -> {
                        System.out.print("Enter Book ID to Update: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter New Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter New Price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter New Category: ");
                        String category = sc.nextLine();

                        Book book = new Book(id, title, author, price, category);
                        dao.updateBook(book);
                    }

                    case 5 -> {
                        System.out.print("Enter Book ID to Delete: ");
                        int id = sc.nextInt();

                        dao.deleteBook(id);
                    }

                    case 6 -> {
                        System.out.println("Application Closed");
                        sc.close();
                        System.exit(0);
                    }

                    default -> System.out.println("Invalid Choice");
                }

            } catch (BookException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}