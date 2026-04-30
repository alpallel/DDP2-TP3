package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Fighter;
import main.BurhanQuest.Monster;

public class FighterTest {
    @Test
    public void testFuryStacksDamage() {
        Fighter fighter = new Fighter(1, "Budi", "budi", "123", 100, 100, 0);
        Monster target = new Monster(1, "Slime", 100, 10, 0, 0, 0);
        fighter.setBattleContext(target, 0);

        assertEquals(100.0, fighter.modifyDamageDealt(100), 0.001);

        fighter.onTurnEnd(1);
        assertEquals(110.0, fighter.modifyDamageDealt(100), 0.001);

        fighter.onTurnEnd(2);
        assertEquals(120.0, fighter.modifyDamageDealt(100), 0.001);
    }
}