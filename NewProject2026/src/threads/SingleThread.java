package threads;

public class SingleThread extends Thread 
{
	public void run()
	{
		System.out.println("This thread is running: "+currentThread().getName());
	}

	public static void main(String[] args) {
		SingleThread st1 = new SingleThread();
		st1.start();
		
	}

}
