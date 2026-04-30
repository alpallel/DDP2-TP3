package main.BurhanQuest;
public class BattleManager {
    
    
    public static void simulateBattle(Wanderer wanderer, Quest quest, GameManager gm) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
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

        int turn = 1; // Start at Turn 1
        double totalDamageDealt = 0;
        double totalDamageTaken = 0;
            
        while (wanderer.getCurrentHp() > 0 && quest.getMonster().getCurrentHp() > 0) {
            System.out.println("--- Turn "+turn+" ---");
            
            double damageDealt = wanderer.modifyDamageDealt(wanderer.getAttackPower());
            double damageTaken = wanderer.modifyDamageTaken(quest.getMonster().getAttackPower());
            
            if (turn % 2 != 0) { // Giliran Wanderer (Turn 1, 3, 5)
                wanderer.onTurnStart();
                System.out.println(String.format("%s menyerang %s!", wanderer.getName(), quest.getMonster().getName()));
                quest.getMonster().takeDamage(damageDealt);
                System.out.println(String.format("Damage ke %s: %s (atk x%s)", quest.getMonster().getName(), fmt(damageDealt), fmt(1+wanderer.getCurrentMultiplier())));
                wanderer.onTurnEnd(turn);
                System.out.println(String.format("%s HP: %s/%s", quest.getMonster().getName(), fmt(quest.getMonster().getCurrentHp()), fmt(quest.getMonster().getMaxHp())));
            }
            else { // Giliran Monster (Turn genap)
                quest.getMonster().onTurnStart();
                wanderer.onMonsterTurnStart();
                System.out.println(String.format("%s menyerang %s!", quest.getMonster().getName(), wanderer.getName()));
                wanderer.takeDamage(damageTaken);
                System.out.println(String.format("Damage ke %s: %s (def x%s)", wanderer.getName(), fmt(damageTaken), fmt(1-wanderer.getCurrentMultiplier())));
                System.out.println(String.format("%s HP: %s/%s", wanderer.getName(), fmt(wanderer.getCurrentHp()), fmt(wanderer.getMaxHp())));
            }

            if (wanderer.getCurrentHp() > 0 && quest.getMonster().getCurrentHp() > 0) {
                System.out.println("\nTekan Enter untuk melanjutkan...");
                scanner.nextLine();
                System.out.println();
            }
            
            turn += 1;
            totalDamageDealt += damageDealt;
            totalDamageTaken += damageTaken;
        }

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

            wanderer.addQuestHistory(String.format("[SELESAI] %s - %s (Hari ke-%d)", quest.getId(), quest.getName(), gm.getCurrentDay()));
        }
        else {
            System.out.println(String.format("%s kalah!", wanderer.getName()));
            System.out.println("HP dipulihkan ke kondisi sebelum battle");
            wanderer.setCurrentHp(initialWandererHP);
            wanderer.resetBattleState();
            quest.getMonster().resetBattleState();
            quest.resetToAvailable();

            hasil = "Kalah";

            wanderer.addQuestHistory(String.format("[KALAH]   %s - %s (Hari ke-%d)", quest.getId(), quest.getName(), gm.getCurrentDay()));
        }

        System.out.println("=== Battle Summary ===");
        System.out.println("Total turn: " + turn);
        System.out.println(String.format("Total damage yang diberikan %s: %.2f", wanderer.getName(), totalDamageDealt));
        System.out.println(String.format("Total damage yang diterima %s: %.2f", wanderer.getName(), totalDamageTaken));
        System.out.println("Hasil akhir: "+hasil);

        scanner.close();
    }

    public static String fmt(double d) {
    if (d == (long) d) {
        return String.format("%d", (long) d);
    }
    else {
        return String.format("%s", d);
    }
}
}