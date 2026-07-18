package com.automation.scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddEmployee {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();	
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name= 'password']")).sendKeys("admin123");	
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		
		driver.findElement(By.xpath("//span[text() = 'PIM']")).click();	
		driver.findElement(By.xpath("//a[text() = 'Add Employee']")).click();
		
		String firstName = "Pooja";
		String middleName = "Shrikrushna";
		String lastName = "Ingle";
		String ExpectedName = firstName +" "+ lastName;
		
		driver.findElement(By.name("firstName")).sendKeys(firstName);
		driver.findElement(By.name("middleName")).sendKeys(middleName);
		driver.findElement(By.name("lastName")).sendKeys(lastName);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("oxd-form-loader")));
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Thread.sleep(3000);
		
		String actual_name = driver.findElement(By.xpath("//div[@class = 'orangehrm-edit-employee-name']/h6")).getText();
		System.out.println("Actual Name = " + actual_name);
				
				if(ExpectedName.equalsIgnoreCase(actual_name))
					System.out.println("Test Passed .. Employee Added Correctly");
				else
					System.out.println("Test Failed .. Employee Not Added Correctly");
				
	}

}
