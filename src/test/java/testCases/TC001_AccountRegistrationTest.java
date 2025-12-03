package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	
	@Test(groups= {"Regression","Master"})
	public void verify_account_registration() throws InterruptedException {
		
		
		logger.info("***** Starting TC001_AccountRegistrationTest  ****");
		logger.debug("This is a debug log message");
		try {
		HomePage hp=new HomePage(driver);
		hp.clickMyaccount();
		logger.info("Clicked on MyAccount Link.. ");
		
		hp.clickRegister();
		logger.info("Clicked on Register Link.. ");
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		logger.info("Providing customer details...");
		regpage.setFirstName(randomString());
		regpage.setLastName(randomString());
		regpage.setEmail(randomString()+"@gamil.com");
		regpage.setTeliphone(randomNumber());
		String password=generatePassword();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		regpage.setNewsletter();
		regpage.setPrivacy();
		regpage.clickContinue();
		logger.info("Validating expected message..");
		
		
		String confmsg=regpage.getConfirmationmsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		logger.info("Test passed");
	}
		catch(Exception e){
			logger.error("Test failed: " + e.getMessage());
			Assert.fail("Test failed: " + e.getMessage());
		}
		finally{
			logger.info("***** Finished TC001_AccountRegistrationTest *****");
			}	
	}
}
