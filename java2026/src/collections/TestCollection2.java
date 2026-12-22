package collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollection2 {

	public static void main(String[] args) {
		
		List<Integer> num = new ArrayList<>();
		
		num.add(1);
		num.add(2);
		num.add(1,3);
		num.add(4);
		num.add(5);
		num.add(6);
		num.add(7);
		num.add(8);
		
		//set is the replace specified number
		num.set(4,100);
		num.remove(2);//one vaue consider as a index
		num.remove(num.indexOf(2));
		
		// num.set(20.200); index out of bound
		
		for(int i=0;i<num.size();i++) {
			System.out.println(num.get(i));
		}
		
		System.out.println(num);

	}

}
