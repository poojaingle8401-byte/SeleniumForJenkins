package com.automation.scripts;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Try3XPath {

	public static void main(String[] args) {
		
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/checkbox");
		driver.manage().window().maximize();
		
		WebElement x = driver.findElement(By.xpath("//span[@ role='checkbox' and aria-label = 'Select Word File.doc']"));
		x.click();

	}

}
