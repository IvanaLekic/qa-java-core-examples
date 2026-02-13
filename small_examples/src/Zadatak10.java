

import java.io.File;
import java.io.IOException;

public class Zadatak10 {

	public static void main(String[] args) {
		
		File fileObj = new File("firstFile.txt");
		
		try {
			if(fileObj.createNewFile()) {
				System.out.println("File " + fileObj.getName() + " is created.");
			}else {
				System.out.println("File with that name already exists!");
			}
			
		}catch(IOException e) {
			System.out.println("An error occurred!");
				
		}finally {
			System.out.println("This is finally block!");
			
		}
		
		
		

	}

}
