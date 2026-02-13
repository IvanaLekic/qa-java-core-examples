

import java.util.Random;
import java.util.Scanner;

public class Zadatak1 {
	
	// Pogadjanje broja izmedju 1-100

	public static void main(String[] args) {
		
		Random rand = new Random();
		Scanner scan = new Scanner(System.in);
		
		int zamisljenBr = rand.nextInt(100) + 1;
		System.out.println("Pogodite zamisljen br od 1-100 ");
		
		int pokusaj ;
		int brPokusaja = 0;
		
		do {
		     pokusaj = scan.nextInt();
		     brPokusaja ++;
		     
		     if(pokusaj < 1  || pokusaj > 100) {
		    	 System.out.println("Morate uneti br od 1-100");
		    	 
		     }else {
		    	 if(pokusaj > zamisljenBr) {
						System.out.println("Zamisljeni br je manji.");
						
						
					}else if(pokusaj < zamisljenBr) {
						System.out.println("Zamisljeni br je veci.");
						
					}else {
						System.out.println("Cestitamo, pogodili ste! Trazeni br je: " + zamisljenBr + ". Pogodili ste iz " + brPokusaja + " pokusaja.");
						//break;
					}
		    	 
		     }
			
		}while (pokusaj != zamisljenBr);
		
		
		
		scan.close();

	}

}
