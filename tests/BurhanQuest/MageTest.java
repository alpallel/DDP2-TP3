package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Mage;
import main.BurhanQuest.Monster;

public class MageTest {
    @Test
    public void testOverchargeBurst() {
        Mage mage = new Mage(1, "Megumin", "megumin", "123", 100, 50, 0);
        Monster target = new Monster(1, "Slime", 100, 10, 0, 0, 0);
        mage.setBattleContext(target, 0);

        mage.onTurnStart();
        assertEquals(50.0, mage.modifyDamageDealt(50), 0.001);
        mage.onTurnEnd(1);

        mage.onTurnStart();
        assertEquals(100.0, mage.modifyDamageDealt(50), 0.001);
    }
}