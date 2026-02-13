

import java.util.Random;
import java.util.Scanner;

public class Zadatak2 {
	
	// Rad sa nizovima: napraviti niz(koriscenjem klase Random, i preko tastature), pronaci najmanji i najveci clan niza, sortirati niz od najmanjeg do najveceg clana i ispisati ga.

	public static void main(String[] args) {
		
		Random rand = new Random();
		Scanner scan = new Scanner(System.in);
		
		int[] niz1 = new int [10];
		int[] niz2 = new int [5];
		
		for (int i = 0 ; i < niz1.length ; i++) {
			
			niz1[i] = rand.nextInt(51);
			System.out.print(niz1[i] + ", ");
			
		}
		
		System.out.println(" ");
		
		// Unosenje elemenata niza preko tastature
		
		for (int i = 0 ; i < niz2.length ; i++) {
			System.out.println("Unesite " + (i + 1) + " element niza");
			niz2[i] = scan.nextInt();
			
		}
		
		System.out.println(" ");
		
		// Ispis niza
		
		for (int e : niz2) {
			System.out.print(e + ", ");
		}
		
		System.out.println(" ");
		
		// Najmanji i najveci elemenat niza
		
		int minBr = 0;
		int maxBr = 0;
		
		for (int i = 0; i < niz2.length; i++) {
			minBr = niz2[0];
			maxBr = niz2[0];
			if(niz2[i] < minBr) {
				minBr = niz2[i];
			}
			if(niz2[i]> maxBr) {
				maxBr = niz2[i];
			}
			
		}
		
		System.out.println("Najmani broj niz2-a je " + minBr + ", a najveci je " + maxBr);
		
		
		// Sortiranje niza od najmanjeg do najveceg clana
		
		for (int i = 0; i < niz2.length-1; i++) {
			for(int j = i+1 ; j < niz2.length ; j++) {
				if(niz2[i] > niz2[j]) {
					int privremena = niz2[i];
					niz2[i] = niz2[j];
					niz2[j] = privremena;
					
				}
				
			}
			
		}
		
		// Ispis sortiranog niza
		
		for (int e : niz2) {
			System.out.print(e + ", ");
		}
		
		scan.close();
	

	}

}
