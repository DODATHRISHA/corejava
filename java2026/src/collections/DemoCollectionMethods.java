package collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class DemoCollectionMethods {

	public static void main(String[] args) {

		Collection<Integer> num1 = new ArrayList<>();
		// Adding elements
		num1.add(10);
		num1.add(20);
		num1.add(30);
		num1.add(40);
		num1.add(50);

		// second object
		Collection<Integer> num2 = new ArrayList<>();
		num2.add(60);
		num2.add(70);
		num2.add(80);
		num2.addAll(num1);

		System.out.println(num1);
		System.out.println("**********************");
		System.out.println("second elemets:" + num2);
		System.out.println("************************");
		// contains default values true or false
		System.out.println(num1.contains(20));
		System.out.println("*************************");
		// containsAll default values true or false
		System.out.println(num1.containsAll(num2));
		System.out.println("*****************");
		// equals default values true or false
		System.out.println(num1.equals(num2));
		// hashCode() default values true or false
		System.out.println("*******************");
		System.out.println(num1.hashCode() == num2.hashCode());

		System.out.println("************");
		Iterator<Integer> itr = num1.iterator();

		// hasNext() is used to check the next element is available or not n
		while (itr.hasNext()) {
			// next() method access the next element
			System.out.println(itr.next());

		}
		System.out.println("************************");
		// remove default value boolean
		System.out.println(num1.remove(10));
		System.out.println(num2.remove(90));
		num1.clear();
		System.out.println("******************");
		System.out.println(num1);

		System.out.println("*****************");
		if (num1.isEmpty()) {
			System.out.println(num1);
		} else {
			System.out.println("invalid");
		}
	}

}
