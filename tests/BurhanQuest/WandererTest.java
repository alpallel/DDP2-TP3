package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Wanderer;
import main.BurhanQuest.Monster;
import main.BurhanQuest.Difficulty;

public class WandererTest {
    @Test
    public void testFmtFormatter() {
        assertEquals("100", Wanderer.fmt(100.0));
        assertEquals("0", Wanderer.fmt(0.0));
        assertEquals("112.5", Wanderer.fmt(112.5));
        assertEquals("887.25", Wanderer.fmt(887.25));
    }

    @Test
    public void testTakeDamageLimit() {
        Wanderer w = new Wanderer(1, "A", "a", "a", 100, 10, 10);
        w.takeDamage(150);
        assertEquals(0.0, w.getCurrentHp(), 0.001);
        assertTrue(w.isDefeated());
    }

    @Test
    public void testWandererProperties() {
        Wanderer w = new Wanderer(1, "Hero", "hero123", "pass", 100, 20, 10);
        assertEquals("P1", w.getId());
        assertEquals(0, w.getExp());
        assertEquals(0, w.getCoins());
        assertEquals(1, w.getLevel());
        assertEquals(0, w.getNextLevelExp(1));
        assertEquals("wanderer", w.getJobName());
        assertEquals("Pengembara (WANDERER): Hero", w.getActorName());
        assertEquals("Login berhasil! selamat datang, Hero.", w.getWelcomeMessage());
        assertNotNull(w.getQuestHistory());
    }

    @Test
    public void testBattleContextAndDamage() {
        Wanderer w = new Wanderer(1, "Hero", "hero", "pass", 100, 20, 10);
        Monster m = new Monster(1, "Slime", 50, 15, 5, 10, 10);
        w.setBattleContext(m, 0.25);
        assertEquals(18.75, w.modifyDamageDealt(20), 0.001); 
        assertEquals(7.5, w.modifyDamageTaken(20), 0.001); 
    }

    @Test
    public void testCanTakeQuest() {
        Wanderer w = new Wanderer(1, "Hero", "hero", "pass", 100, 20, 10);
        assertTrue(w.canTakeQuest(Difficulty.MUDAH));
        assertFalse(w.canTakeQuest(Difficulty.SULIT));
    }
}