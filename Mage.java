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
        if (this.overcharged == false) {
            this.overcharged = true;
        }
        else {
            this.overcharged = false;
        }
    }

    @Override
    public double modifyDamageDealt(double baseDamage) {

        if (this.overcharged) {
            baseDamage *= 2;
            this.usedBurstThisTurn = true;
            this.overcharged = false;
            return baseDamage;
        }
        return max(1, baseDamage-super.getCurrentTarget().getDefense()) * (1+super.getCurrentMultiplier());
    }

    @Override
    public void onTurnEnd(int result) {
        if (this.overcharged == false) {
            System.out.println("[MAGE] Mana terkumpul! Overcharge untuk serangan berikutnya.");
        }
        else {
            System.out.println("[MAGE] Arcane burst aktif!");
        }
    }

    @Override
    public void resetBattleState() {
        this.overcharged = false;
        this.usedBurstThisTurn = false;
        super.resetBattleState();
    }
}
