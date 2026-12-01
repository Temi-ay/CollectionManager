package collect;

import java.io.File;
import java.util.ArrayList;
import java.io.IOException;
import java.util.Scanner;

public class Collect {

    private static Scanner scanner = new Scanner(System.in);
    private static CollectionManager manager;

    public static void main(String[] args) {
        System.out.println("Welcome to the Collection Manager!");

        boolean programRunning = true;
        while (programRunning) {
            boolean opened = chooseCollection();
            if (opened) {
                runCollectionMenu();
            } else {
                programRunning = false;
            }
        }
        System.out.println("Goodbye!");
    }

    private static boolean chooseCollection() {
        System.out.println();
        System.out.println("===== MAIN MENU =====");
        System.out.println("Which collection do you want to manage?");
        System.out.println("1. Book");
        System.out.println("2. Film");
        System.out.println("3. Game");
        System.out.println("0. Exit program");
        int choice = readInt("Choose an option: ", 0, 3);

        if (choice == 0) {
            return false;
        }

        String type;
        if (choice == 1) {
            type = "Book";
        } else if (choice == 2) {
            type = "Film";
        } else {
            type = "Game";
        }
        manager = new CollectionManager(type);

        File file = new File(manager.getSaveFile());
        if (file.exists()) {
            loadData();
        } else {
            System.out.println("Starting a new " + type + " collection.");
        }
        return true;
    }

