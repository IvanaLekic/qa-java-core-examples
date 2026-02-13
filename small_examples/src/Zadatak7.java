
import java.util.LinkedList;

public class Zadatak7 {

	public static void main(String[] args) {
		
		// Slicno kao i ArrayList samo ima jos neke dodatne metode
		
		LinkedList<String> pLanguages = new LinkedList<String>();
		
		pLanguages.add("Java");
		pLanguages.add("Phyton");
		
		System.out.println(pLanguages);
		
		pLanguages.addFirst("C++");
		pLanguages.addLast("C#");
		
		System.out.println(pLanguages);
		
		System.out.println("First element : " + pLanguages.getFirst());
		System.out.println("Last element : " + pLanguages.getLast());
		
		System.out.println("\n------------\n");
		
		for(String e : pLanguages){
			System.out.println(e);	
		}
		
		pLanguages.removeFirst();
		pLanguages.removeLast();
		
		System.out.println(pLanguages);
		
		pLanguages.clear();
		System.out.println(pLanguages);
		System.out.println(pLanguages.isEmpty());
		
		
		
		
		
		
		
		
		
		
		

	}

}
