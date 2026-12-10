package collections;

import java.util.ArrayList;
import java.util.Collection;

//add addALL clean contains conatinsALL
//remove removeAll
public class CollectionTest1 {

	public static void main(String[] args) {

		Collection<String> animal = new ArrayList<>();

		animal.add("Dog");
		animal.add("Cat");
		animal.add("Monkey");
		animal.add("Tiger");
		animal.add("Lion");
		animal.add("Frog");

		System.out.println("animal:"+animal);
		System.out.println("**********************");

		Collection<String> fruits = new ArrayList<>();

		fruits.add("Mango");
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Kiwi");
		fruits.add("Pie apple");

		System.out.println("fruits:"+fruits);
		System.out.println("******************");

		Collection<String> total = new ArrayList<>();
		///add all of the elements in the specified collection to this collection
		total.addAll(animal);
		total.addAll(fruits);
		animal.clear();//remove all of the element from the collection (optional operator)
		System.out.println("total:"+total);
		System.out.println("******************");
		
		Collection<String> movie = new ArrayList<>();
		
		System.out.println(total.contains("Banana"));
		System.out.println(total.containsAll(animal));
		System.out.println(total.containsAll(movie));

	}

}
