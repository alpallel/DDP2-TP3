package main.BurhanQuest;
public class Monster implements Combatant {
    private String monsterId;
    private String name;
    private double  maxHp;
    private double  currentHp;
    private double  attackPower;
    private double  defense;
    private int expReward;
    private int coinReward;
    private boolean bleeding;
    private int bleedDamage;
    private String bleedSourceName;

    public Monster(int idNumber, String name, double  maxHp, double  attackPower, double  defense, int expReward, int coinReward) {
        this.monsterId = idNumber+"";
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.attackPower = attackPower;
        this.defense = defense;
        this.expReward = expReward;
        this.coinReward = coinReward;
        this.bleeding = false;
        this.bleedDamage = 0;
        this.bleedSourceName = "";
    }

    public String getMonsterId() { return this.monsterId; }
    public int getExpReward() { return this.expReward; }
    public int getCoinReward() { return this.coinReward; }

    public void resetHp() {
        this.currentHp = this.maxHp;
    }

    void applyBleed(String sourceName, int bleedDamage) {
        this.bleeding = true;
        this.bleedDamage = bleedDamage;
        this.bleedSourceName = sourceName;
    }

    public void onTurnStart() {
        if (this.bleeding) {
            this.currentHp -= this.bleedDamage;
            if (this.currentHp <= 0) {
                this.currentHp = 0;
            }
        }
    }

    public void resetBattleState() {
        this.bleeding = false;
        this.bleedDamage = 0;
        this.bleedSourceName = "";
    }

    // Implementasi Combatant
    @Override
    public String getName() { return this.name; }

    @Override
    public double getAttackPower() { return this.attackPower; }

    @Override
    public double getDefense() { return this.defense; }

    @Override
    public void takeDamage(double damage) {
        this.currentHp -= damage;
        if (this.currentHp <= 0) {
            this.currentHp = 0;
        }
    }

    @Override
    public boolean isDefeated() {
        if (this.currentHp <= 0) {
            return true;
        }
        return false;
    }

    @Override
    public String getCombatInfo() {
        return String.format("%s | HP: %s/%s | ATK: %s | DEF: %s", 
            this.name, fmt(this.currentHp), fmt(this.maxHp), fmt(this.attackPower), fmt(this.defense));
    }

    @Override
    public String toString() {
        return String.format("""
                ID Monster: %s
                Nama Monster: %s
                HP Maksimal: %s
                Attack Power: %s
                Defense: %s
                Reward Exp: %d
                Reward Koin: %d
                """,
                this.monsterId, this.name, fmt(this.maxHp), fmt(this.attackPower), fmt(this.defense), this.expReward, this.coinReward);
    }

    public double getCurrentHp() { return this.currentHp; }

    public double getMaxHp() { return this.maxHp; }

    public static String fmt(double d) {
        if (d == (long) d) {
            return String.format("%d", (long) d);
        }
        else {
            return String.format("%s", d);
        }
    }
}