package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Monster;

public class MonsterTest {
    @Test
    public void testMonsterCombat() {
        Monster m = new Monster(1, "Slime", 100, 20, 5, 10, 50);
        assertEquals("1", m.getMonsterId());
        assertEquals(10, m.getExpReward());
        assertEquals(50, m.getCoinReward());
        
        m.takeDamage(30);
        assertEquals(70.0, m.getCurrentHp(), 0.001);
        assertFalse(m.isDefeated());
        
        m.takeDamage(100);
        assertEquals(0.0, m.getCurrentHp(), 0.001);
        assertTrue(m.isDefeated());
        
        m.resetHp();
        assertEquals(100.0, m.getCurrentHp(), 0.001);
    }
}