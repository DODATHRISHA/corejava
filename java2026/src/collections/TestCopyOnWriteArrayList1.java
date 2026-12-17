package collections;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

//fail-fast and fail-safe
//while iterating elements if we try to add any elements to the list then we will get
//runtime exception is java.util.ConcurrentModificationException

//CopyOnWriteArrayList:if we use CopyOnWriteArrayList
//we will not get any concurrentmodificationexception and for every iteration the value are adding successfully is the concept called fail safe behaviour 

//where arraylist methods are not syenchronized and not a thread safe 
//where as Copyonwritearraylist methods are syenchronuzed and thread safe so we will not get exception at runtime





public class TestCopyOnWriteArrayList1 {

	public static void main(String[] args) {
		List<Integer> list = new CopyOnWriteArrayList<>();
		
		list.add(50);
		list.add(60);
		list.add(70);
		list.add(80);
		list.add(90);
		
		Iterator<Integer> itr = list.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
			list.add(100);
		}
       System.out.println(list);
	}

}
