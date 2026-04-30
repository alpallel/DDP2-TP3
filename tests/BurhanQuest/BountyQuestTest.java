package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.BountyQuest;
import main.BurhanQuest.Monster;
import main.BurhanQuest.Difficulty;

public class BountyQuestTest {
    @Test
    public void testBountyQuest() {
        Monster m = new Monster(1, "Slime", 100, 20, 5, 10, 50);
        BountyQuest q = new BountyQuest(1, "Q1", "Desc", Difficulty.MUDAH, m, 100, 200);
        
        assertEquals("Bounty", q.getQuestType());
        assertEquals(100, q.getBonusExp());
        assertEquals(200, q.getBonusCoin()); 
    }
}