package collections;

import java.util.ArrayList;
import java.util.List;

public class CollectionEven {

	public static void main(String[] args) {

		List<Integer> l = new ArrayList<>();

		l.add(24);
		l.add(35);
		l.add(44);
		l.add(57);
		l.add(25);
		l.add(86);
		l.add(4);
		l.add(79);

		int evenCount = 0;
		int oddCount = 0;
		for (Integer num : l) {

			if (num % 2 == 0) {
				evenCount++;
			} else {
				oddCount++;
			}
		}

		System.out.println("even count:" + evenCount);
		System.out.println("odd count:" + oddCount);
	}

}
