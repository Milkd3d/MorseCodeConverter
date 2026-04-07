
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MorseCodeConverter {
	
	static MorseCodeTree convert = new MorseCodeTree();
	
	MorseCodeConverter()
	{
		
	}
	
	static String convertToEnglish(File codeFile)  throws FileNotFoundException
	{
		String line = "";
		Scanner keyboard = new Scanner(codeFile);
		 
		String sentence = keyboard.nextLine();
			 
		line += convertToEnglish(sentence);
		
		return line;
	}
	
	static String convertToEnglish(String code)
	{
		convert.buildTree();
		String line = "";
		String[] words = code.split("/");
		
		for(int i = 0; i < words.length; ++i)
		{
			String[] letters = words[i].split(" ");
			
			for(int j = 0; j < letters.length; ++j)
			{
				line += convert.fetchLetter(convert.getRoot(), letters[j]);
			}
			
			if(i != words.length - 1)
			{
				line += " ";
			}
			
		}
		return line;
	}

}
