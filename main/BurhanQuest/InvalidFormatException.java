package main.BurhanQuest;
public class InvalidFormatException extends DataFileException {
    public InvalidFormatException(String message) {
        super("kesalahan format & integritas data");
    }
}