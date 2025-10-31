package org.ictkerala.test.testcases;

import org.ictkerala.test.pages.LoginPage;

public class LoginTest extends Configuration{
	LoginTest() {
		
		setUp();
		obj=new LoginPage(driver);
		
	}
	LoginPage obj;

//	public void setDetails() {
//		setUp();        //for creating constructors.
//		obj=new LoginPage(driver);
		
//	}
	public void tc001() {
		
		obj.setUsername("test");
		obj.setPassword("test");
		obj.setClick();

	}
	public void tc002() {
		obj.setUsername("standard_user");
		obj.setPassword("secret_sauce");
		obj.setClick();
	}

}
