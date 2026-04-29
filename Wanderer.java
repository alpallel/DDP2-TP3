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

        this.id = "P" + idNumber;
        this.level = 1;
        this.exp = 0;
        this.coins = 0;
        this.currentHp = maxHp;
        this.maxHp = maxHp;
        this.attack = attack;
        this.defense = defense;
    }

    public boolean canTakeQuest(Difficulty difficulty) {
        if (this.level >= difficulty.getMinWandererLevel()) {
            return true;
        }
        return false;
    }

    public void addExp(int amount) {
        this.exp += amount;
    }

    public void addCoins(int amount) {
        this.coins += amount;
    }

    public int getNextLevelExp(int currentLevel) {
        // TODO: rekursif
        return 0;
    }

    public void setCurrentHp(double hp) {
        this.currentHp = hp;
    }

    public double getCurrentHp() {
        return this.currentHp;
    }

    public double getMaxHp(){
        return this.maxHp;
    }
    
    void setBattleContext(Monster target, double multiplier) {
        this.currentTarget = target;
        this.currentMultiplier = multiplier;
    }

    Monster getCurrentTarget() {
        return this.currentTarget;
    }

    double getCurrentMultiplier() {
        return this.currentMultiplier;
    }

    void setCustomDamageNote(String customDamageNote) {
        this.customDamageNote = customDamageNote;
    }

    String consumeCustomDamageNote() {
        return null;
    }

    @Override
    public String getWelcomeMessage() {
        return "Login berhasil! selamat datang, "+super.getName()+".";
    }

    // Implementasi Combatant
    @Override
    public String getName() { return super.getName(); }

    @Override
    public double getAttackPower() { return this.attack; }

    @Override
    public double getDefense() { return this.defense; }

    @Override
    public void takeDamage(double damage) {
        this.currentHp -= damage;
        if (this.currentHp <= 0) {
            this.currentHp = 0;
        }
    }

    // Implementasi mekanisme pertempuran
    public void onTurnStart() {
    }

    public double modifyDamageDealt(double baseDamage) {
        return max(1, baseDamage-this.currentTarget.getDefense()) * (1+this.currentMultiplier);
    }

    public double modifyDamageTaken(double incomingDamage) {
        return max(1, incomingDamage-this.defense) * (1-this.currentMultiplier);
    }

    public void onTurnEnd(int result) {
    }

    public void resetBattleState() {
        this.currentTarget = null;
    }


    @Override
    public boolean isDefeated() { return this.currentHp <= 0; }

    @Override
    public String getCombatInfo() {
        return String.format("%s | HP: %.2f/%.2f | ATK: %.2f | DEF: %.2f", this.getName(), this.currentHp, this.maxHp, this.attack, this.defense);
    }

    @Override
    public String toString() {
        return String.format("""
                            ID Pengembara: %s
                            Nama Pengembara: %s
                            Username: %s
                            Level Pengembara: %d
                            Exp Pengembara: %d poin exp
                            Koin Didapatkan: %d koin
                            HP: %.0f/%.0f
                            Attack: %.2f | Defense: %.2f
                            """, this.id, super.getName(), super.getUsername(), this.level, this.exp, this.coins, this.currentHp, this.maxHp, this.attack, this.defense);
    }

    public static double max(double a, double b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    public int getLevel() { return this.level; }

    public String getJobName() {
        return this.getClass().getSimpleName().toLowerCase();
    }

    public void onMonsterTurnStart() {}

    public void takeQuest(Quest quest) throws InsufficientLevelException {
        if (!this.canTakeQuest(quest.getDifficulty())) {
            throw new InsufficientLevelException("Level pengembara tidak mencukupi");
        }
    }

    @Override
    public String getActorName() {
        return "Pengembara (" + getJobName().toUpperCase() + "): " + super.getName();
    }
}