    private static void runCollectionMenu() {
        boolean inCollection = true;
        while (inCollection) {
            printMenu();
            int choice = readInt("Choose an option: ", 0, 9);
            System.out.println();

            if (choice == 1) {
                addItem();
            } else if (choice == 2) {
                viewAll();
            } else if (choice == 3) {
                editItem();
            } else if (choice == 4) {
                deleteItem();
            } else if (choice == 5) {
                searchItems();
            } else if (choice == 6) {
                sortItems();
            } else if (choice == 7) {
                filterByStatus();
            } else if (choice == 8) {
                System.out.println(manager.buildReport());
            } else if (choice == 9) {
                showTopRated();
            } else if (choice == 0) {
                saveData();
                inCollection = false;
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== MY " + manager.getCollectionType().toUpperCase() + " COLLECTION =====");
        System.out.println("1. Add item");
        System.out.println("2. View all items");
        System.out.println("3. Edit item");
        System.out.println("4. Delete item");
        System.out.println("5. Search");
        System.out.println("6. Sort and view");
        System.out.println("7. Show by status (Wishlist/Owned/Completed)");
        System.out.println("8. Report");
        System.out.println("9. Show top rated (8 or higher)");
        System.out.println("0. Back to main menu");
    }

    private static void addItem() {
        String title = readText("Title: ");
        int year = readInt("Year (1000-2100): ", 1000, 2100);
        int rating = readInt("Rating (0-10, 0 = not rated): ", 0, 10);
        String status = chooseStatus();
        String extra = readText(extraQuestion());

        Item item = manager.addItem(title, year, rating, status, extra);
        saveData();
        System.out.println("Added: " + item);
    }

    private static void viewAll() {
        if (manager.size() == 0) {
            System.out.println("The collection is empty.");
            return;
        }
        for (Item item : manager.getAll()) {
            System.out.println(item);
        }
    }

    private static void editItem() {
        if (manager.size() == 0) {
            System.out.println("Nothing to edit, the collection is empty.");
            return;
        }
        viewAll();
        int id = readInt("Enter the # of the item to edit (0 to cancel): ", 0, 1000000);
        if (id == 0) {
            return;
        }
        Item item = manager.findById(id);
        if (item == null) {
            System.out.println("There is no item with # " + id);
            return;
        }

        System.out.println("Editing: " + item);
        System.out.println("(press Enter to keep the current value)");

        String title = readTextOrKeep("Title [" + item.getTitle() + "]: ", item.getTitle());
        int year = readIntOrKeep("Year [" + item.getYear() + "]: ", 1000, 2100, item.getYear());
        int rating = readIntOrKeep("Rating [" + item.getRating() + "]: ", 0, 10, item.getRating());
        String status = chooseStatusOrKeep(item.getStatus());
        String extra = readTextOrKeep(item.getExtraLabel() + " [" + item.getExtra() + "]: ", item.getExtra());

        item.setTitle(title);
        item.setYear(year);
        item.setRating(rating);
        item.setStatus(status);
        item.setExtra(extra);

        saveData();
        System.out.println("Updated: " + item);
    }

    private static void deleteItem() {
        if (manager.size() == 0) {
            System.out.println("Nothing to delete, the collection is empty.");
            return;
        }
        viewAll();
        int id = readInt("Enter the # of the item to delete (0 to cancel): ", 0, 1000000);
        if (id == 0) {
            return;
        }
        Item item = manager.findById(id);
        if (item == null) {
            System.out.println("There is no item with # " + id);
            return;
        }

        System.out.print("Really delete \"" + item.getTitle() + "\"? (y/n): ");
        String answer = scanner.nextLine().trim().toLowerCase();
        if (answer.equals("y")) {
            manager.removeItem(id);
            saveData();
            System.out.println("Deleted.");
        } else {
            System.out.println("Cancelled, nothing was deleted.");
        }
    }

    private static void searchItems() {
        String text = readText("Search for (title or " + extraWord() + "): ");
        ArrayList<Item> results = manager.search(text);
        System.out.println(results.size() + " result(s):");
        printList(results);
    }

    private static void sortItems() {
        System.out.println("Sort by:");
        System.out.println("1. Title (A-Z)");
        System.out.println("2. Year (oldest first)");
        System.out.println("3. Rating (highest first)");
        int choice = readInt("Choose 1-3: ", 1, 3);
        printList(manager.sortedBy(choice));
    }

    private static void filterByStatus() {
        System.out.println("Show which status?");
        System.out.println("1. Wishlist");
        System.out.println("2. Owned");
        System.out.println("3. Completed");
        int choice = readInt("Choose 1-3: ", 1, 3);
        String status = statusFromNumber(choice);
        System.out.println(status + " items:");
        printList(manager.filterByStatus(status));
    }

    private static void showTopRated() {
        System.out.println("Items rated 8 or higher:");
        printList(manager.filterByMinRating(8));
    }

    private static void printList(ArrayList<Item> list) {
        if (list.isEmpty()) {
            System.out.println("(no items to show)");
            return;
        }
        for (Item item : list) {
            System.out.println(item);
        }
    }

    private static String extraWord() {
        String type = manager.getCollectionType();
        if (type.equals("Book")) {
            return "author";
        } else if (type.equals("Film")) {
            return "director";
        } else {
            return "platform";
        }
    }

    private static void saveData() {
        try {
            manager.save();
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }

    private static void loadData() {
        try {
            int count = manager.load();
            System.out.println("Loaded " + count + " item(s) from " + manager.getSaveFile());
        } catch (IOException e) {
            System.out.println("Could not load: " + e.getMessage());
        }
    }

    private static String extraQuestion() {
        String type = manager.getCollectionType();
        if (type.equals("Book")) {
            return "Author: ";
        } else if (type.equals("Film")) {
            return "Director: ";
        } else {
            return "Platform: ";
        }
    }

    private static String chooseStatus() {
        System.out.println("Status:");
        System.out.println("1. Wishlist");
        System.out.println("2. Owned");
        System.out.println("3. Completed");
        int choice = readInt("Choose 1-3: ", 1, 3);
        return statusFromNumber(choice);
    }

    private static String chooseStatusOrKeep(String current) {
        System.out.println("Status [" + current + "]:  1. Wishlist  2. Owned  3. Completed");
        int choice = readIntOrKeep("Choose 1-3 (Enter to keep): ", 1, 3, 0);
        if (choice == 0) {
            return current;
        }
        return statusFromNumber(choice);
    }

    private static String statusFromNumber(int number) {
        if (number == 1) {
            return "Wishlist";
        } else if (number == 2) {
            return "Owned";
        } else {
            return "Completed";
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That is not a whole number, try again.");
            }
        }
    }

    private static int readIntOrKeep(String prompt, int min, int max, int current) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                return current;
            }
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("That is not a whole number, try again.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line.replace("|", "/");
            }
            System.out.println("This cannot be empty.");
        }
    }

    private static String readTextOrKeep(String prompt, String current) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
            return current;
        }
        return line.replace("|", "/");
    }
}