

import java.util.HashMap;

public class Zadatak8 {

	public static void main(String[] args) {
		
		HashMap<String, String> people = new HashMap<String, String>();
		
		people.put("Beograd", "Pera");
		people.put("Novi Sad", "Mika");
		people.put("Subotica", "Anita");
		people.put("Bor", "Bora");
		
		System.out.println(people);
		System.out.println(people.remove("Bor"));
		
		System.out.println(people);
		
		System.out.println(people.get("Bor"));
		
		System.out.println("------------------");
		
		for(String e : people.keySet()){
			System.out.println(people.get(e));
			
		}
		System.out.println("------------------");
		
		System.out.println(people.size());
		
	
		

	}

}
