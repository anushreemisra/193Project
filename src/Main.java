import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    // One Scanner for the whole program, so every method can read user input.
    private static Scanner scanner = new Scanner(System.in);

    // All of the user's entries are kept in memory while the program runs.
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
                    case "5" -> handleSearch();
                    case "6" -> running = false;
                    default -> System.out.println("What's brewing? (1 - 6)");
                }
            } catch (NoSuchElementException e) {
                // Stop if there is no more input (for example, the user pressed Ctrl+D).
                // The switch is inside the try too, so running out of input
                // in the middle of adding an entry is also handled here.
                break;
            }
        }

        System.out.println("S-oolong!");
        // Above: A pun on Oolong tea.
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Welcome to the par-tea! How've you bean?");
        System.out.println("1. Add an entry");
        System.out.println("2. View all entries");
        System.out.println("3. Edit an entry");
        System.out.println("4. Delete an entry");
        System.out.println("5. Search entries");
        System.out.println("6. Quit");
        System.out.print("Choose an option: ");
    }

    private static void handleAdd() {
        DrinkEntry entry = readEntryDetails();
        entries.add(entry);
        LibraryStorage.save(entries);
        System.out.println("Added " + entry.getDrinkName() + "!");

        switch (entry.getRating()) {
            case 5 -> System.out.println("New fave...?!");
            case 4 -> System.out.println("Sounds good!");
            case 3 -> System.out.println("We've seen worse.");
            case 2 -> System.out.println("Nothing special there.");
            case 1 -> System.out.println("Never again.");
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

    private static void handleSearch() {
        String keyword = readLine("Search for: ");

        // Every piece of text "contains" the empty string, so a blank search
        // would match everything. I reask for a real word.
        while (keyword.isEmpty()) {
            System.out.println("Search cannot be blank.");
            keyword = readLine("Search for: ");
        }

        boolean foundAny = false;
        for (int i = 0; i < entries.size(); i++) {
            if (entries.get(i).matches(keyword)) {
                // Show index + 1, so user can input the result without
                // extra calculation.
                System.out.println((i + 1) + ". " + entries.get(i));
                foundAny = true;
            }
        }

        if (!foundAny) {
            System.out.println("No entries match \"" + keyword + "\".");
        }
    }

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
                // Not a number, so error message prints
                // before reasking.
            }
            System.out.println("Rate it a whole number from 1 to 5.");
        }
    }

    // handleAdd and handleEdit both ask for fields, so they
    // both call this method.
    private static DrinkEntry readEntryDetails() {
        String name = readLine("Drink name: ");
        String type = readLine("Drink type (coffee or tea): ");
        int rating = readRating();
        String flavor = readLine("Flavor overview: ");
        String review = readLine("Review: ");
        return new DrinkEntry(name, type, rating, flavor, review);
    }

    // For handleEdit, handleDelete, and chooseEntry:
    // Each entry's corresponding number is index + 1.
    // User inputs that number when engaging with methods.

    private static void handleEdit() {
        int index = chooseEntry();
        if (index == -1) {
            return;
        }

        System.out.println("Type the new details for this entry.");
        entries.set(index, readEntryDetails());
        LibraryStorage.save(entries);
        System.out.println("Updated entry " + (index + 1) + ".");
    }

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
            // Not a number, so "no entry" message prints.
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
