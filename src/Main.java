import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    // One Scanner for the whole program, so every method can read user input.
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();

            String choice;
            try {
                choice = scanner.nextLine().trim();
                // Stop if there is no more input (for example, the user pressed Ctrl+D).
                // Now prevents the program from crashing.
            } catch (NoSuchElementException e) {
                break;
            }

            switch (choice) {
                case "1" -> handleAdd();
                case "2" -> handleView();
                case "3" -> handleEdit();
                case "4" -> handleDelete();
                case "5" -> running = false;
                default -> System.out.println("What's brewing? (1 - 5)");

            }
        }

        System.out.println("S-oolong!");
        // This is a pun on "So Long!". Oolong is a 
        // type of tea similar to black tea. Black tea
        // is ~100% oxidized but oolong is partially
        // so (anywhere from 8% to 85%, roughly).
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Welcome to the par-tea! How've you bean?");
        // Ideally this doesn't need an explanation, but this 
        // is a pun on "party" and "coffee bean".
        System.out.println("1. Add an entry");
        System.out.println("2. View all entries");
        System.out.println("3. Edit an entry");
        System.out.println("4. Delete an entry");
        System.out.println("5. Quit");
        System.out.print("Choose an option: ");
    }

    private static void handleAdd() {
        System.out.println("Add TBD!");
    }

    private static void handleView() {
        System.out.println("View TBD!");
    }

    private static void handleEdit() {
        System.out.println("Edit TBD!");
    }

    private static void handleDelete() {
        System.out.println("Delete TBD!");
    }
}
