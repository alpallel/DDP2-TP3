package main.BurhanQuest;
public class InvalidFileTypeException extends DataFileException {
    public InvalidFileTypeException(String message) {
        super("kesalahan nama tipe file");
    }
}