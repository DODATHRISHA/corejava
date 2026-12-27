package collections;

import java.util.HashSet;
import java.util.Set;

public class HashMapExp1 {

	public static void main(String[] args) {
		Set<Integer> s = new HashSet<>();
		s.add(19);///19%16=3
		s.add(23);///23%16=7
		s.add(32);///32%16=0
		s.add(45);///45%16=13
		s.add(58);///58%16=10

		System.out.println(s);

	}

}
