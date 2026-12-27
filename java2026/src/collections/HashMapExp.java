package collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapExp {

	public static void main(String[] args) {

		String str = "Hello everyone";
		Map<Character, Integer> a = new HashMap<>();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (a.containsKey(ch)) {
				a.put(ch, a.get(ch) + 1);
			} else {
				a.put(ch, 1);
			}
		}

		System.out.println(a);

	}

}
