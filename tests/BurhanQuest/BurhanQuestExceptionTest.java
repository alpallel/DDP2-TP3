package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.BurhanQuestException;

public class BurhanQuestExceptionTest {
    @Test
    public void testException() {
        BurhanQuestException e = new BurhanQuestException("Error logic");
        assertEquals("Error logic", e.getMessage());
    }
}