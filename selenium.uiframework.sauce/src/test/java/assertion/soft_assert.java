package assertion;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class soft_assert {
	@Test
	public void demoTest() {
		String expectedTitle="PECC";
		String actualTitle="PECEEE";
		
		//soft assertion equals
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(actualTitle,expectedTitle);//fail
		
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		sa.assertAll();//it will behave like hard assert
	}
}
