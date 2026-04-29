package main.BurhanQuest;
import java.util.Scanner;

public class DataFileReader {
    Scanner sc = new Scanner(System.in);

    String path;

    public DataFileReader(String path) {
        this.path = path;
    }

    // public String[] readNext() {
    //     // TODO
    // }

    public void close() {
        sc.close();
    }
}
