public class Fighter extends Wanderer {
    private int furyStacks;

    public Fighter(int idNumber, String name, String username, String password, double  maxHp, double attack, double defense) {
        super(idNumber, name, username, password, maxHp, attack, defense);
        this.furyStacks = 0;
    }

    @Override
    public double modifyDamageDealt(double baseDamage) {
        return max(1, (baseDamage-super.getCurrentTarget().getDefense()) * (1+super.getCurrentMultiplier()) + (this.furyStacks * 0.1));
    }

    @Override
    public void onTurnEnd(int result) {
        this.furyStacks++;

        if (this.furyStacks >= 3) {
            this.furyStacks = 0;
        }

        System.out.println("[FIGHTER] Stacks bertambah!");
    }

    @Override
    public void resetBattleState() {
        this.furyStacks = 0;
        super.resetBattleState();
    }

    @Override
    public void onTurnStart() {
        if (this.furyStacks == 1) {
            System.out.println("[FIGHTER]: Fury stacks (I) aktif, Damage bertambah sebesar 10% ATK!");
        }
        else if (this.furyStacks == 2){
            System.out.println("[FIGHTER]: Fury stacks (II) aktif, Damage bertambah sebesar 20% ATK!");
        }
        else if (this.furyStacks == 3){
            System.out.println("[FIGHTER]: Fury stacks (III) aktif, Damage bertambah sebesar 30% ATK!");
        }
    }
}
