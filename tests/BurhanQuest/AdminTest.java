package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.Admin;

public class AdminTest {

    @Test
    public void testAdminInitialization() {
        Admin admin = new Admin();
        assertEquals("Burhan", admin.getName());
        assertEquals("burhan", admin.getUsername());
        assertTrue(admin.authenticate("burhan", "burunghantu123"));
        assertFalse(admin.authenticate("burhan", "salah"));
    }

    @Test
    public void testGetWelcomeMessage() {
        Admin admin = new Admin();
        assertEquals("Login berhasil! selamat datang, Burhan.", admin.getWelcomeMessage());
    }

    @Test
    public void testGetActorName() {
        Admin admin = new Admin();
        assertEquals("Admin: burhan", admin.getActorName());
    }

    @Test
    public void testToString() {
        Admin admin = new Admin();
        assertNull(admin.toString());
    }
}