
import java.util.ArrayList;

public interface FileIOStrategy {
    ArrayList<String[]> readData(String path);
    void writeData(String path, ArrayList<String[]> rows);
    void appendData(String path, String line);
}