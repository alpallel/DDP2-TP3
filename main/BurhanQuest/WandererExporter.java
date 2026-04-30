package main.BurhanQuest;
public class WandererExporter {
    private GameManager gameManager;

    public WandererExporter(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    public void exportToTxt(String path, AdminIOCsvMode mode, Wanderer w) throws DataFileException {
        if (mode == AdminIOCsvMode.QUEST) {
            throw new InvalidFormatException("Mode salah");
        }
        
        DataFileWriter writer = DataFileWriter.forTxt(path);
        writer.writeRaw("========================================");
        writer.writeRaw("         LAPORAN DATA PENGEMBARA        ");
        writer.writeRaw("========================================");
        writer.writeRaw(String.format("%-15s: %s", "ID Pengembara", w.getId()));
        writer.writeRaw(String.format("%-15s: %s", "Nama", w.getName()));
        writer.writeRaw(String.format("%-15s: %s", "Username", w.getUsername()));
        writer.writeRaw(String.format("%-15s: %s", "Job", w.getJobName().substring(0, 1).toUpperCase() + w.getJobName().substring(1)));
        writer.writeRaw(String.format("%-15s: %s", "Level", w.getLevel()));
        writer.writeRaw(String.format("%-15s: %s poin exp", "Exp", w.getExp()));
        writer.writeRaw(String.format("%-15s: %s koin", "Koin", w.getCoins()));
        writer.writeRaw(String.format("%-15s: %s/%s", "HP", Wanderer.fmt(w.getCurrentHp()), Wanderer.fmt(w.getMaxHp())));
        writer.writeRaw(String.format("%-15s: %s", "Attack", Wanderer.fmt(w.getAttackPower())));
        writer.writeRaw(String.format("%-15s: %s", "Defense", Wanderer.fmt(w.getDefense())));
        writer.writeRaw("----------------------------------------");
        writer.writeRaw("Riwayat Quest  :");
        
        for (String record : w.getQuestHistory()) {
            writer.writeRaw("  " + record);
        }
        writer.writeRaw("========================================");
        writer.close();

        // pls formatting nyebelin asli
    }
}
