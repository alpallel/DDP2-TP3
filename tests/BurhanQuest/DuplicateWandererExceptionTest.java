package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.DuplicateWandererException;

public class DuplicateWandererExceptionTest {
    @Test
    public void testException() {
        DuplicateWandererException e = new DuplicateWandererException("Duplikat");
        assertEquals("Duplikat", e.getMessage());
    }
}