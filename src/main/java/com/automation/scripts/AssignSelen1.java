package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignSelen1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		 WebDriver driver = new ChromeDriver();

			driver.manage().window().maximize();

			driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");

			driver.findElement(By.name("firstname")).sendKeys("Pooja");
			
			driver.findElement(By.name("lastname")).sendKeys("Ingle");
			
			driver.findElement(By.name("email")).sendKeys("poojaingle8401@gmail.com");
			
			driver.findElement(By.name("telephone")).sendKeys("9552611739");
			
			driver.findElement(By.name("password")).sendKeys("Pooja@55");
			
			driver.findElement(By.name("confirm")).sendKeys("Pooja@55");
			
			driver.findElement(By.name("newsletter")).click();
			
			//driver.findElement(By.linkText("Privacy Policy")).click();
			
			//driver.findElement(By.partialLinkText("Policy")).click();
			
			driver.findElement(By.name("agree")).click();
			
			driver.findElement(By.xpath("/html/body/div[2]/div/div/form/div/div/input[2]")).click();
			
			
	}

}
