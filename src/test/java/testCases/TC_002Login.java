package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_002Login extends BaseClass{
	
	@Test(groups = {"smoke"})
	
	public void login()
	
	{
		logger.info("******starting of test cases login******* ");

		
		try {
		
		HomePage hp1=new HomePage(driver);
		hp1.setUsername(p.getProperty("User_Name"));
		hp1.setPassword(p.getProperty("Password"));
		hp1.clicklogin();
		logger.info("******validation of my account test cases******* ");

		
		MyAccountPage macc = new MyAccountPage(driver);
       // boolean targetPage = macc.isMyaccountPageexist();
        boolean targetPage01=macc.isAccountservices();
        
        Assert.assertEquals(targetPage01,"srdsds");
        
      // Assert.assertTrue(targetPage, "Welcome abcd01");
        
		logger.info("******test cases pass******* ");

       
   } 
	catch (Exception e) 
		{
       
		logger.info("******test cases fail******* ");

       Assert.fail("Test case failed due to exception: " + e.getMessage());
       logger.info("***end of test case");  
		}
			
	}
}


