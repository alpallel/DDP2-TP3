package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Difficulty;

public class DifficultyTest {
    @Test
    public void testDifficulty() {
        assertEquals(Difficulty.MUDAH, Difficulty.fromString("mudah"));
        assertEquals(Difficulty.MENENGAH, Difficulty.fromString("menengah"));
        assertEquals(Difficulty.SULIT, Difficulty.fromString("sulit"));
        assertNull(Difficulty.fromString("invalid"));
        assertNull(Difficulty.fromString(null));
        
        assertEquals("mudah", Difficulty.MUDAH.getDisplayName());
        assertEquals(1, Difficulty.MUDAH.getMinWandererLevel());
    }
}