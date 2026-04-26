import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static GameManager gm = new GameManager();

    private static final String BANNER =
        " ███████████                       █████                                 ██████                                 █████   \r\n" + //
        "░░███░░░░░███                     ░░███                                ███░░░░███                              ░░███    \r\n" + //
        " ░███    ░███ █████ ████ ████████  ░███████    ██████   ████████      ███    ░░███ █████ ████  ██████   █████  ███████  \r\n" + //
        " ░██████████ ░░███ ░███ ░░███░░███ ░███░░███  ░░░░░███ ░░███░░███    ░███     ░███░░███ ░███  ███░░███ ███░░  ░░░███░   \r\n" + //
        " ░███░░░░░███ ░███ ░███  ░███ ░░░  ░███ ░███   ███████  ░███ ░███    ░███   ██░███ ░███ ░███ ░███████ ░░█████   ░███    \r\n" + //
        " ░███    ░███ ░███ ░███  ░███      ░███ ░███  ███░░███  ░███ ░███    ░░███ ░░████  ░███ ░███ ░███░░░   ░░░░███  ░███ ███\r\n" + //
        " ███████████  ░░████████ █████     ████ █████░░████████ ████ █████    ░░░██████░██ ░░████████░░██████  ██████   ░░█████ \r\n" + //
        "░░░░░░░░░░░    ░░░░░░░░ ░░░░░     ░░░░ ░░░░░  ░░░░░░░░ ░░░░ ░░░░░       ░░░░░░ ░░   ░░░░░░░░  ░░░░░░  ░░░░░░     ░░░░░  \r\n\n";  //

    public static void main(String[] args) {
        // TODO: tampilkan banner
        // TODO: loop menu login
    }

    static void showLoginMenu() {
        System.err.print(String.format("=== Hari ke-%d ===\n" + //
                        "1. Login\n" + //
                        "2. Keluar dari program\n" + //
                        "Masukkan pilihan: ", gm.getCurrentDay()));
    }

    static void showAdminMenu(Admin admin) {
        System.err.print(String.format("=== Menu Admin (Hari ke-%d) ===\n" + //
                        "1. Lihat daftar quest\n" + //
                        "2. Lihat daftar pengembara\n" + //
                        "3. Tambah quest\n" + //
                        "4. Tambah pengembara\n" + //
                        "5. Tambah monster\n" + //
                        "6. Lihat daftar monster\n" + //
                        "7. Filter daftar quest\n" + //
                        "8. Filter daftar pengembara\n" + //
                        "9. Tampilkan daftar quest terurut\n" + //
                        "10. Tampilkan daftar pengembara terurut\n" + //
                        "11. Lanjut ke hari berikutnya\n" + //
                        "0. Keluar\n" + //
                        "Masukkan pilihan: ",gm.getCurrentDay()));
    }

    static void showWandererMenu(Wanderer wanderer) {
        System.err.print(String.format("=== Menu Pengembara: %s (Hari ke-%d) ===\n" + //
                        "1. Lihat data diri\n" + //
                        "2. Lihat daftar quest\n" + //
                        "3. Filter daftar quest\n" + //
                        "4. Tampilkan daftar quest terurut\n" + //
                        "5. Ambil quest\n" + //
                        "0. Keluar\n" + //
                        "Masukkan pilihan: ", wanderer.getName(), gm.getCurrentDay()));
    }
}