package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC_001Register extends BaseClass{
	
	@Test(priority= 1,      groups = {"sanity"})
	
	public void register()
	
	{
		logger.info("****starting of test cases****");
		logger.info("****started register of test cases****");

		
		HomePage hp=new HomePage(driver);
		hp.clickRegister();
		logger.info("******validation of my account test cases******* ");

		
		RegisterPage rp=new RegisterPage(driver);
		rp.firstName("Rahul");
		rp.lastName("Raj");
		rp.addressName("");
		rp.cityName("Lalganj");
		rp.stateName("Bihar");
		rp.zipcodeNum("844121");
		rp.phoneNum("7700802917");
		rp.ssnName("123456");
		rp.usernameName("Abhi123@");
		rp.custPass("abc123");
		rp.confPass("abc123");
		rp.clickRegister();
				
		logger.info("******end of register test cases******* ");

	}
	
	@Test(priority= 2,      groups = {"sanity"})

	
	public void register01()
	
	{
		logger.info("****starting of test cases****");
		logger.info("****started register of test cases****");

		
		HomePage hp=new HomePage(driver);
		hp.clickRegister();
		logger.info("******validation of my account test cases******* ");

		
		RegisterPage rp=new RegisterPage(driver);
		rp.firstName("Rahul");
		rp.lastName("Raj");
		rp.addressName("Purainiya");
		rp.cityName("Lalganj");
		rp.stateName("Bihar");
		rp.zipcodeNum("844121");
		rp.phoneNum("7700802917");
		rp.ssnName("123456");
		rp.usernameName("Abhi123@");
		rp.custPass("abc123");
		rp.confPass("abc123");
		rp.clickRegister();
				
		logger.info("******end of register test cases******* ");

}}
