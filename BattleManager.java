public class BattleManager {

    public static void simulateBattle(Wanderer wanderer, Quest quest) {
        quest.getMonster().resetBattleState();
        double initialWandererHP = wanderer.getCurrentHp();

        quest.getMonster().resetHp();

        System.out.println("=== Battle Dimulai ===\n" + //
                            wanderer.getCombatInfo() + "\n" + //
                            "vs\n" + //
                            quest.getMonster().getCombatInfo() + "\n" + //
                            "Quest: " + quest.getName() + " (" + quest.getDifficulty().getDisplayName() + ")");

        double multiplier_offset = 0; // menggunakan multiplier offset daripada multiplier murni secara langsung karena hanya ada 1 variable multiplier
        if (quest.getDifficulty().getDisplayName().equals("sulit")){
            multiplier_offset = -0.25;
        }
        else if (quest.getDifficulty().getDisplayName().equals("menengah")){
            multiplier_offset = 0;
        }
        else if (quest.getDifficulty().getDisplayName().equals("mudah")){
            multiplier_offset = 0.25;
        }

        wanderer.setBattleContext(quest.getMonster(), multiplier_offset);

        // TODO: loop battle turn by turn
        int turn = 0;
        double totalDamageDealt = 0;
        double totalDamageTaken = 0;
        while (wanderer.getCurrentHp() > 0 && quest.getMonster().getCurrentHp() > 0) {
            System.out.println("--- Turn "+turn+" ---");
            
            double damageDealt = wanderer.modifyDamageDealt(wanderer.getAttackPower());
            double damageTaken = wanderer.modifyDamageTaken(quest.getMonster().getAttackPower());
            
            if (turn % 2 == 0){ // giliran wanderer nyerang
                wanderer.onTurnStart();
                System.out.println(String.format("%s menyerang %s!", wanderer.getName(), quest.getMonster().getName()));
                quest.getMonster().takeDamage(damageDealt);
                System.out.println(String.format("Damage ke %s: %.2f (atk x %.2f)", quest.getMonster().getName(), damageDealt, 1+wanderer.getCurrentMultiplier()));
                wanderer.onTurnEnd(turn);
                System.out.println(String.format("%s HP: %.2f/%.2f", quest.getMonster().getName(), quest.getMonster().getCurrentHp(), quest.getMonster().getMaxHp()));
            }
            else{ // giliran monster nyerang
                quest.getMonster().onTurnStart();
                wanderer.onMonsterTurnStart();
                System.out.println(String.format("%s menyerang %s!", quest.getMonster().getName(), wanderer.getName()));
                wanderer.takeDamage(damageTaken);
                System.out.println(String.format("Damage ke %s: %.2f (atk x %.2f)", wanderer.getName(), damageTaken, 1-wanderer.getCurrentMultiplier()));
                System.out.println(String.format("%s HP: %.2f/%.2f", wanderer.getName(), wanderer.getCurrentHp(), wanderer.getMaxHp()));
            }
            turn += 1;
            totalDamageDealt += damageDealt;
            totalDamageTaken += damageTaken;
        }
        // TODO: handle hasil battle
        System.out.println("=== Battle Selesai ===");
        String hasil = "";
        if (wanderer.getCurrentHp() > 0) {
            int totalExp = quest.getExpReward() + quest.getBonusExp();
            int totalCoin = quest.getCoinReward() + quest.getBonusCoin();

            System.out.println(String.format("%s menang!", wanderer.getName()));
            System.out.println(String.format("%s mendapat %d exp dan %d koin!", wanderer.getName(), totalExp, totalCoin));
            wanderer.addExp(totalExp);
            wanderer.addCoins(totalCoin);
            wanderer.resetBattleState();

            hasil = "Menang";

        } else {
            System.out.println(String.format("%s kalah!", wanderer.getName()));
            System.out.println("HP dipulihkan ke kondisi sebelum battle");
            wanderer.setCurrentHp(initialWandererHP);
            wanderer.resetBattleState();
            quest.getMonster().resetBattleState();
            quest.resetToAvailable();

            hasil = "Kalah";
        }

        System.out.println("=== Battle Summary ===");
        System.out.println("Total turn: " + turn);
        System.out.println(String.format("Total damage yang diberikan %s: %.2f", wanderer.getName(), totalDamageDealt));
        System.out.println(String.format("Total damage yang diterima %s: %.2f", wanderer.getName(), totalDamageTaken));
        System.out.println("Hasil akhir: "+hasil);
    }
}