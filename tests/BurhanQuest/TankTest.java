package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Tank;
import main.BurhanQuest.Monster;


public class TankTest {
    @Test
    public void testTankShieldActivation() {
        Tank tank = new Tank(1, "Darkness", "dark", "123", 100, 20, 0);
        tank.setBattleContext(new Monster(1, "Slime", 100, 20, 0, 0, 0), 0);

        tank.setCurrentHp(100);
        double damageTakenNormal = tank.modifyDamageTaken(20);
        assertEquals(20.0, damageTakenNormal, 0.001);

        tank.setCurrentHp(30);
        double damageTakenShield = tank.modifyDamageTaken(20);
        assertEquals(10.0, damageTakenShield, 0.001);
    }
}