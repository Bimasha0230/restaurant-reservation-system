import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    public static void write(String fileName, String data) {
        try {
            FileWriter writer = new FileWriter(fileName, true);
            writer.write(data + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    public static ArrayList<String> read(String fileName) {
        ArrayList<String> list = new ArrayList<>();

        try {
            File file = new File(fileName);

            if (!file.exists()) {
                file.createNewFile();
                return list;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                list.add(line);
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }

        return list;
    }

    public static void overwrite(String fileName, ArrayList<String> dataList) {
        try {
            FileWriter writer = new FileWriter(fileName);

            for (String data : dataList) {
                writer.write(data + "\n");
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Error updating file.");
        }
    }
}