package com.orangehrm.selenium_ui.objectrepository_test;
import org.testng.annotations.Test;

//import bseclass.base_class;
import generic_utility.base_class_utility;

public class recruitmentpage_test extends base_class_utility{
	//WebDriver driver;
	 @Test
	 public void addvacancymethod() {
		 dp.clickRecruitmentlink();
		 rp.addvacancy("automation engineer","post for automation engineer","Naveen","10");
}
}