package main.BurhanQuest;
// Quest.java
public abstract class Quest implements Completable {
    private String id;
    private String name;
    private String description;
    private Difficulty difficulty;
    private Monster monster;
    private int minLevel;
    private QuestStatus status;

    public Quest(int idNumber, String name, String description, Difficulty difficulty, Monster monster) {
        this.id = idNumber+"";
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.monster = monster;
        this.minLevel = difficulty.getMinWandererLevel();
        this.status = QuestStatus.TERSEDIA;
    }

    public abstract String getQuestType();

    public int getExpReward() {
        return this.monster.getExpReward();
    }

    public int getCoinReward() {
        return this.monster.getCoinReward();
    }

    protected int getBonusExp() { return 0; }
    protected int getBonusCoin() { return 0; }

    @Override
    public boolean isCompletable() { return false; }

    @Override
    public void complete() {
        this.status = QuestStatus.SELESAI;
    }

    public void resetToAvailable() {
        this.status = QuestStatus.TERSEDIA;
    }

    public String getId() { return this.id; }
    public String getName() { return this.name; }
    public Difficulty getDifficulty() { return this.difficulty; }
    public Monster getMonster() { return this.monster; }
    public int getMinLevel() { return this.minLevel; }
    public QuestStatus getStatus() { return this.status; }

    @Override
    public String toString() {
        return  String.format("ID Quest: %s\n" + //
                "Nama Quest: %s\n" + //
                "Tipe Quest: %s\n" + //
                "Deskripsi Quest: %s\n" + //
                "Tingkat Kesulitan: %s\n" + //
                "Monster: %s\n" + //
                "Level Minimum: %d\n" + //
                "Reward Koin: %d\n" + //
                "Reward Exp: %d\n" + //
                "Status: %s", this.id, this.name, this.getQuestType(), this.description, this.difficulty.getDisplayName(), this.monster.getName(), this.minLevel, this.getCoinReward(), this.getExpReward(), this.status.getDisplayName());
    }

    public boolean isAvailable() {
        if (this.status == QuestStatus.TERSEDIA) {
            return true;
        }
        return false;
    }

    public void reset(){}

    public String getDescription() {
        return this.description;
    }

    
}