package library;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private final String DATA_FOLDER = "data";
    private final String BOOKS_FILE = "data/books.txt";
    private final String MEMBERS_FILE = "data/members.txt";

    public FileHandler() {
        createDataFolder();
        createFileIfMissing(BOOKS_FILE);
        createFileIfMissing(MEMBERS_FILE);
    }

    private void createDataFolder() {
        File folder = new File(DATA_FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
            System.out.println("Created data folder.");
        }
    }

    private void createFileIfMissing(String path) {
        File file = new File(path);
        try {
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("Created file: " + path);
            }
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
    }

    public void saveBooks(List<Book> books) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(BOOKS_FILE))) {
            out.writeObject(books);
        } catch (Exception e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    public void saveMembers(List<Member> members) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(MEMBERS_FILE))) {
            out.writeObject(members);
        } catch (Exception e) {
            System.out.println("Error saving members: " + e.getMessage());
        }
    }

    public List<Book> loadBooks() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(BOOKS_FILE))) {
            return (List<Book>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public List<Member> loadMembers() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(MEMBERS_FILE))) {
            return (List<Member>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
