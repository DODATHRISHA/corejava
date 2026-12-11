package collections;

import java.util.ArrayList;

public class CollectionTest4 {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(20);
		num.add(30);
		System.out.println(num);
		System.out.println("*************");

		ArrayList<Integer> num2 = new ArrayList<>();
		num2.add(40);
		num2.add(50);
		num2.add(60);
		System.out.println(num2);
		System.out.println("******************");

		num.addAll(num2);
		System.out.println(num);
		System.out.println("**************");
	}

}
