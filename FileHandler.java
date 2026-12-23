import java.io.*;

public class FileHandler {
    private static final String FILE_NAME = "tripaura-data.dat";
    public static DataFile loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new DataFile(); // Start fresh if file doesn't exist yet
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (DataFile) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load existing data. Starting fresh.");
            return new DataFile();
        }
    }

    public static void saveData(DataFile data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(data);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}

