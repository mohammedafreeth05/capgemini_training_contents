package com.orangehrm.selenium_ui.objectrepository_test;

//import org.junit.Assert;
import org.testng.annotations.Test;

//import bseclass.base_class;
import generic_utility.base_class_utility;

public class termination_test extends base_class_utility  {
@Test
public void testTermination() throws InterruptedException {
	dp.clickPimlink();
	pp.clickConfigdropdown();
	pp.clickTerminationlink();
	tp.clickAddbtn();
	tp.setReasonfield("chumma");
	tp.clickSavebtn();
	boolean temp=tp.verifyTerminationReason("chumma");
	org.testng.Assert.assertTrue(temp,"Reason was not added");
	System.out.println("reason was added");
	
}
}
