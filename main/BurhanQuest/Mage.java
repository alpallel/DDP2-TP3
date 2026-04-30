package main.BurhanQuest;
public class Mage extends Wanderer {
    private boolean overcharged;
    private boolean usedBurstThisTurn;

    public Mage(int idNumber, String name, String username,
                String password, double  maxHp, double  attack, double  defense) {
        super(idNumber, name, username, password, maxHp, attack, defense);
        this.overcharged = false;
        this.usedBurstThisTurn = false;
    }

    @Override
    public void onTurnStart() {
    }

    @Override
    public double modifyDamageDealt(double baseDamage) {
        if (this.overcharged) {
            baseDamage *= 2;
        }
        return max(1, baseDamage - super.getCurrentTarget().getDefense()) * (1 + super.getCurrentMultiplier());
    }

    @Override
    public void onTurnEnd(int result) {
        if (this.overcharged) {
            System.out.println("[MAGE] Arcane burst aktif!");
            this.overcharged = false;
        }
        else {
            this.overcharged = true;
            System.out.println("[MAGE] Mana terkumpul! Overcharge untuk serangan berikutnya.");
        }
    }

    @Override
    public void resetBattleState() {
        this.overcharged = false;
        super.resetBattleState();
    }
}
