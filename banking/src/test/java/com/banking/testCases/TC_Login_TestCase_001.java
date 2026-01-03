package com.banking.testCases;

import org.testng.annotations.Test;
import com.banking.pageObjects.LoginPage;

public class TC_Login_TestCase_001 extends BaseClass 
{
	@Test
	public void logintest() 
	{
		driver.get(baseURL);
		
		LoginPage lp = new LoginPage(driver);
		lp.setPassword(username);
		lp.setUserName(password);
		lp.clickSubmit();
	}

}
