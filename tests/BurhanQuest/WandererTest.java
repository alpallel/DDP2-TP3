package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Wanderer;

public class WandererTest {
    @Test
    public void testFmtFormatter() {
        assertEquals("100", Wanderer.fmt(100.0));
        assertEquals("0", Wanderer.fmt(0.0));
        assertEquals("112.5", Wanderer.fmt(112.5));
        assertEquals("887.25", Wanderer.fmt(887.25));
    }

    @Test
    public void testTakeDamageLimit() {
        Wanderer w = new Wanderer(1, "A", "a", "a", 100, 10, 10);
        w.takeDamage(150);
        assertEquals(0.0, w.getCurrentHp(), 0.001);
    }
}