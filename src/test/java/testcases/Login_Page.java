package testcases;

import org.testng.annotations.Test;

import base.BaseClass;

public class Login_Page extends BaseClass  {
	
	@Test
	public void Loginpage() throws InterruptedException {

		performLogin();

		Thread.sleep(3000);

		System.out.println("Login test completed.");

	}

}
