

public class Zadatak5 {

		public static void main(String[] args) {
			
			
			int [] niz1 = new int [5];
			niz1[0] = 1;
			niz1[1] = 2;
			niz1[2] = 3;
			niz1[3] = 4;
			niz1[4] = 5;
			
	        System.out.println("");
			
			System.out.println("Da li je zbir nekih clanova niza 7 : ");
			
			daLiJeZbir7(niz1);

			
			
			
			int [] niz2 = {5,6,7,8,9};
			
			for(int i = 0; i < niz1.length; i++) {
				System.out.println(niz1[i]);
				
			}
			System.out.println();
			
			for(int i : niz1) {
				System.out.println(i);
				
				
				
			}
			
			
			for (int i = 0; i < niz2.length; i++) {
				
				for (int j = i + 1 ; j < niz2.length; j++) {
					
					if(niz2[i] + niz2[j] == 7 ) {
						
						System.out.println("Indeksi clanova ciji je zbir 7 su :" + i + " i " + j);
						
					}
					
					
				}
				
			}

		}
		
		public static void daLiJeZbir7(int[] niz1) {
			for(int i = 0; i < niz1.length; i++) {
				for(int j = i + 1; j < niz1.length; j++) {
					if(niz1[i] + niz1[j] == 7) {
						System.out.println("Indeksi clanova niza ciji je zbir 7 su na poziciji: " + i +" i " + j);
						
					}
					
				}
				
			}
			
		}


}
