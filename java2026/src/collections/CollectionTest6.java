package collections;

import java.util.ArrayList;

public class CollectionTest6 {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);

//		num.set(2, 100);/// replace element
		num.remove(3);/// Removes the element at the specified position in this list.

//		System.out.println("second index:" + num.get(2));
//		System.out.println("fourth index:" + num.get(4));
		System.out.println(num);
	}
}
