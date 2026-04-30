package tests.BurhanQuest;

import org.junit.Test;
import static org.junit.Assert.*;
import main.BurhanQuest.*;

public class MiscTest {
    
    // test Semua Enum
    @Test
    public void testEnums() {
        assertEquals(AdminIOCsvMode.QUEST, AdminIOCsvMode.valueOf("QUEST"));
        assertNotNull(AdminIOCsvMode.values());
        
        assertEquals(DataFileWriterMode.CSV, DataFileWriterMode.valueOf("CSV"));
        assertNotNull(DataFileWriterMode.values());
        
        assertNotNull(LogCategory.values());
    }

    // test Custom Exceptions
    @Test
    public void testExceptions() {
        DataFileException e1 = new DataFileException("Error 1");
        assertEquals("Error 1", e1.getMessage());
        
        Throwable cause = new Throwable("Cause");
        DataFileException e2 = new DataFileException("Error 2", cause);
        assertEquals("Error 2", e2.getMessage());
        assertEquals(cause, e2.getCause());
        
        InvalidFormatException e3 = new InvalidFormatException("Msg");
        assertEquals("kesalahan format & integritas data", e3.getMessage());
        
        InvalidFileTypeException e4 = new InvalidFileTypeException("Msg");
        assertEquals("kesalahan nama tipe file", e4.getMessage());
    }

    // test Singleton Logger
    @Test
    public void testBurhanLogger() {
        BurhanLogger l1 = BurhanLogger.getInstance();
        assertNotNull(l1);
        assertSame(l1, BurhanLogger.getInstance());
    }

    // tes tambahan GameManager (Getter & Find)
    @Test
    public void testGameManagerExtras() {
        GameManager gm = new GameManager();
        Monster m = new Monster(1, "Dragon", 100, 10, 10, 10, 10);
        gm.addMonster(m);
        
        assertEquals(m, gm.findMonsterByName("Dragon"));
        assertNull(gm.findMonsterByName("Slime"));
        assertNotNull(gm.getQuests());
        assertNotNull(gm.getMonsters());
        assertNotNull(gm.getWanderers());
    }

    // test Validasi File I/O
    @Test(expected = InvalidFileTypeException.class)
    public void testDataFileReaderExt() throws Exception {
        new DataFileReader("test.txt"); 
    }

    @Test(expected = InvalidFileTypeException.class)
    public void testDataFileWriterCsvExt() throws Exception {
        DataFileWriter.forCsv("test.txt");
    }

    @Test(expected = InvalidFileTypeException.class)
    public void testDataFileWriterTxtExt() throws Exception {
        DataFileWriter.forTxt("test.csv");
    }
}