package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnDependsOnMethodHA {
	@Test
	public void createAccount() {
		Reporter.log("Account create successfully", true);
		
	}
	@Test(dependsOnMethods = "createAccount")
	public void editAccount() {
		Reporter.log("Account edited successfully", true);
	}
	@Test(dependsOnMethods = "editAccount")
	public void deleteAccount() {
		Reporter.log("Account deleted successfully", true);
	}
	

}
