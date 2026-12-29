
import java.io.*;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class TextFileIOStrategy implements FileIOStrategy {
    public ArrayList<String[]> readData(String path) {
        ArrayList<String[]> rows = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(path), "UTF-8"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    rows.add(line.split(","));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return rows;
    }

    public void writeData(String path, ArrayList<String[]> rows) {
        try (OutputStreamWriter fw = new OutputStreamWriter(new FileOutputStream(path), "UTF-8")) {
            for (String[] parts : rows) {
                fw.write(String.join(",", parts) + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void appendData(String path, String line) {
        try (OutputStreamWriter fw = new OutputStreamWriter(new FileOutputStream(path, true), "UTF-8")) {
            fw.write(line);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}