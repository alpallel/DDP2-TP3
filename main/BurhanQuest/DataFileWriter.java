package main.BurhanQuest;
import java.io.PrintWriter;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;

public class DataFileWriter {
    private PrintWriter printWriter;
    private DataFileWriterMode mode;

    private DataFileWriter(String path, DataFileWriterMode mode) throws DataFileException {
        this.mode = mode;
        try {
            this.printWriter = new PrintWriter(new File(path));
        } catch (FileNotFoundException e) {
            throw new DataFileException("kesalahan nama file");
        }
    }

    public static DataFileWriter forCsv(String path) throws DataFileException {
        if (!path.toLowerCase().endsWith(".csv")) {
            throw new InvalidFileTypeException(path);
        }
        return new DataFileWriter(path, DataFileWriterMode.CSV);
    }

    public static DataFileWriter forTxt(String path) throws DataFileException {
        if (!path.toLowerCase().endsWith(".txt")) {
            throw new InvalidFileTypeException(path);
        }
        return new DataFileWriter(path, DataFileWriterMode.TXT);
    }

    public void writeRow(List<String> row) {
        if (mode == DataFileWriterMode.CSV) {
            printWriter.println(String.join(",", row));
        } else {
            StringBuilder sb = new StringBuilder("| ");
            for (String s : row) {
                sb.append(String.format("%-18s | ", s != null ? s : ""));
            }
            printWriter.println(sb.toString().trim());
        }
    }

    public void writeHeader(List<String> headers) {
        if (mode == DataFileWriterMode.TXT) {
            writeSeparator(headers.size());
            writeRow(headers);
            writeSeparator(headers.size());
        }
    }

    public void writeSeparator(int colCount) {
        if (mode == DataFileWriterMode.TXT) {
            StringBuilder sb = new StringBuilder("+");
            for (int i = 0; i < colCount; i++) {
                sb.append("-".repeat(20)).append("+");
            }
            printWriter.println(sb.toString());
        }
    }

    public void writeRaw(String text) {
        printWriter.println(text);
    }

    public void close() {
        if (printWriter != null) {
            printWriter.flush();
            printWriter.close();
        }
    }
}
