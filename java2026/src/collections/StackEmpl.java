package collections;

import java.util.Stack;

public class StackEmpl {

	public static void main(String[] args) {

		Stack<Character> brackets = new Stack<>();
		String s = " [{()}]";

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == '[' || ch == '{' || ch == '(') {
				brackets.push(ch);
			} else if (ch == ')' || ch == '}' || ch == ']') {
				if (brackets.empty()) {
					System.out.println(false);
					return;
				}
				char top = brackets.pop();
				if ((ch == ')' && top != '(') || (ch == '}' && top != '{') || (ch == ']' && top != '[')) {
					System.out.println(false);
					return;
				}

			}
		}
		System.out.println(brackets.empty());
	}
}