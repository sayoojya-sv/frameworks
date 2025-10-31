package org.ictkerala.test.testcases;

import java.time.Duration;

import org.ictkerala.test.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestMain {

	public static void main(String[] args) {
				
		LoginTest obj=new LoginTest();
//		obj.setDetails();  //used to call only the testcases. create constructors.
		obj.tc001();
		obj.tc002();
	}

}
