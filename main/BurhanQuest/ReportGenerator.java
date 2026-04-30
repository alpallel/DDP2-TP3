package main.BurhanQuest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReportGenerator implements DataExportable, DataImportable {
    private GameManager gameManager;

    public ReportGenerator(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    @Override
    public void exportToCsv(String path, AdminIOCsvMode mode) throws DataFileException {
        DataFileWriter writer = DataFileWriter.forCsv(path);
        if (mode == AdminIOCsvMode.QUEST) {
            writer.writeRow(Arrays.asList("id", "name", "description", "difficulty", "type", "monster_name", "minimum_level", "status"));
            for (Quest quest : gameManager.getQuests()) {
                writer.writeRow(Arrays.asList(
                    quest.getId(), quest.getName(), quest.getDescription(), quest.getDifficulty().getDisplayName(),
                    quest.getQuestType(), quest.getMonster().getName(), String.valueOf(quest.getMinLevel()),
                    quest.getStatus().getDisplayName()
                ));
            }
        } else {
            writer.writeRow(Arrays.asList("id", "name", "username", "level", "exp", "coins", "current_hp", "max_hp", "attack", "defense"));
            for (User user : gameManager.getWanderers()) {
                Wanderer wanderer = (Wanderer) user;
                writer.writeRow(Arrays.asList(
                    wanderer.getId(), wanderer.getName(), wanderer.getUsername(), String.valueOf(wanderer.getLevel()),
                    String.valueOf(wanderer.getExp()), String.valueOf(wanderer.getCoins()), Wanderer.fmt(wanderer.getCurrentHp()),
                    Wanderer.fmt(wanderer.getMaxHp()), Wanderer.fmt(wanderer.getAttackPower()), Wanderer.fmt(wanderer.getDefense())
                ));
            }
        }
        writer.close();
    }

    @Override
    public void exportToTxt(String path, AdminIOCsvMode mode) throws DataFileException {
        DataFileWriter writer = DataFileWriter.forTxt(path);
        if (mode == AdminIOCsvMode.QUEST) {
            writer.writeHeader(Arrays.asList("ID Quest", "Nama Quest", "Deskripsi", "Kesulitan", "Tipe", "Monster", "Min. Lv", "Status"));
            for (Quest quest : gameManager.getQuests()) {
                writer.writeRow(Arrays.asList(
                    quest.getId(), quest.getName(), quest.getDescription(), quest.getDifficulty().getDisplayName(),
                    quest.getQuestType(), quest.getMonster().getName(), String.valueOf(quest.getMinLevel()),
                    quest.getStatus().getDisplayName()
                ));
            }
            writer.writeSeparator(8);
        } else {
            writer.writeHeader(Arrays.asList("ID", "Nama", "Username", "Level", "Exp", "Koin", "HP Saat Ini", "HP Maksimal", "Attack", "Defense"));
            for (User user : gameManager.getWanderers()) {
                Wanderer wanderer = (Wanderer) user;
                writer.writeRow(Arrays.asList(
                    wanderer.getId(), wanderer.getName(), wanderer.getUsername(), String.valueOf(wanderer.getLevel()),
                    String.valueOf(wanderer.getExp()), String.valueOf(wanderer.getCoins()), Wanderer.fmt(wanderer.getCurrentHp()),
                    Wanderer.fmt(wanderer.getMaxHp()), Wanderer.fmt(wanderer.getAttackPower()), Wanderer.fmt(wanderer.getDefense())
                ));
            }
            writer.writeSeparator(10);
        }
        writer.close();
    }

@Override
    public void importFromCsv(String path, AdminIOCsvMode mode) throws DataFileException {
        DataFileReader reader = new DataFileReader(path);
        List<String> headers = reader.readNext();
        if (headers == null) throw new InvalidFormatException("Data kosong");

        List<List<String>> allRows = new ArrayList<>();
        List<String> row;
        while ((row = reader.readNext()) != null) {
            allRows.add(row);
        }
        reader.close();

        System.out.println("\nData yang akan disimpan:\n");
        printTableToConsole(headers, allRows);

        for (List<String> row2 : allRows) {
            if (mode == AdminIOCsvMode.QUEST) {
                if (row2.size() < 4) throw new InvalidFormatException("Kolom tidak sesuai");
                String name = row2.get(0);
                String desc = row2.get(1);
                Difficulty diff = Difficulty.fromString(row2.get(2));
                Monster monster = gameManager.findMonsterByName(row2.get(3));
                if (monster == null) throw new InvalidFormatException("Monster tidak ditemukan");
                
                String type = "regular";
                if (row2.size() > 4)
                    type = row2.get(4).toLowerCase();

                int bonusExp = 0;
                if (row2.size() > 5 && type.equals("bounty"))
                    bonusExp = Integer.parseInt(row2.get(5));

                int bonusCoin = 0;
                if (row2.size() > 6 && type.equals("bounty"))
                    bonusCoin = Integer.parseInt(row2.get(6));

                int id = gameManager.nextQuestId();
                Quest quest;
                if (type.equals("daily")) {
                    quest = new DailyQuest(id, name, desc, diff, monster);
                } else if (type.equals("bounty")) {
                    quest = new BountyQuest(id, name, desc, diff, monster, bonusExp, bonusCoin);
                } else {
                    quest = new RegularQuest(id, name, desc, diff, monster);
                }
                gameManager.addQuest(quest);

            } else {
                if (row2.size() < 6)
                    throw new InvalidFormatException("Kolom tidak sesuai");
                String name = row2.get(0);
                String username = row2.get(1);
                String password = row2.get(2);
                
                double maxHp = 1;
                try { maxHp = Double.parseDouble(row2.get(3)); } catch(Exception ignored) {}
                if (maxHp <= 0) maxHp = 1;
                
                double atk = Double.parseDouble(row2.get(4));
                double def = Double.parseDouble(row2.get(5));
                
                String job = "novice";
                if (row2.size() > 6)
                    job = row2.get(6).toLowerCase();

                try {
                    if (gameManager.isUsernameTaken(username)) {
                        throw new DuplicateWandererException(username); // Username dikirim ke exception
                    }

                    int id = gameManager.nextWandererId() + 1; // Menyesuaikan ID agar tidak nabrak
                    Wanderer wanderer;

                    // Di Java, komparasi String wajib menggunakan .equals()
                    if (job.equals("mage"))
                        wanderer = new Mage(id, name, username, password, maxHp, atk, def);
                    else if (job.equals("tank"))
                        wanderer = new Tank(id, name, username, password, maxHp, atk, def);
                    else if (job.equals("fighter"))
                        wanderer = new Fighter(id, name, username, password, maxHp, atk, def);
                    else if (job.equals("assassin"))
                        wanderer = new Assassin(id, name, username, password, maxHp, atk, def);
                    else if (job.equals("support"))
                        wanderer = new Support(id, name, username, password, maxHp, atk, def);
                    else
                        wanderer = new Wanderer(id, name, username, password, maxHp, atk, def);

                    gameManager.addWanderer(wanderer);

                } catch (DuplicateWandererException e) {
                    // Membungkus DuplicateWandererException menjadi DataFileException
                    throw new DataFileException("duplikasi wanderer terdeteksi:\n" + e.getMessage(), e);
                }
            }
        }
        System.out.println("\nData berhasil disimpan!");
    }

    private void printTableToConsole(List<String> headers, List<List<String>> rows) {
        StringBuilder sb = new StringBuilder("+");
        for (int i = 0; i < headers.size(); i++) sb.append("-".repeat(20)).append("+");
        String separator = sb.toString();

        System.out.println(separator);
        System.out.print("|");
        for (String header : headers) System.out.printf(" %-18s |", header);
        System.out.println("\n" + separator);

        for (List<String> row : rows) {
            System.out.print("|");
            for (String c : row) System.out.printf(" %-18s |", c);
            System.out.println();
        }
        System.out.println(separator);
    }
}
