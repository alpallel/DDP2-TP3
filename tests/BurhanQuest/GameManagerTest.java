package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.GameManager;
import main.BurhanQuest.Wanderer;
import main.BurhanQuest.Monster;
import main.BurhanQuest.DuplicateWandererException;

public class GameManagerTest {
    @Test(expected = DuplicateWandererException.class)
    public void testDuplicateWandererThrowsException() throws DuplicateWandererException {
        GameManager gm = new GameManager();
        
        Wanderer w1 = new Wanderer(1, "Frieren", "frieren", "123", 100, 10, 10);
        Wanderer w2 = new Wanderer(2, "Fern", "frieren", "456", 100, 10, 10);

        gm.addWanderer(w1);
        gm.addWanderer(w2);
    }

    @Test
    public void testFindMonsterById() {
        GameManager gm = new GameManager();
        Monster m = new Monster(1, "Ignis Drake", 300, 200, 20, 10, 200);
        gm.addMonster(m);

        assertNotNull(gm.findMonsterById("1"));
        assertNull(gm.findMonsterById("99"));
    }

    @Test
    public void testAdvanceDay() {
        GameManager gm = new GameManager();
        assertEquals(1, gm.getCurrentDay());
        gm.advanceDay();
        assertEquals(2, gm.getCurrentDay());
    }

    @Test
    public void testWandererFilters() throws Exception {
        GameManager gm = new GameManager();
        
        Wanderer w1 = new Wanderer(1, "A", "a", "123", 100, 10, 10);
        Wanderer w2 = new Wanderer(2, "B", "b", "123", 100, 10, 10);
        w2.addExp(200); // Simulasi level 2 (jika logika levelnya diimplementasikan)
        
        gm.addWanderer(w1);
        gm.addWanderer(w2);
        
        assertEquals(2, gm.filterWandererByLevel(1, 10).size());
    }

    @Test
    public void testQuestFilters() {
        GameManager gm = new GameManager();
        Monster m = new Monster(1, "M", 10, 10, 10, 10, 10);
        
        main.BurhanQuest.RegularQuest q1 = new main.BurhanQuest.RegularQuest(1, "Q1", "D1", main.BurhanQuest.Difficulty.MUDAH, m);
        main.BurhanQuest.RegularQuest q2 = new main.BurhanQuest.RegularQuest(2, "Q2", "D2", main.BurhanQuest.Difficulty.SULIT, m);
        
        gm.addQuest(q1);
        gm.addQuest(q2);
        
        assertEquals(1, gm.filterQuestByDifficulty(main.BurhanQuest.Difficulty.MUDAH).size());
        assertEquals("Q1", gm.filterQuestByDifficulty(main.BurhanQuest.Difficulty.MUDAH).get(0).getName());
    }

    @Test
    public void testQuestSorting() {
        GameManager gm = new GameManager();
        
        Monster m1 = new Monster(1, "M1", 10, 10, 10, 10, 10); // Reward Exp: 10
        Monster m2 = new Monster(2, "M2", 10, 10, 10, 50, 10); // Reward Exp: 50
        
        main.BurhanQuest.RegularQuest q1 = new main.BurhanQuest.RegularQuest(1, "Q1", "D", main.BurhanQuest.Difficulty.MUDAH, m1);
        main.BurhanQuest.RegularQuest q2 = new main.BurhanQuest.RegularQuest(2, "Q2", "D", main.BurhanQuest.Difficulty.SULIT, m2);
        
        gm.addQuest(q1);
        gm.addQuest(q2);

        // Sort by Reward (ASC)
        assertEquals("Q1", gm.sortQuestByReward(true).get(0).getName());
        
        // Sort by Reward (DESC)
        assertEquals("Q2", gm.sortQuestByReward(false).get(0).getName());
        
        // Sort by Difficulty/MinLevel (ASC)
        assertEquals("Q1", gm.sortQuestByDifficulty(true).get(0).getName());
        
        // Sort by Difficulty/MinLevel (DESC)
        assertEquals("Q2", gm.sortQuestByDifficulty(false).get(0).getName());
    }

    @Test
    public void testWandererSorting() throws Exception {
        GameManager gm = new GameManager();
        
        Wanderer w1 = new Wanderer(1, "Zoro", "z", "1", 100, 10, 10);
        Wanderer w2 = new Wanderer(2, "Alpha", "a", "1", 100, 10, 10);
        
        gm.addWanderer(w1);
        gm.addWanderer(w2);

        // Sort by Name (ASC)
        assertEquals("Alpha", gm.sortWandererByName(true).get(0).getName());
        
        // Sort by Name (DESC)
        assertEquals("Zoro", gm.sortWandererByName(false).get(0).getName());
        
        // Sort by Level (ASC) - Keduanya level 1, hanya mengecek agar tidak crash
        assertNotNull(gm.sortWandererByLevel(true));
        assertNotNull(gm.sortWandererByLevel(false));
    }
}