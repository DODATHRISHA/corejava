package collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

public class StudentList {

	public static void main(String[] args) {

		List<Integer> marks = new ArrayList<>();
		marks.add(80);
		marks.add(60);
		marks.add(90);
		marks.add(70);
		marks.add(60);
		marks.add(50);
		marks.add(100);

		System.out.println("fst collection:" + marks);

		List<Integer> marks2 = new ArrayList<>();
		marks2.add(10);
		marks2.add(20);
		marks2.add(30);
		marks.addAll(marks2);

		System.out.println("*****************");
		System.out.println("second collection:" + marks);
		System.out.println("***********");
		System.out.println(marks);
		System.out.println("************");
		System.out.println("size:" + marks.size());
		System.out.println(marks2.size());
		System.out.println("*************");
		/// get the value from collection
		System.out.println("get:" + marks.get(2));
		System.out.println(marks2.get(2));
		System.out.println("****************");
		/// replace the value
		System.out.println("set:" + marks.set(1, 1001));
		System.out.println(marks);
		System.out.println(marks2.set(1, 102));
		System.out.println(marks2);

		System.out.println("*************");
		/// check element is present or not
		System.out.println(marks.contains(90));
		System.out.println(marks2.contains(90));

		System.out.println("***************");
		/// index check where particular element appears in collection but it check fst
		/// to last
		System.out.println(marks.indexOf(60));
		System.out.println(marks2.indexOf(60));

		System.out.println("*************");
		/// it check where particular element is appears in collection but it check last
		/// to fst
		System.out.println(marks.lastIndexOf(60));
		System.out.println(marks2.lastIndexOf(60));

		System.out.println("*********************");
		/// remove the specified element
		System.out.println(marks.remove(3));
//		///java.lang.IndexOutOfBoundsException
//		System.out.println(marks2.remove(3));

		System.out.println("************");
		/// It removes all matching elements from one collection by comparing them with
		/// another collection.
		System.out.println(marks.removeAll(marks2));
		System.out.println("update marks:" + marks);

		System.out.println("**************");
		/// It retains (keeps) all matching elements in one collection by comparing them
		/// with another collection.
		System.out.println(marks.retainAll(marks2));

		if (marks.isEmpty()) {
			System.out.println(marks);
		} else {
			System.out.println("ok");
		}

		System.out.println("******************");
		System.out.println(marks2.toArray());
		System.out.println(marks2);

		System.out.println("**************");
		System.out.println(Comparator.naturalOrder());
		System.out.println(marks);
		System.out.println("***********************");
		System.out.println(Comparator.reverseOrder());
		System.out.println(marks2);

		ListIterator<Integer> l = marks2.listIterator();

		System.out.println("*************");
		while (l.hasNext()) {
			System.out.println(l.next());

		}
		 marks2.clear();
		 System.out.println(marks2);
		
//		System.out.println("***************");
//		System.out.println(marks.subList(0, 2));
		
	

	}

}
