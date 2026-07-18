package com.automation.scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Chechpoints {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();	
		driver.manage().window().maximize();

		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String expectedTitle ="OrangeHRMwwww";  //fail
		//String expectedTitle ="OrangeHRMwwww";  //pass
		
		String actualTitle =driver.getTitle();
		
		System.out.println("Actual Title is :" +actualTitle);
		
		if(actualTitle.contentEquals(expectedTitle))
		System.out.println("Test case passed");
		
		else
			System.out.println("Test case failed");
	}

}
