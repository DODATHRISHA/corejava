package collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class ColectionTest3 {

	public static void main(String[] args) {

		System.out.println("main method started");

		Collection<String> names = new ArrayList<>();
		names.add("trisha");
		names.add("Bunny");
		names.add("Divya");
		names.add("Arun");

		/// for each loop can help to represent the value one after another like bellow
//		for(String name : names) {
//			System.out.println(name);
//		}
//		
//		
//	}

		Iterator<String> itr = names.iterator();

		while (itr.hasNext()) {
//			System.out.println(itr.next());

			String nm = itr.next();

			if (nm.equals("trisha")) {
				itr.remove();

			}
		}

		System.out.println(names);

	}

}
