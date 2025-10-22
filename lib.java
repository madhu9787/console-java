   import java.util.Scanner;
    class Book {
        int id;
        String title, author;
        boolean isBorrowed;
        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.isBorrowed = false;
        }
    
        void display() {
            System.out.println("ID: " + id + " | Title: " + title + " | Author: " + author +
                    " | Status: " + (isBorrowed ? "Borrowed" : "Available"));
        }
    }
    
    public class LibraryManagement {
        static Book[] books = new Book[100];
        static int count = 0;
        static Scanner sc = new Scanner(System.in);
    
        static void addBook() {
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();
            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();
    
            books[count++] = new Book(id, title, author);
            System.out.println("Book added successfully!\n");
        }
    
        static void displayBooks() {
            if (count == 0) {
                System.out.println("No books available.");
                return;
            }
            System.out.println("\nLibrary Books:");
            for (int i = 0; i < count; i++) {
                books[i].display();
            }
        }
    
        static void searchBook() {
            System.out.print("Enter Book ID to Search: ");
            int id = sc.nextInt();
            for (int i = 0; i < count; i++) {
                if (books[i].id == id) {
                    System.out.println("\nBook Found:");
                    books[i].display();
                    return;
                }
            }
            System.out.println("Book not found.\n");
        }
    
        static void borrowBook() {
            System.out.print("Enter Book ID to Borrow: ");
            int id = sc.nextInt();
            for (int i = 0; i < count; i++) {
                if (books[i].id == id) {
                    if (!books[i].isBorrowed) {
                        books[i].isBorrowed = true;
                        System.out.println("Book borrowed successfully!\n");
                    } else {
                        System.out.println("Book is already borrowed.\n");
                    }
                    return;
                }
            }
            System.out.println("Book not found.\n");
        }
    
        static void returnBook() {
            System.out.print("Enter Book ID to Return: ");
            int id = sc.nextInt();
            for (int i = 0; i < count; i++) {
                if (books[i].id == id) {
                    if (books[i].isBorrowed) {
                        books[i].isBorrowed = false;
                        System.out.println("Book returned successfully!\n");
                    } else {
                        System.out.println("Book was not borrowed.\n");
                    }
                    return;
                }
            }
            System.out.println("Book not found.\n");
        }
    
        static void deleteBook() {
            System.out.print("Enter Book ID to Delete: ");
            int id = sc.nextInt();
            for (int i = 0; i < count; i++) {
                if (books[i].id == id) {
                    for (int j = i; j < count - 1; j++) {
                        books[j] = books[j + 1];
                    }
                    count--;
                    System.out.println("Book deleted successfully!\n");
                    return;
                }
            }
            System.out.println("Book not found.\n");
        }
    
        public static void main(String[] args) {
            while (true) {
                System.out.println("\nLibrary Management System:");
                System.out.println("1. Add Book\n2. Display All Books\n3. Search Book\n4. Borrow Book");
                System.out.println("5. Return Book\n6. Delete Book\n7. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
    
                switch (choice) {
                    case 1 -> addBook();
                    case 2 -> displayBooks();
                    case 3 -> searchBook();
                    case 4 -> borrowBook();
                    case 5 -> returnBook();
                    case 6 -> deleteBook();
                    case 7 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            }
        }
    }
    

