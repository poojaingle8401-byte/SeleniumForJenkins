//////////work till Skill
// 3. https://demo.automationtesting.in/Register.html
// Fill this entire Form


package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Select_dropdown {

	public static void main(String[] args) throws InterruptedException {

		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
			
	        //login
			driver.get("https://demo.automationtesting.in/Register.html");
			driver.manage().window().maximize();
			
			 driver.findElement(By.cssSelector("input[type*='text']")).sendKeys("Pooja");
			 //driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Ingle");
			 driver.findElement(By.cssSelector("input[placeholder='Last Name']")).sendKeys("Ingle");
			 
			 driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Pune, Maharashtra");
			 
			 driver.findElement(By.cssSelector("input[type*='em']")).sendKeys("abcd123@gmail.com");
			 
			 driver.findElement(By.cssSelector("input[type*='tel']")).sendKeys("9552611739");
			 
			 driver.findElement(By.xpath("//input[@value='Male']")).click();
			 Thread.sleep(2000);
			 driver.findElement(By.xpath("//input[@value='FeMale']")).click();
			 
			 driver.findElement(By.xpath("//input[@value='Cricket']")).click();
			 driver.findElement(By.xpath("//input[@value='Movies']")).click();
			 driver.findElement(By.xpath("//input[@value='Hockey']")).click();
			 
			 
			 
			 driver.findElement(By.id("msdd")).click();
			driver.findElement(By.xpath("//a[text()='English']")).click();
		 
			 WebElement x = driver.findElement(By.id("Skills"));
			 Select s1 = new Select(x);
			 s1.selectByValue("Engineering");
			 
			driver.findElement(By.id("countries")).click();
			
			
			 
			 
			 driver.findElement(By.xpath("//span[@role='textbox']")).click();
			 
			driver.findElement(By.id("yearbox")).click();
			driver.findElement(By.xpath("//input[@value='1997']")).click(); 
			 
			
			
			driver.findElement(By.xpath("//input[@value='1997']")).click(); 
			driver.findElement(By.xpath("//input[@placeholder='Month']")).sendKeys("May");
			
			
			driver.findElement(By.id("daybox")).click();
			driver.findElement(By.xpath("//input[@value='31']")).click(); 
			
			driver.findElement(By.id("firstpassword")).sendKeys("Pooja55");
			driver.findElement(By.id("secondpassword")).sendKeys("Pooja55");
			
			
			 
			 
		        
			driver.findElement(By.id("submitbtn")).click();			

			

	}

}
