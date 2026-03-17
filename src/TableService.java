import java.util.ArrayList;

public class TableService {

    private static final String FILE = "tables.txt";

    // CREATE
    public static void addTable(Table table) {
        if (table.getTableId().isEmpty()) {
            System.out.println("Table ID cannot be empty.");
            return;
        }

        if (table.getCapacity() <= 0) {
            System.out.println("Capacity must be greater than zero.");
            return;
        }

        ArrayList<String> tables = FileHandler.read(FILE);

        for (String record : tables) {
            String[] data = record.split(",");
            if (data[0].equals(table.getTableId())) {
                System.out.println("Table ID already exists.");
                return;
            }
        }

        FileHandler.write(FILE, table.toString());
        System.out.println("Table added successfully.");
    }

    // READ
    public static void viewTables() {
        ArrayList<String> tables = FileHandler.read(FILE);

        if (tables.isEmpty()) {
            System.out.println("No tables found.");
            return;
        }

        for (String table : tables) {
            System.out.println(table);
        }
    }

    // SEARCH
    public static void searchTable(String id) {
        ArrayList<String> tables = FileHandler.read(FILE);
        boolean found = false;

        for (String table : tables) {
            if (table.startsWith(id + ",")) {
                System.out.println("Found: " + table);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Table not found.");
        }
    }

    // UPDATE
    public static void updateTable(String id, int newCapacity, String newStatus) {
        ArrayList<String> tables = FileHandler.read(FILE);
        ArrayList<String> updatedTables = new ArrayList<>();
        boolean found = false;

        for (String table : tables) {
            String[] data = table.split(",");

            if (data[0].equals(id)) {
                data[1] = String.valueOf(newCapacity);
                data[2] = newStatus;
                updatedTables.add(String.join(",", data));
                found = true;
            } else {
                updatedTables.add(table);
            }
        }

        if (found) {
            FileHandler.overwrite(FILE, updatedTables);
            System.out.println("Table updated successfully.");
        } else {
            System.out.println("Table not found.");
        }
    }

    // DELETE
    public static void deleteTable(String id) {
        ArrayList<String> tables = FileHandler.read(FILE);
        ArrayList<String> updatedTables = new ArrayList<>();
        boolean found = false;

        for (String table : tables) {
            if (!table.startsWith(id + ",")) {
                updatedTables.add(table);
            } else {
                found = true;
            }
        }

        if (found) {
            FileHandler.overwrite(FILE, updatedTables);
            System.out.println("Table deleted successfully.");
        } else {
            System.out.println("Table not found.");
        }
    }
}