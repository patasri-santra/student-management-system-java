package app;
import java.io.*;
import java.util.*;

public class FileUtil {

    private static final String FILE_NAME = "students.dat";

    public static void saveToFile(ArrayList<Student> students) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(students);
            System.out.println("Data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    public static ArrayList<Student> loadFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            return (ArrayList<Student>) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data.");
            return new ArrayList<>();
        }
    }
}
