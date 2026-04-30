package main.BurhanQuest;
public class BountyQuest extends Quest implements Rewardable {
    private int bonusExp;
    private int bonusCoin;

    public BountyQuest(int idNumber, String name, String description, Difficulty difficulty, Monster monster, int bonusExp, int bonusCoin) {
        super(idNumber, name, description, difficulty, monster);
        
        this.bonusCoin = bonusCoin;
        this.bonusExp = bonusExp;
    }

    @Override
    public String getQuestType() {
        return "Bounty";
    }

    @Override
    public int getBonusExp() { return this.bonusExp; }
    
    @Override
    public int getBonusCoin() { return this.bonusCoin; }

    @Override
    public String toString() {
        return super.toString() + String.format("\nBonus Exp: %d\nBonus Koin: %d", this.bonusExp, this.bonusCoin);
    }
}