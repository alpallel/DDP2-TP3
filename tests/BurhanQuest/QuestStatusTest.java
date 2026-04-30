package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.QuestStatus;

public class QuestStatusTest {
    @Test
    public void testQuestStatus() {
        assertEquals(QuestStatus.TERSEDIA, QuestStatus.fromString("tersedia"));
        assertEquals(QuestStatus.SELESAI, QuestStatus.fromString("selesai"));
        assertNull(QuestStatus.fromString("invalid"));
        assertNull(QuestStatus.fromString(null));
        assertEquals("tersedia", QuestStatus.TERSEDIA.getDisplayName());
    }
}