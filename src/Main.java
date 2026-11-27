import java.util.Scanner;

public class Main {

    // One Scanner for the whole program, so every method can read user input.
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();

            // Stop if there is no more input (for example, the user pressed Ctrl+D).
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleAdd();
                case "2" -> handleView();
                case "3" -> handleEdit();
                case "4" -> handleDelete();
                case "5" -> running = false;
                default -> System.out.println("Please type a number from 1 to 5.");
            }
        }

        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== Tea & Coffee Library ===");
        System.out.println("1. Add an entry");
        System.out.println("2. View all entries");
        System.out.println("3. Edit an entry");
        System.out.println("4. Delete an entry");
        System.out.println("5. Quit");
        System.out.print("Choose an option: ");
    }

    private static void handleAdd() {
        System.out.println("Add is not built yet.");
    }

    private static void handleView() {
        System.out.println("View is not built yet.");
    }

    private static void handleEdit() {
        System.out.println("Edit is not built yet.");
    }

    private static void handleDelete() {
        System.out.println("Delete is not built yet.");
    }
}
