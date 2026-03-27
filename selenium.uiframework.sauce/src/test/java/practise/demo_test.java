package practise;

import java.lang.reflect.Method;

import org.testng.annotations.Test;

import generic_utility.demo_baseclass;

public class demo_test extends demo_baseclass{
	@Test(priority = 0)
	public void logIn(Method m1) {
		System.out.println("executing "+m1);
	}
	@Test(dependsOnMethods = "logIn")
	public void addEmployee(Method m2) {
		System.out.println("executing "+m2);
	}
	@Test(dependsOnMethods = "logIn")
	public void logOut(Method m3) {
		System.out.println("executing "+m3);
	}
	//Method class passes the current method name as argument to method body like m1 stores "logIn" method_name and prints the method name in the body
//	output
//	Executing beforesuite
//	Executing beforetest
//	Executing beforeclass
//	Executing beforemethod
//	executing public void practise.demo_test.logIn(java.lang.reflect.Method)
//	Executing aftermethod
//	Executing beforemethod
//	executing public void practise.demo_test.addEmployee(java.lang.reflect.Method)
//	Executing aftermethod
//	Executing beforemethod
//	executing public void practise.demo_test.logOut(java.lang.reflect.Method)
//	Executing aftermethod
//	Executing afterclass
//	Executing aftertest
//	Executing aftersuite
}
