package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.RegularQuest;
import main.BurhanQuest.Monster;
import main.BurhanQuest.Difficulty;
import main.BurhanQuest.QuestStatus;

public class RegularQuestTest {
    @Test
    public void testRegularQuest() {
        Monster m = new Monster(1, "Slime", 100, 20, 5, 10, 50);
        RegularQuest q = new RegularQuest(1, "Q1", "Desc", Difficulty.MUDAH, m);
        
        assertEquals("Regular", q.getQuestType());
        assertEquals("1", q.getId());
        assertEquals("Q1", q.getName());
        assertEquals(Difficulty.MUDAH, q.getDifficulty());
        assertEquals(1, q.getMinLevel());
        assertTrue(q.isAvailable());
        assertFalse(q.isCompletable());
        
        q.complete();
        assertEquals(QuestStatus.SELESAI, q.getStatus());
        assertFalse(q.isAvailable());
        
        q.resetToAvailable();
        assertTrue(q.isAvailable());
    }
}