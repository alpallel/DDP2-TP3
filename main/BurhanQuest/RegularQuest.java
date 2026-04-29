package main.BurhanQuest;
public class RegularQuest extends Quest {

    public RegularQuest(int idNumber, String name, String description, Difficulty difficulty, Monster monster) {
        super(idNumber, name, description, difficulty, monster);
    }

    @Override
    public String getQuestType() {
        return "Regular";
    }

    @Override
    public String toString() {
        return super.toString();
    }
}