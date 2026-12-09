package collections;

import java.util.ArrayList;

public class ArrayIndex {

	public static void main(String[] args) {
		ArrayList<Integer> a = new ArrayList<>();

		a.add(9);
		a.add(6);
		a.add(7);

		a.add(2, 1);

		System.out.println(a);

	}

}
