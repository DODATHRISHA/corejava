package collections;

public class CollectionTest7 {

	public static void main(String[] args) {
		Object[] objs = new Object[10];

		objs[0] = "trisha";
		objs[1] = 100;
		objs[2] = 200.5;
		objs[3] = 200.5F;
		objs[0] = 200L;

		for (Object o : objs) {
			System.out.println(o);
		}

	}

}
