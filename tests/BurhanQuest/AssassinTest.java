package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Assassin;
import main.BurhanQuest.Monster;

public class AssassinTest {

    @Test
    public void testModifyDamageDealt() {
        Assassin assassin = new Assassin(1, "Ezio", "ezio", "123", 100, 50, 20);
        Monster target = new Monster(1, "Guard", 100, 20, 10, 0, 0);
        assassin.setBattleContext(target, 0);

        double damage = assassin.modifyDamageDealt(50);
        assertEquals(40.0, damage, 0.001); 
    }

    @Test
    public void testBleedEffectProbability() {
        Assassin assassin = new Assassin(1, "Ezio", "ezio", "123", 100, 50, 20);
        boolean bleedTriggered = false;

        for (int i = 0; i < 50; i++) {
            Monster target = new Monster(1, "Guard", 100, 20, 10, 0, 0);
            assassin.setBattleContext(target, 0);
            
            assassin.modifyDamageDealt(50);
            
            double hpBefore = target.getCurrentHp();
            target.onTurnStart();
            
            if (target.getCurrentHp() < hpBefore) {
                assertEquals(90.0, target.getCurrentHp(), 0.001);
                bleedTriggered = true;
                break;
            }
        }
        assertTrue(bleedTriggered);
    }

    @Test
    public void testTurnMethods() {
        Assassin assassin = new Assassin(1, "Ezio", "ezio", "123", 100, 50, 20);
        Monster target = new Monster(1, "Guard", 100, 20, 10, 0, 0);
        assassin.setBattleContext(target, 0);
        
        assassin.onTurnStart();
        assassin.onTurnEnd(1);
        assassin.onMonsterTurnStart();
        
        assertTrue(true);
    }
}