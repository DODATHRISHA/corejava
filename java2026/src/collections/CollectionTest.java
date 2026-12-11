package collections;
//Collection to Array-------sir
//Array to collection---------hstl
import java.util.ArrayList;

public class CollectionTest {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		
		Object[] a= num.toArray();
		
		for(Object o:a) {
			System.out.println(o);
		}
		
//		String[] strList = names.toArray(new String[name.size()]);

	}

}
