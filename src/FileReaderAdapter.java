
import java.util.ArrayList;

public class FileReaderAdapter implements FileIOStrategy {
    private LegacyFileReader legacyReader;

    public FileReaderAdapter() {
        this.legacyReader = new LegacyFileReader();
    }

    public ArrayList<String[]> readData(String path) {
        ArrayList<String[]> rows = new ArrayList<>();
        ArrayList<String> lines = legacyReader.readLines(path);
        for (String line : lines) {
            rows.add(line.split(","));
        }
        return rows;
    }

    public void writeData(String path, ArrayList<String[]> rows) {
        new TextFileIOStrategy().writeData(path, rows);
    }

    public void appendData(String path, String line) {
        new TextFileIOStrategy().appendData(path, line);
    }
}