package collections;
import java.util.LinkedList;
import java.util.List;

public class LinkedList1 {

	public static void main(String[] args) {
		
		List<Integer> l = new LinkedList<>();
		
		l.add(5);
		l.add(2);
		///add first position
		l.addFirst(1);
		///add last position
		l.addLast(6);
		///remove fist element
		l.removeFirst();
		
		System.out.println(l);
		
		
		
	}

}
