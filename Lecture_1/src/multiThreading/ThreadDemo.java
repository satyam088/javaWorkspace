package multiThreading;

public class ThreadDemo extends Thread {
	public static void main(String args[]) {
		ThreadDemo td1 = new ThreadDemo();
		td1.run();
	}
	public void run() {
		System.out.println("From Thread Demo");
	}
}
