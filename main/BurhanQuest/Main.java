package main.BurhanQuest;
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
        System.out.println(BANNER);
        System.out.println("Selamat datang di BurhanQuest!");

        boolean loginValidInput = true;
        boolean loginLoopSwitch = true;
        int userInput = 0;
        while (loginLoopSwitch) {
            showLoginMenu();
            try {
                userInput = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Input harus berupa integer");
                loginValidInput = false;
                scanner.nextLine();
            }

            if (loginValidInput) {
                switch (userInput) { //switch case tanpa break
                    case 1 -> {
                        System.out.print("Masukkan username: ");
                        String usernameInput = scanner.nextLine().trim();

                        System.out.print("Masukkan password: ");
                        String passwordInput = scanner.nextLine().trim();

                        User user = gm.login(usernameInput, passwordInput);

                        boolean userUILoopSwitch = true;
                        boolean userValidInput = true;
                        while (userUILoopSwitch) {
                            if (user instanceof Admin) {
                                showAdminMenu(((Admin)user));
                                try {
                                    userInput = scanner.nextInt();
                                    scanner.nextLine();
                                } catch (Exception e) {
                                    System.out.println("Input harus berupa integer");
                                    userValidInput = false;
                                }

                                switch (userInput) {
                                    case 0 -> {
                                        userUILoopSwitch = false;
                                        System.out.println("Logout berhasil.\n");
                                    }
                                    case 1 ->{
                                        if (gm.getQuests().size() == 0) {
                                            System.out.println("Belum ada quest. Tambahkan quest terlebih dahulu.");
                                        }
                                        for (Quest quest : gm.getQuests()) {
                                            System.out.println(quest.toString());
                                        }
                                    }
                                    case 2 ->{
                                        if (gm.getWanderers() == null) {
                                            System.out.println("Belum ada pengembara. Tambahkan pengembara terlebih dahulu.");
                                        }
                                        else {
                                            for (User wanderer : gm.getWanderers()) {
                                                System.out.println(wanderer.toString());
                                            }
                                        }
                                    }
                                    case 3 ->{
                                        if (gm.getMonsters().size() == 0) {
                                            System.out.println("Belum ada monster. Tambahkan monster terlebih dahulu.");
                                        }
                                        else {
                                            System.out.println("=== Tambah Quest ===");

                                            String namaQuest = "";
                                            String deskripsiQuest = "";
                                            String tingkatKesulitan = "";
                                            String monster = "";
                                            int tipeQuest = 0;


                                            try {
                                                System.out.print("Masukkan nama quest: ");
                                                namaQuest = scanner.nextLine().trim();

                                                System.out.print("Masukkan deskripsi quest: ");
                                                deskripsiQuest = scanner.nextLine().trim();

                                                System.out.print("Masukkan tingkat kesulitan (mudah/menengah/sulit): ");
                                                tingkatKesulitan = scanner.nextLine().trim();

                                                System.out.print("Pilih monster: ");
                                                int count = 1;
                                                for (Monster monstereach : gm.getMonsters()) {
                                                    System.out.println(count + ". " + monstereach.getName());
                                                    count++;
                                                }
                                                
                                                System.out.print("Masukkan nomor monster: ");
                                                int monsterChoice = scanner.nextInt();
                                                scanner.nextLine();
                                                
                                                monster = gm.getMonsters().get(monsterChoice - 1).getMonsterId();

                                                System.out.println("Pilih tipe quest:");
                                                System.out.println("1. Daily");
                                                System.out.println("2. Regular");
                                                System.out.println("3. Bounty");
                                                System.out.print("Masukkan pilihan tipe quest: ");
                                                tipeQuest = scanner.nextInt();
                                                scanner.nextLine();

                                            } catch (Exception e) {
                                                System.out.println("Input tidak valid. Quest tidak ditambahkan.");
                                                userValidInput = false;
                                                scanner.nextLine();
                                            }

                                            Quest quest= null;
                                            if (tipeQuest == 1) {
                                                quest = new DailyQuest(gm.nextQuestId(), namaQuest, deskripsiQuest, Difficulty.valueOf(tingkatKesulitan.toUpperCase()), gm.findMonsterById(monster));
                                            }
                                            else if (tipeQuest == 2) {
                                                quest = new RegularQuest(gm.nextQuestId(), namaQuest, deskripsiQuest, Difficulty.valueOf(tingkatKesulitan.toUpperCase()), gm.findMonsterById(monster));
                                            }
                                            else if (tipeQuest == 3) {
                                                int bonusExp = 0;
                                                int bonusCoin = 0;
                                            
                                                try {
                                                    System.out.print("Masukkan bonus exp: ");
                                                    bonusExp = scanner.nextInt();
                                                    scanner.nextLine();
                                                
                                                    System.out.print("Masukkan bonus coin: ");
                                                    bonusCoin = scanner.nextInt();
                                                    scanner.nextLine();
                                                
                                                }
                                                catch (Exception e) {
                                                    System.out.println("Input tidak valid. Quest tidak ditambahkan.");
                                                    userValidInput = false;
                                                    scanner.nextLine();
                                                }
                                            
                                                quest = new BountyQuest(gm.nextQuestId(), namaQuest, deskripsiQuest, Difficulty.valueOf(tingkatKesulitan.toUpperCase()), gm.findMonsterById(monster), bonusExp, bonusCoin);
                                            }
                                            gm.addQuest(quest);
                                            System.out.println("Quest berhasil ditambahkan!");
                                        }
                                    }
                                    case 4 ->{
                                        String name = "";
                                        String username = "";
                                        String password = "";
                                        double hp = 0;
                                        double attack = 0;
                                        double defense = 0;
                                        int job = 0;
                                        try {
                                            System.out.print("Masukkan nama pengembara: ");
                                            name = scanner.nextLine().trim();

                                            System.out.print("Masukkan username pengembara: ");
                                            username = scanner.nextLine().trim();

                                            System.out.print("Masukkan password pengembara: ");
                                            password = scanner.nextLine().trim();
                                            
                                            System.out.print("Masukkan HP maksimal: ");
                                            hp = scanner.nextDouble();
                                            scanner.nextLine();

                                            System.out.print("Masukkan attack power: ");
                                            attack = scanner.nextDouble();
                                            scanner.nextLine();

                                            System.out.print("Masukkan defense: ");
                                            defense = scanner.nextDouble();
                                            scanner.nextLine();

                                            System.out.print("Pilih Job Class:\n" + //
                                                                "1. Novice (Tanpa Skill)\n" + //
                                                                "2. Tank\n" + //
                                                                "3. Mage\n" + //
                                                                "4. Assassin\n" + //
                                                                "5. Fighter\n" + //
                                                                "6. Support\n" + //
                                                                "Pilihan: ");
                                            job = scanner.nextInt();
                                            scanner.nextLine();
                                            
                                            switch (job) {
                                                case 1 -> {
                                                    Wanderer wanderer = new Wanderer(gm.nextWandererId(), name, username, password, hp, attack, defense);
                                                    gm.addWanderer(wanderer);
                                                    System.out.println("Pengembara " +name+ " (NOVICE) berhasil ditambahkan.");
                                                }
                                                case 2 -> {
                                                    Tank wanderer = new Tank(gm.nextWandererId(), name, username, password, hp, attack, defense);
                                                    gm.addWanderer(wanderer);
                                                    System.out.println("Pengembara " +name+ " (TANK) berhasil ditambahkan.");
                                                }
                                                case 3 -> {
                                                    Mage wanderer = new Mage(gm.nextWandererId(), name, username, password, hp, attack, defense);
                                                    gm.addWanderer(wanderer);
                                                    System.out.println("Pengembara " +name+ " (MAGE) berhasil ditambahkan.");
                                                }
                                                case 4 -> {
                                                    Assassin wanderer = new Assassin(gm.nextWandererId(), name, username, password, hp, attack, defense);
                                                    gm.addWanderer(wanderer);
                                                    System.out.println("Pengembara " +name+ " (ASSASSIN) berhasil ditambahkan.");
                                                }
                                                case 5 -> {
                                                    Fighter wanderer = new Fighter(gm.nextWandererId(), name, username, password, hp, attack, defense);
                                                    gm.addWanderer(wanderer);
                                                    System.out.println("Pengembara " +name+ " (FIGHTER) berhasil ditambahkan.");
                                                }
                                                case 6 -> {
                                                    Support wanderer = new Support(gm.nextWandererId(), name, username, password, hp, attack, defense);
                                                    gm.addWanderer(wanderer);
                                                    System.out.println("Pengembara " +name+ " (SUPPORT) berhasil ditambahkan.");
                                                }
                                                default -> throw new Exception();
                                            }

                                        } catch (Exception e) {
                                            System.out.println("Input tidak valid. Pengembara tidak ditambahkan.");
                                            userValidInput = false;
                                            scanner.nextLine();
                                        }
                                    }
                                    case 5 ->{
                                        String name = "";
                                        double hp = 0;
                                        double attack = 0;
                                        double defense = 0;
                                        int exp = 0;
                                        int coin = 0;

                                        try {
                                            System.out.print("Masukkan nama monster: ");
                                            name = scanner.nextLine().trim();

                                            System.out.print("Masukkan HP maksimal monster: ");
                                            hp = scanner.nextDouble();
                                            scanner.nextLine();

                                            System.out.print("Masukkan attack power monster: ");
                                            attack = scanner.nextDouble();
                                            scanner.nextLine();

                                            System.out.print("Masukkan defense monster: ");
                                            defense = scanner.nextDouble();
                                            scanner.nextLine();

                                            System.out.print("Masukkan exp reward monster: ");
                                            exp = scanner.nextInt();
                                            scanner.nextLine();

                                            System.out.print("Masukkan koin reward monster: ");
                                            coin = scanner.nextInt();
                                            scanner.nextLine();

                                        } catch (Exception e) {
                                            System.out.println("Input tidak valid. Monster tidak ditambahkan.");
                                            userValidInput = false;
                                        }
                                        
                                        Monster monster = new Monster(gm.nextMonsterId(), name, hp, attack, defense, exp, coin);
                                        gm.addMonster(monster);
                                        System.out.println("Monster berhasil ditambahkan!");
                                    }
                                    case 6 ->{
                                        for (Monster monster : gm.getMonsters()) {
                                            System.out.println(monster.toString());
                                        }
                                    }
                                    case 7 ->{
                                        
                                        System.out.println("=== Filter Quest ===");
                                        String difficulty ="";

                                        try {
                                            System.out.println("Masukkan tingkat kesulitan quest (mudah, menengah, sulit): ");
                                            difficulty = scanner.nextLine().trim();

                                            if (difficulty.equals("mudah") || difficulty.equals("menengah") || difficulty.equals("sulit")) {
                                                for (Quest quest : gm.filterQuestByDifficulty(Difficulty.valueOf(difficulty))) {
                                                    System.out.println(quest.toString());
                                                }
                                            }
                                            else {
                                                throw new Exception();
                                            }
                                            
                                        } catch (Exception e) {
                                            System.out.println("Input tidak valid. Monster tidak ditambahkan.");
                                            userValidInput = false;
                                            scanner.nextLine();
                                        }
                                    }
                                    case 8 ->{
                                        
                                        System.out.println("=== Filter Wanderers ===");
                                        int min = 0;
                                        int max = 0;

                                        try {
                                            System.out.print("Masukkan rentang level (inklusif), yang ingin difilter, masukkan 'X' atau 'x' untuk kembali ke menu utama: ");
                                            System.out.print("Batas bawah: ");
                                            min = scanner.nextInt();
                                            scanner.nextLine();
                                            System.out.print("Batas atas: ");
                                            max = scanner.nextInt();
                                            scanner.nextLine();

                                            if (min > max) {
                                                throw new Exception();
                                            }
                                            else if (min < 0 || max < 0 || min > 20 || max > 20) {
                                                throw new Exception();
                                            }
                                            else {
                                                for (User wanderer : gm.filterWandererByLevel(min, max)) {
                                                    System.out.println(wanderer.toString());
                                                }
                                            }
                                            
                                        } catch (Exception e) {
                                            System.out.println("Input tidak valid. Monster tidak ditambahkan.");
                                            userValidInput = false;
                                        }
                                    }
                                    case 9 ->{
                                        System.out.println("Urutkan daftar quest");

                                        int pilihan = 0;
                                        String urutan = "";

                                        try {
                                            System.out.println("1. Berdasarkan tingkat kesulitan");
                                            System.out.println("2. Berdasarkan reward");
                                            System.out.print("Masukkan pilihan: ");
                                            pilihan = scanner.nextInt();
                                            scanner.nextLine();

                                            System.out.print("Masukkan order urutan (asc/desc): ");
                                            urutan = scanner.nextLine().trim();
                                            

                                            if (pilihan == 1) {
                                                for (Quest quest : gm.sortQuestByDifficulty(urutan.equals("asc"))) {
                                                    System.out.println(quest.toString());
                                                }
                                            }
                                            else if (pilihan == 2) {
                                                for (Quest quest : gm.sortQuestByReward(urutan.equals("asc"))) {
                                                    System.out.println(quest.toString());
                                                }
                                            }
                                            else {
                                                throw new Exception();
                                            }

                                        }
                                        catch (Exception e) {
                                            System.out.println("Input tidak valid.");
                                            userValidInput = false;
                                            scanner.nextLine();
                                        }
                                    }
                                    case 10 ->{
                                        System.out.println("Urutkan daftar wanderer");

                                        int pilihan =0;
                                        String urutan = "";

                                        try {
                                            System.out.println("1. Berdasarkan nama");
                                            System.out.println("2. Berdasarkan level");
                                            System.out.print("Masukkan pilihan: ");
                                            pilihan = scanner.nextInt();
                                            scanner.nextLine();

                                            System.out.print("Masukkan order urutan (asc/desc): ");
                                            urutan = scanner.nextLine().trim();
                                            

                                            if (pilihan == 1) {
                                                for (User wanderer : gm.sortWandererByName(urutan.equals("asc"))) {
                                                    System.out.println(wanderer.toString());
                                                }
                                            }
                                            else if (pilihan == 2) {
                                                for (User wanderer : gm.sortWandererByLevel(urutan.equals("asc"))) {
                                                    System.out.println(wanderer.toString());
                                                }
                                            }
                                            else {
                                                throw new Exception();
                                            }

                                        }
                                        catch (Exception e) {
                                            System.out.println("Input tidak valid.");
                                            userValidInput = false;
                                        }
                                    }
                                    case 11 -> {
                                        gm.advanceDay();
                                        System.out.println("Hari berganti menjadi hari ke-" + gm.getCurrentDay());
                                    }
                                    case 12 -> {
                                        boolean ioLoop = true;
                                        while (ioLoop) {
                                            System.out.println("\n=== Ekspor atau Impor Data ===");
                                            System.out.println("1. Ekspor (Output: csv dan txt)");
                                            System.out.println("2. Impor (Input: csv)");
                                            System.out.println("X. Kembali ke menu utama");
                                            System.out.print("Masukkan pilihan: ");
                                            String ioChoice = scanner.nextLine().trim();
                                        
                                            if (ioChoice.equalsIgnoreCase("x")) {
                                                ioLoop = false;
                                                System.out.println();
                                            } else {
                                                ReportGenerator reporter = new ReportGenerator(gm);
                                                try {
                                                    if (ioChoice.equals("1")) {
                                                        System.out.println("\nPilih data yang ingin diekspor:");
                                                        System.out.println("1. Quest");
                                                        System.out.println("2. Wanderer");
                                                        System.out.println("X. Kembali");
                                                        System.out.print("Masukkan pilihan: ");
                                                        String exportChoice = scanner.nextLine().trim();
                                                    
                                                        if (!exportChoice.equalsIgnoreCase("x")) {
                                                            String timestamp = java.time.Instant.now().toString();
                                                            if (exportChoice.equals("1")) {
                                                                String csvPath = "report_quests_" + timestamp + ".csv";
                                                                String txtPath = "report_quests_" + timestamp + ".txt";
                                                                reporter.exportToCsv(csvPath, AdminIOCsvMode.QUEST);
                                                                reporter.exportToTxt(txtPath, AdminIOCsvMode.QUEST);
                                                                System.out.println("\nFile disimpan ke " + csvPath);
                                                                System.out.println("File disimpan ke " + txtPath + "\n");
                                                            } else if (exportChoice.equals("2")) {
                                                                String csvPath = "report_wanderers_" + timestamp + ".csv";
                                                                String txtPath = "report_wanderers_" + timestamp + ".txt";
                                                                reporter.exportToCsv(csvPath, AdminIOCsvMode.WANDERER);
                                                                reporter.exportToTxt(txtPath, AdminIOCsvMode.WANDERER);
                                                                System.out.println("\nFile disimpan ke " + csvPath);
                                                                System.out.println("File disimpan ke " + txtPath + "\n");
                                                            }
                                                        }
                                                    } else if (ioChoice.equals("2")) {
                                                        System.out.println("\nKetik file yang ingin diimpor! Pastikan berada di satu root folder yang sama!");
                                                        System.out.print("Nama file (kosongkan untuk membatalkan): ");
                                                        String importFile = scanner.nextLine().trim();

                                                        if (!importFile.isEmpty()) {
                                                            AdminIOCsvMode mode = importFile.contains("quest") ? AdminIOCsvMode.QUEST : AdminIOCsvMode.WANDERER;
                                                            reporter.importFromCsv(importFile, mode);
                                                        }
                                                    }
                                                } catch (InvalidFileTypeException e) {
                                                    System.out.println("\nTerjadi error: InvalidFileTypeException, " + e.getMessage() + "\n");
                                                } catch (InvalidFormatException e) {
                                                    System.out.println("\nTerjadi error: InvalidFormatException, " + e.getMessage() + "\n");
                                                } catch (DataFileException e) {
                                                    if (e.getCause() instanceof DuplicateWandererException) {
                                                        System.out.println("\nTerjadi error: DuplicateWandererException, " + e.getMessage() + "\n");
                                                    } else {
                                                        System.out.println("\nTerjadi error: DataFileException, " + e.getMessage() + "\n");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    default -> System.out.println("Input tidak valid.");
                                }
                            }
                            else if (user instanceof Wanderer) {
                                Wanderer wanderer = (Wanderer) user;
                                showWandererMenu((wanderer));
                                try {
                                    userInput = scanner.nextInt();
                                    scanner.nextLine();
                                } catch (Exception e) {
                                    System.out.println("Input harus berupa integer");
                                    userValidInput = false;
                                    scanner.nextLine();
                                }

                                switch (userInput) {
                                    case 0 -> {
                                        userUILoopSwitch = false;
                                        System.out.println("Logout berhasil.\n");
                                    }
                                    case 1 -> System.out.println(user.toString());
                                    case 2 -> {
                                        for (Quest quest : gm.getQuests()) {
                                            System.out.println(quest.toString());
                                        }
                                    }
                                    case 3 -> {

                                        System.out.println("=== Filter Quest ===");
                                        String difficulty ="";

                                        try {
                                            System.out.print("Masukkan tingkat kesulitan quest (mudah, menengah, sulit): ");
                                            difficulty = scanner.nextLine().trim();

                                            if (difficulty.equals("mudah") || difficulty.equals("menengah") || difficulty.equals("sulit")) {
                                                for (Quest quest : gm.filterQuestByDifficulty(Difficulty.valueOf(difficulty))) {
                                                    System.out.println(quest.toString());
                                                }
                                            }
                                            else {
                                                throw new Exception();
                                            }
                                            
                                        } catch (Exception e) {
                                            System.out.println("Input tidak valid. Monster tidak ditambahkan.");
                                            userValidInput = false;
                                        }
                                    }
                                    case 4 -> {

                                        System.out.println("Urutkan daftar quest");

                                        int pilihan = 0;
                                        String urutan = "";

                                        try {
                                            System.out.println("1. Berdasarkan tingkat kesulitan");
                                            System.out.println("2. Berdasarkan reward");
                                            System.out.print("Masukkan pilihan: ");
                                            pilihan = scanner.nextInt();
                                            scanner.nextLine();

                                            System.out.print("Masukkan order urutan (asc/desc): ");
                                            urutan = scanner.nextLine().trim();
                                            

                                            if (pilihan == 1) {
                                                for (Quest quest : gm.sortQuestByDifficulty(urutan.equals("asc"))) {
                                                    System.out.println(quest.toString());
                                                }
                                            }
                                            else if (pilihan == 2) {
                                                for (Quest quest : gm.sortQuestByReward(urutan.equals("asc"))) {
                                                    System.out.println(quest.toString());
                                                }
                                            }
                                            else {
                                                throw new Exception();
                                            }

                                        }
                                        catch (Exception e) {
                                            System.out.println("Input tidak valid.");
                                            userValidInput = false;
                                            scanner.nextLine();
                                        }
                                    }
                                    case 5 -> {
                                        System.out.print("Masukkan ID Quest yang ingin diambil (atau 'X'/'x' untuk kembali): ");
                                        String id = scanner.nextLine().trim();

                                        if (id.equalsIgnoreCase("x")) {
                                            userUILoopSwitch = false;
                                            return;
                                        }
                                    
                                        if (gm.findQuestById(id) != null) {
                                            Quest quest = gm.findQuestById(id);
                                            try {
                                                wanderer.takeQuest(quest);
                                                BattleManager.simulateBattle(wanderer, quest, gm);
                                            } catch (InsufficientLevelException e) {
                                                System.out.println(e.getMessage());
                                            }
                                        } else {
                                            System.out.println("Quest tidak ditemukan!");
                                        }
                                    }
                                    case 6 -> {
                                        WandererExporter exporter = new WandererExporter(gm);
                                        String timestamp = java.time.Instant.now().toString();
                                        String txtPath = String.format("wanderer_%s_%s_%s.txt", wanderer.getUsername(), wanderer.getId(), timestamp);

                                        try {
                                            exporter.exportToTxt(txtPath, AdminIOCsvMode.WANDERER, wanderer);
                                            System.out.println("\nData diri disimpan di " + txtPath + "\n");
                                        } catch (Exception e) {
                                            System.out.println("\nTerjadi error saat mengekspor: " + e.getMessage() + "\n");
                                        }
                                    }
                                    default -> System.out.println("Input tidak valid.");
                                }

                            }
                            else {
                                userUILoopSwitch = false;
                                System.out.println("User tidak ditemukan atau password salah.");
                            }
                        }
                    }
                    case 2 -> {
                        loginLoopSwitch = false;
                        System.out.println("Terima kasih telah menggunakan BurhanQuest!");
                        System.out.println("Dibuat oleh: Alfarrel Ersya Balawa - 2506656406");
                    }
                    default -> System.out.println("Input tidak valid.");
                }
            }
        }
    }

    static void showLoginMenu() {
        System.out.print(String.format("=== Hari ke-%d ===\n" + //
                        "1. Login\n" + //
                        "2. Keluar dari program\n" + //
                        "Masukkan pilihan: ", gm.getCurrentDay()));
    }

    static void showAdminMenu(Admin admin) {
        System.out.print(String.format("\n=== Menu Admin (Hari ke-%d) ===\n" + //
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
                        "12. Ekspor atau impor data\n" + //
                        "0. Keluar\n" + //
                        "Masukkan pilihan: ",gm.getCurrentDay()));
    }

    static void showWandererMenu(Wanderer wanderer) {
        System.out.print(String.format("\n=== Menu Pengembara: %s (Hari ke-%d) ===\n" + //
                        "1. Lihat data diri\n" + //
                        "2. Lihat daftar quest\n" + //
                        "3. Filter daftar quest\n" + //
                        "4. Tampilkan daftar quest terurut\n" + //
                        "5. Ambil quest\n" + //
                        "6. Ekspor data diri\n" + //
                        "0. Keluar\n" + //
                        "Masukkan pilihan: ", wanderer.getName(), gm.getCurrentDay()));
    }
}