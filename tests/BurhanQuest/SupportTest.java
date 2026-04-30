package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Support;

public class SupportTest {
    @Test
    public void testSupportHealLogic() {
        Support support = new Support(1, "Aqua", "aqua", "123", 100, 20, 10);
        
        support.setCurrentHp(50);
        support.onTurnStart();
        assertEquals(60.0, support.getCurrentHp(), 0.001);

        support.setCurrentHp(95);
        support.onTurnStart();
        assertEquals(100.0, support.getCurrentHp(), 0.001);
    }
}