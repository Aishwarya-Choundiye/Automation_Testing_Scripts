package at.automation_tprgms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathlocators 
{
	public static void main (String args[])
	{
		//used to launch the chrome driver
		ChromeDriver driver=new ChromeDriver();

		//used to maximize the window
		driver.manage().window().maximize();	
				
		//used to open the login test page
		driver.get("https://practicetestautomation.com/practice-test-login/");

		//2.parent tagname/child name
		driver.findElement(By.xpath("//div/input")).sendKeys("student");

		//3. //tagname[text()='value']
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
			
		// 5. by using child tag name(not possible) =element not interactable
		//driver.findElement(By.xpath("//button")).click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		//navigate to other website
		driver.navigate().to("https://demoqa.com/automation-practice-form");
		
		// 6. by using logical operator AND //tag name[@attribute='value' and @attribute='value']  
		driver.findElement(By.xpath("//input[@placeholder='First Name' and @id='firstName']")).sendKeys("Aishu");
		
		//7. using logical operator OR //tag name [@attribute='value' or @attribute ='value']
		driver.findElement(By.xpath("//input[@placeholder='Last Name' or @id='lastName']")).sendKeys("Choundiye");
	
		//4. by using index , xpath(//tagname[@attribute='value'][index])=done
		driver.findElement(By.xpath("//div[@class='form-check form-check-inline'][1]")).click();
		
		//driver.findElement(By.xpath("//"))
		//8. by using contains, //tagname[contains(@attribute ='value')]
		//driver.findElement(By.xpath("//button[contains(@id='submit')]")).click();
		
		//9. by using starts with, //tagname[starts-with(@attribute='value')]
		//driver.findElement(By.xpath())
	}
}
