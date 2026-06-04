package threads;

import java.util.Iterator;

public class MultiThreading extends Thread 
{
	public void run()
	{
		for (int i = 0;i <= 3; i++) {
			System.out.println(Thread.currentThread().getName()+ " ....is running ");
			try {
				Thread.sleep(2000);
			} catch (Exception e) {
				System.out.println(e);
			}
		}
		
	}
	public static void main(String[] args) {
		MultiThreading m1 = new MultiThreading();
		MultiThreading m2 = new MultiThreading();
		Thread m3 = new MultiThreading();
		m1.start();
		m2.start();
		m3.start();
	}

}
