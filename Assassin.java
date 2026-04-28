public class Assassin extends Wanderer {
    public Assassin(int idNumber, String name, String username,
                    String password, double  maxHp, double  attack, double  defense) {
        super(idNumber, name, username, password, maxHp, attack, defense);
    }

    @Override
    public double modifyDamageDealt(double baseDamage) {

        Monster target = super.getCurrentTarget();
        if (Math.random()*2 < 1) {
            target.applyBleed(super.getUsername(), (int) super.getAttackPower()*(2/10));
        }

        return max(1, baseDamage-super.getCurrentTarget().getDefense()) * (1+super.getCurrentMultiplier());
    }

}
