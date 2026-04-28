public class Support extends Wanderer {
    public Support(int idNumber, String name, String username,
                   String password, double  maxHp, double  attack, double  defense) {
        super(idNumber, name, username, password, maxHp, attack, defense);
    }

    @Override
    public void onTurnStart() {
        double hpBefore = super.getCurrentHp();
        super.setCurrentHp(super.getCurrentHp() + (getMaxHp() * (1/10)));

        System.out.println(super.getName()+ " memulihkan "+(super.getCurrentHp()-hpBefore)+" HP!");
    }
}