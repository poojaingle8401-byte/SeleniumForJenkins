package com.automation.scripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingWebTables {

	public static void main(String[] args) {

		
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		
		
		// print all rows and columns
		WebElement mytable = driver.findElement(By.xpath("//table[@id='product' and @name = 'courses']"));
		
		List<WebElement> all_rows = mytable.findElements(By.tagName("tr"));
		
		int total_rows = all_rows.size();
		
		for(int i=1; i<total_rows; i++)
		{
			List<WebElement> all_colums = all_rows.get(i).findElements(By.tagName("td"));
			
			int total_colums = all_colums.size();
			
			for(int j=0; j<total_colums; j++)
			{
				System.out.println(all_colums.get(j).getText());
			}
			
		}
			
			// Print only second course price
		List<WebElement> sec_row = all_rows.get(2).findElements(By.tagName("td"));
		String secondCoursePrice = sec_row.get(2).getText();
		
		        System.out.println("Second Course Price is: " + secondCoursePrice);
		        
		        
		        
		     // 2. SEARCH FOR A VALUE IN THE TABLE
				// e.g Search for a particular Course and Find its price
				
				String expectedname = "WebSecurity Testing for Beginners-QA knowledge to next level";
				String actualname = "";
				int flag = 0; // flag will be used to tell us if name is present in table , flag = 1 , then name is present
						
				// Locate the Table Using xpath
				WebElement mytable1 = driver.findElement(By.xpath("//table[@id = 'product' and @name = 'courses']"));
						
				List<WebElement> all_rows1 = mytable.findElements(By.tagName("tr"));
				
				int total_rows1 = all_rows.size();
				
				// Start the Loop From row 1 ; since row 0 had headings
				for (int i = 1; i < total_rows; i++) 		
				{
					// Locate All Cells of the Row , and store in a List
					List<WebElement> all_columns  = all_rows.get(i).findElements(By.tagName("td"));
					
					// Get the text of cell 1 of the row (cells start from 0 , so name is in cell 1 , cost will be in cell 2 )
					actualname = all_columns.get(1).getText();
					if (expectedname.contentEquals(actualname))
					{
						System.out.println("Course Name : " + expectedname + "  , Course Cost : " + all_columns.get(2).getText());
						flag = 1;
						break;
					}
				} 
				if (flag == 0)
					System.out.println("Course Name : " + expectedname + " Not Found in Table"); 
				
				driver.quit();
		       
		}

	}
	



