package collections;

import java.util.ArrayList;
import java.util.List;

public class CollectionTest8 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		List<String> names = new ArrayList<String>();
		names.add("trisha");
		names.add("bunny");
		
		names.add("divya");
		names.add("ruthi");
		names.add("tonu");
		names.add("nani");
		names.add("kavaya");
		
		names.add(2,"pushpa");
		names.add(3,"kishan");
		System.out.println(names);

	}

}
