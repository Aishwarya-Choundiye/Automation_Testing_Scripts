package at.automation_tprgms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoqatesting 
{
	public static void main(String args[]) 
	{
		//launch browser
		ChromeDriver driver=new ChromeDriver();
	
		//maximize the window
		driver.manage().window().maximize();
		
		//open the website
		driver.get("https://demoqa.com/automation-practice-form");
		
		//wait method
		driver.executeScript("window.scrollBy(0,500)");

		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		//by using attribute , xpath(//tagname[@attribute='value'])
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Aman");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("Rajput");
		
        //by using logical or operator, //tag name[@attribute='value' or @attribute='value']
        driver.findElement(By.xpath("//input[@pattern='^([a-zA-Z0-9_\\-\\.]+)@([a-zA-Z0-9_\\-\\.]+)\\.([a-zA-Z]{2,5})$' or @class='mr-sm-2 form-control']")).sendKeys("amanrajput@gmail.com");
       
        //by using index , xpath(//tagname[@attribute='value'][index])
        driver.findElement(By.xpath("//div[@class='form-check form-check-inline'][1]")).click();
		
        //by using logical AND operator, //tag name[@attribute='value' and @attribute='value']
        driver.findElement(By.xpath("//input[@maxlength='10' and @placeholder='Mobile Number']")).sendKeys("8080919589");
       
        //by using attribute, xpath(//tagname[@attribute='value'])
        driver.findElement(By.xpath("//input[@id='hobbies-checkbox-2' and @value='2']")).click();

        //by using attribute, xpath(//tagname[@attribute='value'])
        driver.findElement(By.xpath("//input[@id='hobbies-checkbox-3']")).click();

		//by using parent tag name, xpath("//parent tag name/child tag name")
        driver.findElement(By.xpath("//div/textarea")).sendKeys("Good Afternoon !");        
        
        driver.executeScript("window.scrollBy(0,500)");
		
		//.by using text, xpath(//tagname[text()='value'])
        driver.findElement(By.xpath("//button[text()='Submit']")).click();
        
		//8. by using contains, //tagname[contains(@attribute ='value')]
		//driver.findElement(By.xpath("//button[contains(@id,'closeLargeModal')]")).click();
		        
	}

}
