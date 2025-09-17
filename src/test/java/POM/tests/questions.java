package POM.tests;

import org.testng.annotations.Test;

import POM.TestComponents.BaseTest;

public class questions extends BaseTest {
	
	@Test
	public void switchandclosewindows() {
		
		driver.get("https://www.facebook.com/");
	}
	

}
