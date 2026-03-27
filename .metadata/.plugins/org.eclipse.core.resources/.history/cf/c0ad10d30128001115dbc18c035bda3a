package com.orangehrm.selenium_ui.objectrepository_test;

//import java.util.List;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import generic_utility.base_class_utility;

//import com.orangehrm.seleniumuiframework.genericutility.Base;
//import com.orangehrm.seleniumuiframework.genericutility.BaseClass;
//import com.orangehrm.seleniumuiframework.object_repository.AddCandidatePage;
//import com.orangehrm.seleniumuiframework.object_repository.CandidatePage;
//import com.orangehrm.seleniumuiframework.object_repository.Dashboard;
//import com.orangehrm.seleniumuiframework.object_repository.Recruitment;

public class addCandidateTest extends base_class_utility {
	@Test
	public void testMethod() throws InterruptedException {

		dp.clickRecruitmentlink();;
		rp.clickAddbtn();
		
		
		acp.addCandidate("Naveen", "kumar", "k", "naveen123@gmail.com", "1234567890");

		acp.clickCandidatesTab();
		
		boolean temp=acp.ValidateCandidateList("Naveen");
		
		
		Assert.assertTrue(temp, "Candidate was NOT found in the table");
		System.out.println("Candidate was found in the table");


	}
	
}
