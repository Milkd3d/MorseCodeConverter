
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MorseCodeConverterTest {
	
	

    @BeforeEach
    void setUp() throws Exception {
    	
    }

    @AfterEach
    void tearDown() throws Exception {
    	
    }

    @Test
    void testConvertToEnglish() {
	 String line = ".... . .-.. .-.. --- / .-- --- .-. .-.. -..";
	 
	 assertEquals(MorseCodeConverter.convertToEnglish(line), "hello world");
    }

    @Test
    public void testHowDoILoveTheeFile() {
    	File file = new File("src/howDoILoveThee.txt");
    	
    	try 
		{
    		assertEquals(MorseCodeConverter.convertToEnglish(file), "how do i love thee let me count the ways");
		} 
		catch (FileNotFoundException e) 
		{
			fail("This should not print.");
		}
    }

    @Test
    public void testDaisyFile() {
    	File file = new File("src/Daisy.txt");
    	
    	try 
		{
    		assertEquals(MorseCodeConverter.convertToEnglish(file), "give me your answer do");
		} 
		catch (FileNotFoundException e) 
		{
			fail("This should not print.");
		}
    }

    @Test
    public void testDaisyDaisyFile() {
    	File file = new File("src/DaisyDaisy.txt");
    	
    	try 
		{
    		assertEquals(MorseCodeConverter.convertToEnglish(file), "im half crazy all for the love of you");
		} 
		catch (FileNotFoundException e) 
		{
			fail("This should not print.");
		}
    }

    @Test
    public void testLoveLooksNotFile() {
    	File file = new File("src/LoveLooksNot.txt");
    	
    	try 
		{
    		assertEquals(MorseCodeConverter.convertToEnglish(file), "love looks not with the eyes but with the mind");
		} 
		catch (FileNotFoundException e) 
		{
			fail("This should not print.");
		}
    }

    @Test
    public void testStudentFiles() {
    	File file = new File("src/testFile.txt");
    	
    	try 
		{
    		assertEquals(MorseCodeConverter.convertToEnglish(file), "hello world");
		} 
		catch (FileNotFoundException e) 
		{
			fail("This should not print.");
		}
    }

}
