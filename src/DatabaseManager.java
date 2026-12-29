
import java.util.ArrayList;

public class DatabaseManager {
    private static DatabaseManager instance;
    private FileIOStrategy strategy;

    private DatabaseManager() {
        this.strategy = new FileReaderAdapter();
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public void setStrategy(FileIOStrategy strategy) {
        this.strategy = strategy;
    }

    public ArrayList<String[]> readFile(String path) {
        return strategy.readData(path);
    }

    public void writeFile(String path, ArrayList<String[]> rows) {
        strategy.writeData(path, rows);
    }

    public void appendFile(String path, String line) {
        strategy.appendData(path, line);
    }
}