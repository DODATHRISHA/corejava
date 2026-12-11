package collections;

import java.util.ArrayList;

public class CollectionTest5 {

	public static void main(String[] args) {
		ArrayList<Integer> evennum = new ArrayList<>();
		evennum.add(10);
		evennum.add(20);
		evennum.add(30);
		evennum.add(40);
		evennum.add(50);

		evennum.remove(0);
		System.out.println("even:" + evennum);

		ArrayList<Integer> oddnum = new ArrayList<>();
		oddnum.add(3);
		oddnum.add(5);
		oddnum.add(7);
		oddnum.add(9);
		oddnum.add(1);

//		oddnum.clear();
		System.out.println("odd:" + oddnum);

		ArrayList<Integer> num = new ArrayList<>();
		num.addAll(evennum);
		num.addAll(oddnum);

		num.removeAll(evennum);
		System.out.println("num:" + num);

		// length vs length() vs size
		System.out.println("size:" + num.size());

	}

}
