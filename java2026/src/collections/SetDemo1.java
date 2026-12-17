package collections;

import java.util.HashSet;
import java.util.Set;

public class SetDemo1 {
	
	public static void main(String[] args) {
	Set<Integer> s = new HashSet<>();
	
	s.add(17);
	s.add(10);
	s.add(6);
	s.add(1);
	s.add(16);
	s.add(34);
	s.add(32);
	s.add(49);
	s.add(7);
	s.add(4);	
	
	System.out.println(s);
	//output:[16, 32, 17, 1, 49, 34, 4, 6, 7, 10]
	}

}
