package test;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.PIMPage;


public class PIMTest extends BaseTest{
	
	@Test
	public void verifyAddEmployee() throws InterruptedException
	{
		LoginPage lp = new LoginPage(driver);
		PIMPage pim = new PIMPage(driver);	
		
		String uname = p.getProperty("username");
    	String pwd = p.getProperty("password");
    	
        lp.login(uname, pwd); 
        
        String firstName = "Pooja";
		String middleName = "S";
		String lastName = "Ingle";
		
		String expectedName = firstName + " " + lastName;
		
		pim.addEmployee(firstName, middleName, lastName);
		
String actualName = pim.getEmployeeName();
		
		System.out.println("Expected Name : " + expectedName);
		System.out.println("Actual Name : " + actualName);
		
		Assert.assertEquals(actualName, expectedName);
	    Reporter.log("Add Employee Test PASSED", true);
	    
	    Thread.sleep(5000);
	    
        Thread.sleep(10000);
	}

}