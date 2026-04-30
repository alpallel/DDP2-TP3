package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Difficulty;
import main.BurhanQuest.Monster;
import main.BurhanQuest.QuestStatus;
import main.BurhanQuest.RegularQuest;

public class QuestTest {

    @Test
    public void testQuestInitialization() {
        Monster monster = new Monster(1, "Goblin", 50, 10, 5, 20, 100);
        RegularQuest quest = new RegularQuest(10, "Clear Goblins", "Kill 5 goblins", Difficulty.MUDAH, monster);

        assertEquals("10", quest.getId());
        assertEquals("Clear Goblins", quest.getName());
        assertEquals(Difficulty.MUDAH, quest.getDifficulty());
        assertEquals(monster, quest.getMonster());
        assertEquals(1, quest.getMinLevel());
        assertEquals(QuestStatus.TERSEDIA, quest.getStatus());
        assertTrue(quest.isAvailable());
        assertFalse(quest.isCompletable());
    }

    @Test
    public void testQuestRewards() {
        Monster monster = new Monster(1, "Goblin", 50, 10, 5, 20, 100);
        RegularQuest quest = new RegularQuest(10, "Clear Goblins", "Kill 5 goblins", Difficulty.MUDAH, monster);

        assertEquals(20, quest.getExpReward());
        assertEquals(100, quest.getCoinReward());
    }

    @Test
    public void testQuestStatusChanges() {
        Monster monster = new Monster(1, "Goblin", 50, 10, 5, 20, 100);
        RegularQuest quest = new RegularQuest(10, "Clear Goblins", "Kill 5 goblins", Difficulty.MUDAH, monster);

        quest.complete();
        assertEquals(QuestStatus.SELESAI, quest.getStatus());
        assertFalse(quest.isAvailable());

        quest.resetToAvailable();
        assertEquals(QuestStatus.TERSEDIA, quest.getStatus());
        assertTrue(quest.isAvailable());
    }

    @Test
    public void testQuestDescription() {
        Monster m = new Monster(1, "M", 10, 10, 10, 10, 10);
        RegularQuest q = new RegularQuest(1, "Q", "Desc", Difficulty.MUDAH, m);
        assertEquals("Desc", q.getDescription());
    }
}