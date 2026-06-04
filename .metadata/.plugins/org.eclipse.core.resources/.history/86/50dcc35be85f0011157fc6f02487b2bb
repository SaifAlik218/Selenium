package automationExercise.DataProviderUtilsAutomationExercise;

import org.testng.annotations.DataProvider;

public class DataProviderUtils {

    @DataProvider(name = "Signup_Page")
    public Object[][] username() {
        SignupTestData user = new SignupTestData(
            "Saifalik",             // userName
            "saif1234@1234",        // password
            "8",                    // birthDay
            "March",                // birthMonth
            "2019",                 // birthYear
            "Khan",                 // lastName
            "TestYantra",           // company
            "304 singapore drive",  // address
            "Singapore",            // country
            "Karnataka",            // state
            "Bangalore",            // city
            "560114",               // zipCode
            "8147100694"            // mobileNumber
        );
        return new Object[][] { { user } };
    }
}
