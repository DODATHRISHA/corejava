//package collections;
//
//import java.util.ArrayList;
//import java.util.Comparator;
//import java.util.Iterator;
//import java.util.List;
//import java.util.ListIterator;
//
//public class TestCollection3 {
//
//	public static void main(String[] args) {
//		List<Integer> num = new ArrayList<>();
//		
//		num.add(10);
//		num.add(20);
//		num.add(30);
//		num.add(40);
//		num.add(50);
//		num.add(60);
//		
//		Iterator<Integer> itr = num.iterator();
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//		}
//		System.out.println("*****************");
//		
//		ListIterator<Integer> litr = num.listIterator();
//		
//		while(litr.hasNext()) {
//			System.out.println(litr.next());
//		}
//		
//		System.out.println("_____________________");
//		
////		while(itr.hasPrevious()) {
//			System.out.println(litr.previous());
//			
//		}
//		 num.sort(Comparator.naturalOrder());
//		System.out.println(num);
//		
//		 num.sort(Comparator.reverseOrder());
//			System.out.println(num);
//
//	}
//
//}
