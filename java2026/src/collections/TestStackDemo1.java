package collections;

import java.util.Stack;

//stack:lifo(last in first out)
public class TestStackDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		// craetes an empty stack
		Stack<String> s = new Stack<>();
		
		//push== add
		s.push("java");
		s.push("python");
		s.push("sql");
		s.push("bs");
		s.push("jdbc");
		
		System.out.println(s.empty());
		//peek means take
		System.out.println(s.peek());
		
		System.out.println(s.pop());
		// return 1 based position
		System.out.println(s.search("sql"));
		System.out.println(s);

	}

}
