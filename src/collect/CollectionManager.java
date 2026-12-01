package collect;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class CollectionManager {

    private String collectionType;
    private ArrayList<Item> items = new ArrayList<>();
    private int nextId = 1;

    public CollectionManager(String collectionType) {
        this.collectionType = collectionType;
    }

    public String getCollectionType() {
        return collectionType;
    }

    public Item addItem(String title, int year, int rating, String status, String extra) {
        Item item;
        if (collectionType.equals("Book")) {
            item = new Book(nextId, title, year, rating, status, extra);
        } else if (collectionType.equals("Film")) {
            item = new Film(nextId, title, year, rating, status, extra);
        } else {
            item = new Game(nextId, title, year, rating, status, extra);
        }
        items.add(item);
        nextId++;
        return item;
    }

    public ArrayList<Item> getAll() {
        return items;
    }

    public int size() {
        return items.size();
    }

    public Item findById(int id) {
        for (Item item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public String getSaveFile() {
        return collectionType.toLowerCase() + "s.txt";
    }

    public void save() throws IOException {
        PrintWriter writer = new PrintWriter(new FileWriter(getSaveFile()));
        for (Item item : items) {
            writer.println(item.toFileLine());
        }
        writer.close();
    }

    public int load() throws IOException {
        items = new ArrayList<>();
        nextId = 1;
        BufferedReader reader = new BufferedReader(new FileReader(getSaveFile()));
        String line = reader.readLine();
        while (line != null) {
            String[] parts = line.split("\\|");
            if (parts.length == 5) {
                String title = parts[0];
                int year = Integer.parseInt(parts[1]);
                int rating = Integer.parseInt(parts[2]);
                String status = parts[3];
                String extra = parts[4];
                addItem(title, year, rating, status, extra);
            }
            line = reader.readLine();
        }
        reader.close();
        return items.size();
    }

    public boolean removeItem(int id) {
        Item item = findById(id);
        if (item == null) {
            return false;
        }
        items.remove(item);
        return true;
    }

    public ArrayList<Item> search(String text) {
        ArrayList<Item> results = new ArrayList<>();
        String lower = text.toLowerCase();
        for (Item item : items) {
            if (item.getTitle().toLowerCase().contains(lower)
                    || item.getExtra().toLowerCase().contains(lower)) {
                results.add(item);
            }
        }
        return results;
    }

    public ArrayList<Item> filterByStatus(String status) {
        ArrayList<Item> results = new ArrayList<>();
        for (Item item : items) {
            if (item.getStatus().equals(status)) {
                results.add(item);
            }
        }
        return results;
    }

    public ArrayList<Item> filterByMinRating(int min) {
        ArrayList<Item> results = new ArrayList<>();
        for (Item item : items) {
            if (item.getRating() >= min) {
                results.add(item);
            }
        }
        return results;
    }

    public ArrayList<Item> sortedBy(int sortChoice) {
        ArrayList<Item> copy = new ArrayList<>(items);
        for (int i = 0; i < copy.size() - 1; i++) {
            for (int j = 0; j < copy.size() - 1 - i; j++) {
                if (shouldSwap(copy.get(j), copy.get(j + 1), sortChoice)) {
                    Item temp = copy.get(j);
                    copy.set(j, copy.get(j + 1));
                    copy.set(j + 1, temp);
                }
            }
        }
        return copy;
    }

    private boolean shouldSwap(Item a, Item b, int sortChoice) {
        if (sortChoice == 1) {
            return a.getTitle().compareToIgnoreCase(b.getTitle()) > 0;
        } else if (sortChoice == 2) {
            return a.getYear() > b.getYear();
        } else {
            return a.getRating() < b.getRating();
        }
    }

    public String buildReport() {
        if (items.isEmpty()) {
            return "The collection is empty, so there is nothing to report yet.";
        }

        int wishlist = 0;
        int owned = 0;
        int completed = 0;
        int ratingTotal = 0;
        int ratedCount = 0;
        Item best = null;

        for (Item item : items) {
            if (item.getStatus().equals("Wishlist")) {
                wishlist++;
            } else if (item.getStatus().equals("Owned")) {
                owned++;
            } else {
                completed++;
            }

            if (item.getRating() > 0) {
                ratingTotal = ratingTotal + item.getRating();
                ratedCount++;
                if (best == null || item.getRating() > best.getRating()) {
                    best = item;
                }
            }
        }

        String report = "===== " + collectionType.toUpperCase() + " REPORT =====\n";
        report = report + "Total items: " + items.size() + "\n";
        report = report + "Wishlist: " + wishlist + "  Owned: " + owned + "  Completed: " + completed + "\n";

        if (ratedCount > 0) {
            double average = (double) ratingTotal / ratedCount;
            average = Math.round(average * 10) / 10.0;
            report = report + "Average rating: " + average + "/10 (from " + ratedCount + " rated items)\n";
            report = report + "Highest rated: " + best.getTitle() + " (" + best.getRating() + "/10)";
        } else {
            report = report + "No items have been rated yet.";
        }
        return report;
    }
}