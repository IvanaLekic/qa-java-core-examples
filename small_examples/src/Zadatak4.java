

import java.util.Scanner;

public class Zadatak4 {

	public static void main(String[] args) {
	
	// Rad sa Stringovima:
	/* Preko tastature uneti ime, prezime i broj indeksa.
	   Uzeti prva dva slova imena, poslednja dva slova prezimena i prva tri karaktera broja indeksa i kreirati promenljivu id.
	   Proveriti da li su uneta pocetna slova imena i prezimena velika, ako jesu, kreirati promenljicu id2 koja sadzi prvo slovo imena, prvo slovo prezimena i poslednja tri karaktera broja indeksa, i ispisati je, a ukoliko nisu, promenljiva id2 ce sadrzati samo poslednja tri karaktera broja indeksa.
		  
   */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Unesite Vase ime : ");
		String ime = scan.nextLine().trim();
	
		System.out.println("Unesite Vase prezime : ");
		String prezime = scan.nextLine().trim();
		
		System.out.println("Unesite broj indeksa : ");
		String brIndeksa = scan.nextLine().trim();
		
		String id = ime.substring(0, 2) + prezime.substring(prezime.length()-2) + brIndeksa.substring(0, 3);
		System.out.println("Id je : " + id);
		
		String id2 = "";
		
		if(Character.isUpperCase(ime.charAt(0)) && Character.isUpperCase(prezime.charAt(0))) {
			id2 = ime.substring(0, 1) + prezime.substring(0, 1) + brIndeksa.substring(brIndeksa.length()-3);
			System.out.println("Id2 je : " + id2);
			
		}else {
			id2 = brIndeksa.substring(brIndeksa.length()-3);
			System.out.println("Id2 je : " + id2);
		}
		
		
		scan.close();
		
		

	}

}
