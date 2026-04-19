public class Wanderer extends User implements Combatant {
    private String id;
    private int level;
    private int exp;
    private int coins;
    private double currentHp;
    private double maxHp;
    private double attack;
    private double defense;
    private Monster currentTarget;
    private double currentMultiplier;
    private String customDamageNote;

    public Wanderer(int idNumber, String name, String username,
                    String password, double maxHp, double attack, double defense) {
        super(name, username, password);

        this.id = idNumber+""; // Konversi int ke String dengan menambahkan int dengan string kosong
        this.level = 0;
        this.exp = 0;
        this.coins = 0;
        this.currentHp = maxHp;
        this.maxHp = maxHp;
        this.attack = attack;
        this.defense = defense;
    }

    public boolean canTakeQuest(Difficulty difficulty) {
        // TODO
        return false;
    }

    public void addExp(int amount) {
        // TODO
    }

    public void addCoins(int amount) {
        // TODO
    }

    public int getNextLevelExp(int currentLevel) {
        // TODO: rekursif
        return 0;
    }

    public void setCurrentHp(double hp) {
        // TODO
    }

    public double getCurrentHp() {
        // TODO
        return 0;

    }
    
    void setBattleContext(Monster target, double multiplier) {
        // TODO
    }

    Monster getCurrentTarget() {
        // TODO
        return null;
    }

    double getCurrentMultiplier() {
        // TODO
        return 0;
    }

    void setCustomDamageNote(String customDamageNote) {
        // TODO
    }

    String consumeCustomDamageNote() {
        // TODO
        return null;
    }

    @Override
    public String getWelcomeMessage() {
        // TODO
        return null;
    }

    // Implementasi Combatant
    @Override
    public String getName() { return null; }

    @Override
    public double getAttackPower() { return 0; }

    @Override
    public double getDefense() { return 0; }

    @Override
    public void takeDamage(double damage) {
        // TODO
    }

    // Implementasi mekanisme pertempuran
    public void onTurnStart() {
    }

    public double modifyDamageDealt(double baseDamage) {
        // TODO
        return 0;
    }

    public double modifyDamageTaken(double incomingDamage) {
        // TODO
        return 0;
    }

    public void onTurnEnd(int result) {
    }

    public void resetBattleState() {
        // TODO
    }


    @Override
    public boolean isDefeated() { return false; }

    @Override
    public String getCombatInfo() { return null; }

    @Override
    public String toString() {
        return String.format("""
                ID Pengembara: %s\n
                Nama Pengembara: %s\n
                Username: %s\n
                Level Pengembara: %d\n
                Exp Pengembara: %d poin exp\n
                Koin Didapatkan: %d koin\n
                HP: %d/%d\n
                Attack: %.2f | Defense: %.2f
                """, this.id, super.getName(), super.getUsername(), this.level, this.exp, this.coins, this.currentHp, this.maxHp, this.attack, this.defense);
    }
}