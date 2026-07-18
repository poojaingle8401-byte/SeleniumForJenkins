
/////////////done
// 2. https://rahulshettyacademy.com/AutomationPractice/
// A. select any 1 radio button
// B. From the course table , get the price for course "Selenium Webdriver with Java Basics + Advanced + Interview Guide" and print in the console
// C. Select 'Option2' from the Dropdown List  
// D. Click on the 'Option1' checkbox



package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Radio_btn {

	private static final WebElement Select = null;
	private static final WebElement Catagory = null;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		

			
				
				
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
				
				driver.get("https://rahulshettyacademy.com/AutomationPractice/");
				driver.manage().window().maximize();
				
				//A
				driver.findElement(By.name("radioButton")).click();
				
				//B
				//WebElement x = driver.findElement(By.xpath("/html/body/div[3]/div[1]/fieldset/table/tbody/tr[2]/td[3]")); 
				  
				WebElement x = driver.findElement(By.xpath("//td[text()='Rahul Shetty']/parent::tr/td[3]")); 
				
				  
				System.out.println("Price of course is : " + x.getText());
				
				//C
				WebElement catagory = driver.findElement(By.id("dropdown-class-example"));
				Select si = new Select(catagory);
				
				
				si.selectByValue("option2");
				Thread.sleep(2000);
				
				//D
				WebElement catagory1 = driver.findElement(By.id("dropdown-class-example"));
				Select si1 = new Select(catagory1);
				
				si1.selectByVisibleText("Option1");
				Thread.sleep(2000);
				
				
				
	}

}
