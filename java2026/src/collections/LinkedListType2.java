package collections;

import java.util.LinkedList;
import java.util.List;

public class LinkedListType2 {

	public static void main(String[] args) {
		List<Integer> s = new LinkedList<>();

		s.add(1);
		s.add(2);
		s.add(3);
		s.add(4);
		s.add(5);

		/// add first element
		s.addFirst(0);
		/// add second element
		s.addLast(6);
		/// remove elements
		s.removeFirst();
		s.removeLast();

		System.out.println(s);
	}

}
