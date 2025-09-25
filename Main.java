import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        // Add some default books
        library.addBook(new Book("Java Basics", "James Gosling"));
        library.addBook(new Book("Python Guide", "Guido van Rossum"));
        library.addBook(new Book("C++ Programming", "Bjarne Stroustrup"));

        // Take user input for name
        System.out.print("Enter your name: ");
        User user = new User(sc.nextLine());

        int choice;
        do {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Show Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("\n📚 Available Books:");
                    library.showBooks();
                    break;

                case 2:
                    System.out.print("Enter book title to issue: ");
                    String issueTitle = sc.nextLine();
                    library.issueBook(issueTitle, user);
                    break;

                case 3:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    library.returnBook(returnTitle, user);
                    break;

                case 4:
                    System.out.println("Goodbye " + user.getName() + "! 👋");
                    break;

                default:
                    System.out.println("Invalid choice, try again!");
            }

        } while (choice != 4);

        sc.close();
    }
}
