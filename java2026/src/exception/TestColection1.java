package exception;

import java.util.ArrayList;
import java.util.Collection;

public class TestColection1 {

	public static void main(String[] args) {
		Collection<String> fruits = new ArrayList<>();
		fruits.add("mango");
		fruits.add("apple");
		fruits.add("pine apple");
		fruits.add("grapes");
		
		Collection<String> vegetables = new ArrayList<>();
		vegetables.add("mirchi");
		vegetables.add("tomota");
		vegetables.add("potato");
		vegetables.add("brinjal");
		
		System.out.println(vegetables);
		
		fruits.retainAll(vegetables);

	}

}
