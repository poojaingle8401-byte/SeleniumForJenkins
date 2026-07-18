package test;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test(priority =1 )
	public void checkLoginPageTitle()
	{
		
		LoginPage lp = new LoginPage(driver);
		
		String actualTitle = lp.getTitle();
		String expectedTitle = "OrangeHRM";
		
		Reporter.log("Page title : " +actualTitle, true );
		
		//System.out.println("Git changes - see in console");
		
		Assert.assertEquals(actualTitle, expectedTitle);
				
				
	}
	
	@Test(priority =2 , enabled = false)
	public void checkValidLogin()
	{
		LoginPage lp = new LoginPage(driver);
		
		String uname = p.getProperty("username");
		String pwd = p.getProperty("password");
		
		lp.login(uname, pwd);
		
		boolean status = lp.isDashboardDisplayed() && lp.isLoginButtonAbsent();
		
		Reporter.log("Valid login result " +status, true);
		
		Assert.assertTrue(status);
		
	}
	
    @Test(dataProvider = "loginData", priority = 3, enabled = false)
    public void verifyLogin(String uname, String pwd, boolean expected) throws InterruptedException 
    {

    	LoginPage lp = new LoginPage(driver);
    	
        lp.login(uname, pwd);

        boolean actual;

        if(expected == true)
        {
            actual = lp.isDashboardDisplayed() && lp.isLoginButtonAbsent();
        }
        
        else
        {
            actual = lp.isErrorMessageDisplayed() && !lp.isLoginButtonAbsent();
        }
        
        Reporter.log("Application Validation Result : " + actual, true);
        
        if(actual)
        {
           Reporter.log("Test Passed", true);
        }
        
        else
        {
            Reporter.log("Test Failed", true);
        }

        Assert.assertTrue(actual);
        
       
    }
        @DataProvider(name = "loginData")
        public Object[][] getData() 
        {

            return new Object[][] {
                {"Admin", "admin123", true},
                {"Admin", "wrong", false},
                {"wrong", "admin123", false},
                {"wrong", "wrong", false}
            };
        } 

	

}