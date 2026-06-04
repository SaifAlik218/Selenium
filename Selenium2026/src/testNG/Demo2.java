package testNG;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class Demo2 {
	@Test(invocationTimeOut = 1)
	public void sanity() {
		System.out.println("Sanity test");
	}

	@Test(invocationCount = 3)
	public void smoke() {
		System.out.println("smoke test");
		fail();
	}

	@Test(invocationTimeOut = 1, dependsOnMethods = "smoke")
	public void adhoctest() {
		System.out.println("adhoc test");
	}
}
