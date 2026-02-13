
import java.util.Arrays;
import java.util.Scanner;

	
public class Zadatak6 {
	


		public static void main(String[] args) {
			
			// **************** Koriscenje klase Scanner *****************
			
			
			Scanner scanner = new Scanner(System.in);
			
			System.out.println("Unesite vase ime:");
			String name = scanner.nextLine();
			
   		    System.out.println("Koliko imate godina:");
			int age = scanner.nextInt();
			
			scanner.nextLine();  // da pokupi ostatak praznog reda, tacnije karakter /n koji je ostao posle unetog broja godina
			
			System.out.println("Unesite vasu omiljenu hranu:");
			String food = scanner.nextLine();
			
			System.out.println("Welcome " + name + "!");
			System.out.println("Vase godine su " + age + ".");
			System.out.println("Vasa omiljena hrana je " + food + ".");
			
			scanner.close(); 
			
			// **************** Koriscenje enuma *****************
			
			System.out.println("\n-------------------\n");
			
			Options someEnum = Options.CONTROLS;
			
			switch(someEnum) {
			case VIDEO:
				System.out.println("Video settings.");
				break;
			case AUDIO:
				System.out.println("Audio settings.");
				break;
			case CONTROLS:
				System.out.println("Controls settings.");
				break;
			
			}
			
			for(Options e: Options.values()) {
				System.out.println(e);
				
			}
			
			System.out.println("\n-------------------\n");
			
			Options[] values = Options.values();
			
			for(int i = 0 ; i < values.length ; i++) {
				System.out.println(values[i]);
				
			}
			System.out.println("\n-------------------\n");
			
			System.out.println(Arrays.toString(values));
			
	
			
			
			
			
			

		}

	}


