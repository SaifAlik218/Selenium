package threads;

public class ThreadDemo extends Thread 
{
	public void thread()
	{
		System.out.println("Thread is running");
	}
	public static void main(String[] args) {
		ThreadDemo d1 = new ThreadDemo();
		d1.thread();
		System.out.println("Main");
	}

}
