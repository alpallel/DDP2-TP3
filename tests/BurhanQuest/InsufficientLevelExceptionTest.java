package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.InsufficientLevelException;

public class InsufficientLevelExceptionTest {
    @Test
    public void testException() {
        InsufficientLevelException e = new InsufficientLevelException("Level kurang");
        assertEquals("Level kurang", e.getMessage());
    }
}