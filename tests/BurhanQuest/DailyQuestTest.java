package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.DailyQuest;
import main.BurhanQuest.Monster;
import main.BurhanQuest.Difficulty;

public class DailyQuestTest {
    @Test
    public void testDailyQuest() {
        Monster m = new Monster(1, "Slime", 100, 20, 5, 10, 50);
        DailyQuest q = new DailyQuest(1, "Q1", "Desc", Difficulty.MUDAH, m);
        
        assertEquals("Daily", q.getQuestType());
        assertEquals(0, q.getTimesCompleted());
        
        q.complete();
        assertEquals(1, q.getTimesCompleted());
        
        q.reset();
        assertEquals(0, q.getTimesCompleted());
        assertTrue(q.isAvailable());
    }
}