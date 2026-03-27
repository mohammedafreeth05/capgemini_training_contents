package testing;

import org.testng.annotations.Test;

public class depends_on_test {
	@Test
	public void loginTest() {
		System.out.println("executing login");
	}
	@Test(dependsOnMethods = "loginTest")
	public void logoutTest() {
		System.out.println("executing logout");
	}
}
