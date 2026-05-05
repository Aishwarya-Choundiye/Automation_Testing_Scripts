package at.automation_tprgms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssselector 
{
	public static void main(String args[])
	{
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
	
		//open the web site
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
		//wait method
		//driver.executeScript("window.scrollBy(0,1000)");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
				
		//user name test data
		driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("admin");
		
		//password test data
		driver.findElement(By.cssSelector("input[class='oxd-input oxd-input--active']")).sendKeys("admin123");
		
		//click login button
		driver.findElement(By.cssSelector("button[type*='submit']")).click();
			
		//not working drop down
		//clicking on logout button
		//driver.findElement(By.cssSelector("i[class*='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();	
		//driver.findElement(By.cssSelector("i.oxd-icon.bi-caret-down-fill.oxd-userdropdown-icon")).click();
	}

}
