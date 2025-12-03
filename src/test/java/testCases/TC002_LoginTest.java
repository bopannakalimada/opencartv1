package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	
	@Test(groups= {"Sanity","Master"})
	public void verify_login() {
		logger.info("***** Starting TC002_LoginTest  ****");
		try {
		HomePage hp=new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targerPage=macc.isMyAccountPageExists();
		Assert.assertEquals(targerPage, true,"login failed");
		//Assert.assertTrue(targerPage);
		}
		catch (Exception e) {
			Assert.fail();
		}
		finally {
		logger.info("***** Finished TC002_LoginTest  ****");
		}
	}
}
