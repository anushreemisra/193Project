import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    // One Scanner for the whole program, so every method can read user input.
    private static Scanner scanner = new Scanner(System.in);

    // All of the user's entries, kept in memory while the program runs.
    // They're loaded from library.json at the start and saved after every change.
    private static ArrayList<DrinkEntry> entries;

    public static void main(String[] args) {
        entries = LibraryStorage.load();
        boolean running = true;

        while (running) {
            printMenu();

            try {
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1" -> handleAdd();
                    case "2" -> handleView();
                    case "3" -> handleEdit();
                    case "4" -> handleDelete();
                    case "5" -> running = false;
                    default -> System.out.println("What's brewing? (1 - 5)");
                }
            } catch (NoSuchElementException e) {
                // Stop if there is no more input (for example, the user pressed Ctrl+D).
                // The switch is inside the try too, so running out of input
                // in the middle of adding an entry is also handled here.
                break;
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
        String name = readLine("Drink name: ");
        String type = readLine("Drink type (coffee or tea): ");
        int rating = readRating();
        String flavor = readLine("Flavor overview: ");
        String review = readLine("Review: ");

        entries.add(new DrinkEntry(name, type, rating, flavor, review));
        LibraryStorage.save(entries);
        System.out.println("Added " + name + "!");
        
        switch (rating) {
            case 5 -> System.out.println("New fave...?!");
            case 4 -> System.out.println("Sounds good!");
            case 3 -> System.out.println("We've seen worse.");
            case 2 -> System.out.println("Nothing special there.");
            case 1 -> System.out.println("Never again.");
            default -> System.out.println("Hmmm...");
            // "Hmmm..." is an impossible easter egg.
        }
    }

    private static void handleView() {
        if (entries.isEmpty()) {
            System.out.println("No entries yet.");
            return;
        }

        for (int i = 0; i < entries.size(); i++) {
            System.out.println((i + 1) + ". " + entries.get(i));
        }
    }

    // Helper method for reading input.
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // Rating must be 1-5, the conventional scale.
    private static int readRating() {
        while (true) {
            String text = readLine("Rating (1-5): ");
            try {
                int rating = Integer.parseInt(text);
                if (rating >= 1 && rating <= 5) {
                    return rating;
                }
            } catch (NumberFormatException e) {
                // Doesn't break due to NaNs.
            }
            System.out.println("Rate it a whole number from 1 to 5.");
        }
    }

    // Number entries starting at 1, so edit and delete ask for a number.
    // Each entry's name in the database is its number.

    private static void handleEdit() {
        int index = chooseEntry();
        if (index == -1) {
            return;
        }

        System.out.println("Type the new details for this entry.");
        String name = readLine("Drink name: ");
        String type = readLine("Drink type (coffee or tea): ");
        int rating = readRating();
        String flavor = readLine("Flavor overview: ");
        String review = readLine("Review: ");

        // Same spot in the list.
        entries.set(index, new DrinkEntry(name, type, rating, flavor, review));
        LibraryStorage.save(entries);
        System.out.println("Updated entry " + (index + 1) + ".");
    }

    // Shows the entries, asks for a number, and returns that entry's position in the list.
    // Returns -1 if there are no entries or the number isn't valid.
    private static int chooseEntry() {
        if (entries.isEmpty()) {
            System.out.println("No entries yet.");
            return -1;
        }

        handleView();
        String text = readLine("Entry number: ");
        try {
            int number = Integer.parseInt(text);
            if (number >= 1 && number <= entries.size()) {
                return number - 1;
            }
        } catch (NumberFormatException e) {
        }
        System.out.println("There's no entry with that number.");
        return -1;
    }

    private static void handleDelete() {
        int index = chooseEntry();
        if (index == -1) {
            return;
        }

        // Deleting can't be undone, so ask user to confirm first.
        String answer = readLine("Delete entry " + (index + 1) + "? (y/n): ");
        if (answer.equalsIgnoreCase("y")) {
            entries.remove(index);
            LibraryStorage.save(entries);
            System.out.println("Deleted entry " + (index + 1) + ".");
        } else {
            System.out.println("Nothing was deleted.");
        }
    }
}
