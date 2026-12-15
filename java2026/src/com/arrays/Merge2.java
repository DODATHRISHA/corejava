package com.arrays;

import java.util.ArrayList;

public class Merge2 {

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

		for (int i = 0; i < list1.size(); i++) {
			merge.add(list1.get(i));
		}

		for (int i = 0; i < list2.size(); i++) {
			merge.add(list2.get(i));
		}

		for (int i = 0; i < merge.size(); i++) {
			for (int j = 0; j < merge.size() - 1; j++) {
				if (merge.get(j) > merge.get(j + 1)) {
					int t = merge.get(j);
					merge.set(j, merge.get(j + 1));
					merge.set(j + 1, t);
				}
			}
		}
		System.out.println(merge);
	}

}
