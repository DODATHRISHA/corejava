package collections;

import java.util.ArrayList;
import java.util.Collections;

public class MergeSort {

	public static void main(String[] args) {
		ArrayList<Integer> list1 = new ArrayList<>();
		list1.add(1);
		list1.add(3);
		list1.add(4);

		ArrayList<Integer> list2 = new ArrayList<>();
		list2.add(2);
		list2.add(4);
		list2.add(6);
		
		ArrayList<Integer> merge = new ArrayList<>();
		merge.addAll(list1);
		merge.addAll(list2);
		
		Collections.sort(merge);
		
		System.out.println(merge);
		

	}

}
