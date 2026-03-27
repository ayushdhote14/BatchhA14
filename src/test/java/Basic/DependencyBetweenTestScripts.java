package Basic;
//import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class DependencyBetweenTestScripts {
	@Test(priority = 0)
	public void creatAccount() {
		System.out.println("create Account");;
		//fail("Account is not created....!");
	}

	@Test(priority = 2,dependsOnMethods = "creatAccount")
	public void updateAccount() {
		System.out.println("update Account");
	}
	@Test(priority = 1,dependsOnMethods = {"creatAccount","updateAccount"})
	public void deleteAccount() {
		System.out.println("delete Account");
	}
}
