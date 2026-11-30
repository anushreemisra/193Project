# GLUG: Tea & Coffee Library

A command-line "Beli" for tea and coffee: log the drinks you try, rate them, and keep a personal library that you can keep coming back to.

## The Problem
I'm going to make a CLI Beli for tea and coffee. This is an untargeted demographic within the restaurant industry since tea and coffee enthusiasts don't have any dedicated services for them but make up 100% of the repeat customer demographic for cafes and tea houses all over the world.

## How It Works
When the program starts, it loads your saved entries from `library.json` (or starts with an empty library on the first run). It then shows a numbered menu:

1. **Add** asks for the drink name, type "(coffee or tea)" but another type may be entered, rating (1-5), flavor overview, and review.
2. **View** lists every entry with a corresponding number.
3. **Edit** asks for the entry's number, then for its new details; entry with the given number is replaced.
4. **Delete** asks for an entry's number and a y/n confirmation before permanent deletion.
5. **Search** asks for a keyword and lists all entries that contain it anywhere.
6. **Quit** exits.

After every add, edit, or delete, the whole library is written back to `library.json`, so nothing is lost if the program is closed early. Bad input (letters for a rating, an entry number that doesn't exist, input ending early) never crashes the program. It returns to the menu. For incorrect inputs, it shows a message.

The code is split into three classes:
- `Main.java`: the menu loop, reading user input, and add/view/edit/delete/search
- `DrinkEntry.java`: one drink entry and its five fields
- `LibraryStorage.java`: loads and saves the library as JSON using Gson

### System Diagram
![System design](UpdatedSystemDesign.png)

The final code follows this diagram. 
Differences from original diagram:
1. Entries are not saved after viewing.
2. After adding/editing, changes are saved to JSON before going back to the options menu.
3. The "later" feature is now added ("search for": scheduled feature.)

## Tech Stack
- **Language:** Java 25
- **Libraries:** Gson 2.14 (included in `lib/gson.jar`) for converting `DrinkEntry`s to and from JSON; Java's `Scanner`, `ArrayList`, and `java.nio.file.Files`
- **External tools:** Make (builds a runnable jar with Gson bundled inside), Docker (optional, runs the app in a container), Git/GitHub
- **Data storage:** a local JSON file, `library.json`, created in same folder as the program

## Setup and Running

### 1. Install the requirements
- **Java 25 JDK.** Check with `java -version`. If it's missing, install it from [adoptium.net](https://adoptium.net).
- **Make.** Already installed on macOS and Linux. Check with `make --version`.
- **Docker** (optional), only for Option C below.

Gson is already in the repo.

### 2. Clone the repo
```bash
git clone https://github.com/anushreemisra/193Project.git
cd 193Project
```

### 3. Run it (pick one option)

**Option A: Make (recommended)**
```bash
make run
```
This compiles the code, packages it into `DrinkLibrary.jar`, and starts the app. Use `make` to build without running. `make clean` will delete everything that was built.

**Option B: Without Make**
```bash
javac -cp lib/gson.jar -d out src/*.java
java -cp out:lib/gson.jar Main
```

**Option C: Docker**
```bash
make
docker build -t drink-library .
docker run -it -v drink-library-data:/data drink-library
```
`-it` connects your keyboard to the app. `-v drink-library-data:/data` keeps `library.json` in a Docker volume, so your library is still there the next time you run the container.

### Example: input and output
Adding a drink (typed input follows each prompt):
```
Welcome to the par-tea! How've you bean?
1. Add an entry
2. View all entries
3. Edit an entry
4. Delete an entry
5. Search entries
6. Quit
Choose an option: 1
Drink name: Oat Latte
Drink type (coffee or tea): coffee
Rating (1-5): 4
Flavor overview: nutty, sweet
Review: Great with breakfast
Added Oat Latte!
Sounds good!
```

Viewing the library:
```
Choose an option: 2
1. Oat Latte (coffee) - 4/5
   Flavor: nutty, sweet
   Review: Great with breakfast
```

Searching the library (checks the name, type, flavor, or review, ignoring case, for a given keyword/phrase):
```
Choose an option: 5
Search for: NUTTY
1. Oat Latte (coffee) - 4/5
   Flavor: nutty, sweet
   Review: Great with breakfast

Choose an option: 5
Search for: matcha
No entries match "matcha".
```

Invalid input is handled without crashing:
```
Choose an option: 9
What's brewing? (1 - 6)
...
Rating (1-5): great
Rate it a whole number from 1 to 5.
Rating (1-5): 5
```

Structure for saving information in `library.json`:
```json
[
  {
    "drinkName": "Oat Latte",
    "drinkType": "coffee",
    "rating": 4,
    "flavorOverview": "nutty, sweet",
    "review": "Great with breakfast"
  }
]
```

## Roadmap

### Done
- [x] Set up Git repo, Eisenhower Matrix, system design, and milestone chunks
- [x] Command-line menu loop with add, view, edit, delete, and quit options
- [x] `DrinkEntry` class with drink name, drink type, rating, flavor overview, and review
- [x] Add and view entries
- [x] Edit an entry by number
- [x] Delete an entry by number, with confirmation
- [x] Save and load the library as JSON with Gson
- [x] Makefile to build a runnable jar with Gson bundled
- [x] Dockerfile to run the app in a container
- [x] Input handling: invalid ratings, invalid entry numbers, and input ending early
- [x] README with setup instructions
- [x] **Schedule:** Let users search for entries using keywords

### Next (from the Eisenhower Matrix "Schedule" quadrant)
- [ ] Add data visualization to show progress and ratings over time
- [ ] Develop personalized recommendations based on added entries
- [ ] Add a map showing tried places, or places of origin for coffee beans or tea leaves tried
- [ ] Press Enter to keep a field's old value while editing

## Design Decisions
- **One `DrinkEntry` class with a `drinkType` field** instead of separate coffee and tea classes, since both would record the same details.
- **Every input is read with `nextLine()`** and converted only when a number is needed (rating and entry numbers). This avoids `nextInt()` leftover-newline bug from the scanner buffer and keeps invalid input easy to handle.
- **The library is saved after every change**, not only on quit, matching the system diagram.
- **Gson is bundled into the jar by the Makefile**, so the finished program is a single file that runs anywhere with Java.
- **No Kubernetes.** Since this app is one person at a terminal with one local file, replicas and load balancing using Kubernetes wouldn't add anything.
- **Search checks every text field and ignores case**, so searching "nutty" finds a drink whether the word is in its flavor or its review. A blank search is rejected and the user is reasked until a valid search term is entered so that user does not have to reselect from menu.
- **Search results keep the same numbers as View**, so a result can be edited or deleted right away by its number and the user does not get confused between indexes and entry numbers.
- **Add and edit share one `readEntryDetails()` method**, since both ask the same five field questions. This is related to a known limitation listed below.

## Known Limitations
- Editing an entry asks for all five fields again, even ones that aren't changing. If someone wants to change just one aspect of the entry they have to retype everything else.
- If `library.json` is damaged, the app starts with an empty library, and the next save overwrites the damaged file.
- If/when the library grows to many entries, looking for an entry by number would require a lot of scrolling in the terminal. Keyword search does help narrow it down.
- Keyword search can not handle any typos. Partial searches like "nut" when searching for "nutty" work, but for searching through human-typed data, typo handling should be added later.


## Demo
Video walkthrough[https://youtu.be/LW50n5OgJCk]
