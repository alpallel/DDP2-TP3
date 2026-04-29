package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Admin;
import main.BurhanQuest.User;

public class UserTest {
    @Test
    public void testUserAuthentication() {
        User user = new Admin();
        assertTrue(user.authenticate("burhan", "burunghantu123"));
        assertFalse(user.authenticate("burhan", "salah"));
        assertFalse(user.authenticate("salah", "burunghantu123"));
        assertEquals("Burhan", user.getName());
        assertEquals("burhan", user.getUsername());
    }
}