package main.BurhanQuest;
import java.util.Scanner;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataFileReader {
    private Scanner scanner;

    public DataFileReader(String path) throws DataFileException {
        if (!path.toLowerCase().endsWith(".csv")) {
            throw new InvalidFileTypeException(path);
        }
        try {
            this.scanner = new Scanner(new File(path));
        } catch (FileNotFoundException e) {
            throw new DataFileException("kesalahan nama file");
        }
    }

    public List<String> readNext() throws InvalidFormatException {
        if (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) return readNext(); 
            
            String[] parts = line.split(",");
            List<String> row = new ArrayList<>();
            for (String p : parts) {
                row.add(p.trim());
            }
            
            if (row.size() < 2) {
                throw new InvalidFormatException("Data tidak lengkap");
            }
            return row;
        }
        scanner.close();
        return null;
    }

    public void close() {
        if (scanner != null) scanner.close();
    }
}