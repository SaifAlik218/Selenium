package testNG;

import org.testng.annotations.Test;

public class Demo1 {
	@Test(priority = 2)
	public void sanity() {
		System.out.println("Sanity test");
	}

	@Test(priority = 1)
	public void smoke() {
		System.out.println("Smoke test");
	}

	@Test(priority = -1)
	public void integration() {
		System.out.println("integration test");
	}
}
