package collections;
//equals hashCode
import java.util.ArrayList;
import java.util.Collection;

public class CollectionTest2 {

	public static void main(String[] args) {
		/// compare the specified object with this collection for equality.
		Collection<Integer> a1 = new ArrayList<>();
		a1.add(20);/// 31*1+20=51
		a1.add(10);/// 31*51+10=1581 final=1581+10=1591

		Collection<Integer> a2 = new ArrayList<>();
		a2.add(10);/// 31*1+10=41
		a2.add(20);/// 31*41+20=1271 final=1271+20=1291

		///RETURN THE HASHCODE 
		System.out.println(a1.equals(a2));

	}

}
