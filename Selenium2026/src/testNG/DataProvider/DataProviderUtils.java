package testNG.DataProvider;

import org.testng.annotations.DataProvider;

public class DataProviderUtils {
	@DataProvider(name = "SignInpage")
	public Object[][] data() {
		return new Object[][] { {"saif", "saifali900@gmail.com", "12344@g" } };
	}
}
