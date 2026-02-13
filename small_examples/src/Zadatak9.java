

import java.util.HashSet;

public class Zadatak9 {

	public static void main(String[] args) {
		
		// HashSet je kolekcija koja ne podrzava duplikate i case sensitivna je
		
		HashSet <String> monitors = new HashSet<String>();
		
		monitors.add("Dell");
		monitors.add("Dell");
		monitors.add("Asus");
		monitors.add("IBM");
		monitors.add("Dell");
		
		System.out.println(monitors);
		System.out.println(monitors.size());
		
		monitors.remove("IBM");
		System.out.println(monitors);
		
		System.out.println("------------------\n");
		
		for(String e : monitors){
			System.out.println(e);
			
		}
		System.out.println("------------------\n");
		
		System.out.println("Does it contain Dell : " + monitors.contains("Dell"));
		System.out.println("------------------\n");
		
		monitors.clear();
		System.out.println(monitors);
		
		
		
		
		

	}

}
