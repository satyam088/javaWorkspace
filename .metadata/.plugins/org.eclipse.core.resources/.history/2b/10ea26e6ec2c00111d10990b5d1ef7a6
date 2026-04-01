package multiThreading;

public class ThreadDemo2 implements Runnable {

	@Override
	public void run() {
			System.out.println("Form run method");
	}
	public static void main(String args[]) {
		ThreadDemo2 td2 = new ThreadDemo2();
//		td2.run();
		Thread t1 = new Thread(td2, "MY THREAD");
//		t1.run();
		t1.setPriority(10);
		System.out.println(t1);
		System.out.println(t1.currentThread().isAlive());
		t1.start();
		
		
	}

}
