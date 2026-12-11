package collections;

import java.util.ArrayList;
import java.util.List;

public class CollectionTest9 {

	public static void main(String[] args) {
		
		List<Integer> numbers = new ArrayList<Integer>();
		numbers.add(2);
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		numbers.add(6);
		numbers.add(3,1);
		numbers.remove(2);
		
		System.out.println(numbers);
		
		
	}

}
