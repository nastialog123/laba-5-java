import java.io.*;
import java.util.*;

public class FileManager {

    public <T extends Serializable> void save(List<T> list, String filePath) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(list);
        }
    }

    @SuppressWarnings("unchecked")
    public <T extends Serializable> List<T> load(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            return (List<T>) in.readObject();
        }
    }
}
