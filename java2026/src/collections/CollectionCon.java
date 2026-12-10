package collections;

import java.util.ArrayList;

public class CollectionCon {

	public static void main(String[] args) {

		ArrayList<Integer> s = new ArrayList<>();

		s.add(0);
		s.add(1);
		s.add(2);
		s.add(3);
		s.add(4);
		s.add(5);

		System.out.println(s.contains(7));
		System.out.println(s.contains(1));
	}

}
