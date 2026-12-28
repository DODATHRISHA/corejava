package collections;

public class TestThread extends Thread {

	public void run() {
		System.out.println("run");

	}

	public void Even() {
		for (int i = 0; i < 20; i++) {
			if (i % 2 == 0) {
				System.out.println("even num:" + i);
			} else {
				System.out.println("odd:" + i);
			}
		}
	}

	public void display() {
		System.out.println("display");
	}

	public static void main(String[] args) {

		TestThread t = new TestThread();
		TestThread t2 = new TestThread();
		TestThread t3 = new TestThread();

		System.out.println(currentThread());
		t2.start();
		t.start();
		t3.start();
		t.Even();

	}

}
