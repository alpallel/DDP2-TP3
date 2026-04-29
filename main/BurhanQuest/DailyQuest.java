package main.BurhanQuest;
public class DailyQuest extends Quest implements Repeatable {
    private int timesCompleted;

    public DailyQuest(int idNumber, String name, String description, Difficulty difficulty, Monster monster) {
        super(idNumber, name, description, difficulty, monster);
        
        this.timesCompleted = 0;
    }

    @Override
    public String getQuestType() {
        return "Daily";
    }

    @Override
    public void complete() {
        this.timesCompleted += 1;
    }

    @Override
    public void reset() {
        super.resetToAvailable();
        this.timesCompleted = 0;
    }

    @Override
    public int getTimesCompleted() { return this.timesCompleted; }

    @Override
    protected int getBonusExp() {
        return super.getBonusExp();
    }

    @Override
    public String toString() {
        return super.toString() + String.format("\nTimes Completed: %d", this.timesCompleted);
    }
}