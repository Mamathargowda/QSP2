package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnEnabledHA {

	@Test(groups = "SmokeTest")
	public void createAccount() {
		Reporter.log("Account create successfully", true);
		
	}
	@Test(groups = "SmokeTest")
	public void editAccount() {
		Reporter.log("Account edited successfully", true);
	}
	@Test(groups = "RegressionTest")
	public void deleteAccount() {
		Reporter.log("Account deleted successfully", true);
	}

}
