import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;

public class LibraryStorage {

    // The file the library is saved in, inside the folder the program is run from.
    private static final Path FILE = Path.of("library.json");

    // Pretty printing makes sure that file is easy to read.
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    // Reads the saved entries from library.json.
    // Returns an empty list if there is no file yet or it can't be read.
    public static ArrayList<DrinkEntry> load() {
        if (!Files.exists(FILE)) {
            return new ArrayList<>();
        }

        try {
            String json = Files.readString(FILE);
            DrinkEntry[] saved = gson.fromJson(json, DrinkEntry[].class);

            if (saved == null) {
                return new ArrayList<>();
            }
            return new ArrayList<>(Arrays.asList(saved));
        } catch (IOException | JsonSyntaxException e) {
            System.out.println("Couldn't read library.json, so starting with an empty library.");
            return new ArrayList<>();
        }
    }

    // Writes every entry to library.json, replacing what was there before.
    public static void save(ArrayList<DrinkEntry> entries) {
        try {
            Files.writeString(FILE, gson.toJson(entries));
        } catch (IOException e) {
            System.out.println("Couldn't save to library.json: " + e.getMessage());
        }
    }
}
