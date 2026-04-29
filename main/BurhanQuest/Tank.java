package main.BurhanQuest;
public class Tank extends Wanderer {
    public Tank(int idNumber, String name, String username,
                String password, double  maxHp, double  attack, double  defense) {
        super(idNumber, name, username, password, maxHp, attack, defense);
    }

    @Override
    public double modifyDamageTaken(double incomingDamage) {
        // TODO: kasih output teksnya
        incomingDamage = max(1, incomingDamage-super.getDefense()) * (1-super.getCurrentMultiplier());
        if (super.getCurrentHp() <= (super.getMaxHp()*30)/100) {
            incomingDamage *= 0.5;
        }
        return incomingDamage;
    }

    @Override
    public void onMonsterTurnStart() {
        if (super.getCurrentHp() <= (super.getMaxHp()*30)/100) {
            System.out.println("[TANK] Shield menyala! Damage terpotong 50%");
        }
    }
}