

import java.util.Scanner;

public class Zadatak3 {
	
	/* Rad sa Stringovima: Proveriti da li je maticni broj ispravno unesen. Maticni broj je ispravan ukoliko sadrzi 13 karaktera i svi karakteri su cifre.
	   Na osnovu maticnog broja ispisati dan, mesec i godinu rodjenja.
	*/

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		boolean provera = false;
		String jmbg = "";
		
		while (provera == false) {
			System.out.println("Unesite Vas JMBG : ");
			jmbg = scan.nextLine();
			
			if(jmbg.length() == 13) {
				
				provera = true;
				
				for (int i = 0; i < jmbg.length(); i++) {
					
					if(!Character.isDigit(jmbg.charAt(i))) {
						System.out.println("Maticni br ima 13 cifara!");
						provera = false;
						break;
					}
				}
				
			}
			
		}
		
		String dan = jmbg.substring(0, 2);
		String mesec = jmbg.substring(2, 4);
		String godina = jmbg.substring(4, 7);
		
		if (godina.charAt(0) == '0') {
			godina = "2" + godina;
			
		}else {
			godina = "1" + godina;
		}
		
		System.out.println("Dan rodjena je " + dan + ", mesec rodjenja je " + mesec + ", godina rodjenja je " + godina);
		
		scan.close();
		
		

	}

}
