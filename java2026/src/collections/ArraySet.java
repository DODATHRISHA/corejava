package collections;

import java.util.ArrayList;

public class ArraySet {

	public static void main(String[] args) {

		ArrayList<Integer> s = new ArrayList<>();

		s.add(1);
		s.add(2);
		s.add(3);
		s.add(4);

		s.set(2, 100);

		System.out.println(s);

	}

}
