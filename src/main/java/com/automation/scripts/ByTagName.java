package com.automation.scripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByTagName {

	public static void main(String[] args){
		// TODO Auto-generated method stub
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        
        driver.get("https://www.amezon.in/");
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
		
        
        
        String ExpectedLink = "Sell";
        
        List <WebElement> alllinks =(List<WebElement>) driver.findElement(By.tagName("a"));
        
        for(WebElement we : alllinks)
        {
        	System.out.println(we.getText());
        	
        	
        }
        
        driver.findElement(By.linkText(ExpectedLink)).click();
        
        
	}

}
