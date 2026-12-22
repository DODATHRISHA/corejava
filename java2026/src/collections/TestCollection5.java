package collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollection5 {

	public static void main(String[] args) {
		List<Integer> num = new ArrayList<>();

		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		num.add(70);
		num.add(80);

		System.out.println(num);// 40 50 60 

		// fromindex inclusive and toindex exclusive
		List<Integer> numsub = num.subList(3, 6);
		System.out.println(numsub);

		numsub.add(100);
		numsub.add(200);

		System.out.println(numsub);//[10, 20, 30, 40, 50, 60, 100, 200, 70, 80]
		System.out.println(num);

	}

}
