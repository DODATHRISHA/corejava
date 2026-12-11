package collections;

import java.util.ArrayList;
import java.util.List;

public class MIissingnum {

	public static void main(String[] args) {
		List<Integer> num = new ArrayList<>();

		num.add(101);
		num.add(103);
		num.add(105);
		num.add(107);

		for (int i = num.get(0); i < num.size() ; i++) {
			boolean found = false;

			for (int j = 0; j < num.size(); j++) {

				if (i == num.get(j)) {
					found = true;
				}
			}
			if(!found) {
				System.out.println(i);
			}

		}

	}

}
