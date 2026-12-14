package JavaTest.InventoryManagement;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ManagerFile {
    static void createFile() {
        File file = new File("src/main/java/JavaTest/InventoryManagement/inventory.csv");
        try {
            if (file.createNewFile()) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                    writer.write("ID,Name,Quantity,Price");
                    writer.newLine();
                }
                System.out.println("file was created");
            } else System.out.println("file already exist");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    static boolean addItem(int id, String name, int quantity, double price) {
        File file = new File("src/main/java/JavaTest/InventoryManagement/inventory.csv");
        String targetId = Integer.toString(id);

        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] columns = line.split(",", -1);
                    if (columns.length > 0 && columns[0].equals(targetId)) {
                        return false;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            createFile();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            String[] row = new String[]{
                    targetId,
                    name,
                    Integer.toString(quantity),
                    Double.toString(price)
            };
            writer.write(String.join(",", row));
            writer.newLine();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    static List<String[]> loadAll() {
        File file = new File("src/main/java/JavaTest/InventoryManagement/inventory.csv");
        List<String[]> ans = new ArrayList<>();

        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                reader.readLine();

                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        System.out.println("wrong number of fields");
                        continue;
                    }

                    String[] columns = line.split(",", -1);
                    if (columns.length < 4) {
                        System.out.println("wrong number of fields");
                    } else {
                        ans.add(columns);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return ans;
    }
    static boolean updateQuantity(int id, int newQuantity) {
        File file = new File("src/main/java/JavaTest/InventoryManagement/inventory.csv");
        if (!file.exists()) {
            return false;
        }

        List<String[]> rows = loadAll();
        String targetId = Integer.toString(id);
        boolean updated = false;

        for (String[] row : rows) {
            if (row[0].equals(targetId)) {
                row[2] = Integer.toString(newQuantity);
                updated = true;
                break;
            }
        }

        if (!updated) {
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("ID,Name,Quantity,Price");
            writer.newLine();
            for (String[] row : rows) {
                writer.write(String.join(",", row));
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    static boolean deleteItem(int id) {
        File file = new File("src/main/java/JavaTest/InventoryManagement/inventory.csv");
        if (!file.exists()) {
            return false;
        }

        List<String[]> rows = loadAll();
        String targetId = Integer.toString(id);
        boolean deleted = rows.removeIf(row -> row[0].equals(targetId));
        if (!deleted) {
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("ID,Name,Quantity,Price");
            writer.newLine();
            for (String[] row : rows) {
                writer.write(String.join(",", row));
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }


    public static void main(String[] args) {

        createFile();
    }
}
