package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass{
	
	@Test(groups={"Regression","Master"}) // we cant say below methods dependson setup as depends on can be applied only on test methods.
	public void verify_account_registration()
	{
		try {
		logger.info("Starting TC_001_AccountRegistrationTest");
		
		HomePage hp=new HomePage(driver);
		logger.info("clicked on myaccount");
		hp.clickMyAccount();
		
		logger.info("click on register");
		hp.clickRegister();
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		logger.info("providing the customer details");
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString()+"@gmail.com");// randomly generated the email
		regpage.setTelephone(randomeNumber());
		
		String password=randomAlphaNumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Validating Expected Message");
		
		String confmsg=regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		
		catch(Exception e) {
			logger.error("Test failed");
			logger.debug("Debug logs"); // this will only be captured if we write DEBUG in the logxml file 
			Assert.fail();
		}
		
		
	}
	
	
	
	
}








