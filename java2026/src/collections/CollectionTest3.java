package collections;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionTest3 {

	public static void main(String[] args) {
		Collection<String> names = new ArrayList<>();
		 names.add("bunny");
		if(names.isEmpty()) {
			names.add("trisha");
			names.add("Divya");
			
		}
		System.out.println(names);
		System.out.println("******************");
		
		
		
		
		Collection<String> a1 = new ArrayList<>();
		a1.add("a");
		a1.add("b");
		System.out.println(a1.hashCode());
		
		Collection<String> a2 = new ArrayList<>();///[] hash is 1 here
		a2.add("AB");
		System.out.println("AB".hashCode());///hash is 0 here
		
	}

}