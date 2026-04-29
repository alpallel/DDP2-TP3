package main.BurhanQuest;
public class Assassin extends Wanderer {
    boolean trigeredBleed = false;
    boolean monsterBleeding = false;

    public Assassin(int idNumber, String name, String username,
                    String password, double  maxHp, double  attack, double  defense) {
        super(idNumber, name, username, password, maxHp, attack, defense);
    }

    @Override
    public double modifyDamageDealt(double baseDamage) {

        Monster target = super.getCurrentTarget();
        if (Math.random()*2 < 1 && trigeredBleed == false) {
            target.applyBleed(super.getUsername(), (int) (super.getAttackPower() * 0.2));
            trigeredBleed = true;
        }

        return max(1, baseDamage-super.getCurrentTarget().getDefense()) * (1+super.getCurrentMultiplier());
    }

    @Override
    public void onTurnEnd(int result) {
        if (trigeredBleed) {
            System.out.println("[ASSASSIN] "+super.getCurrentTarget().getName()+" terkena bleed!");
        }
    }

    @Override
    public void onMonsterTurnStart() {
        if (monsterBleeding) {
            System.out.println("[ASSASSIN] "+super.getCurrentTarget().getName()+ " terkena bleed!");
        }
    }

    @Override
    public void onTurnStart() {
        if (trigeredBleed) {
            System.out.println("[ASSASSIN] "+super.getCurrentTarget().getName()+" terkena bleed!");
            trigeredBleed = false;
            monsterBleeding = true;
        }
        else if (monsterBleeding) {
            System.out.println("[ASSASSIN] " + super.getCurrentTarget().getName() + " menerima " + (int) (super.getAttackPower() * 0.2) + " damage dari bleed!");
            monsterBleeding = false;
        }
    }
}
