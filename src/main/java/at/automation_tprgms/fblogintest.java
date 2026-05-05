package at.automation_tprgms;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class fblogintest 
{
	public static void main(String args[])
	{
		//to lauch the browser
		ChromeDriver driver=new ChromeDriver();
 
		//to maximize the window
		driver.manage().window().maximize();
		
		//used to open fb page
		driver.get("https://www.facebook.com/login/");

		//fb login page=email text box
		driver.findElement(By.id("_R_oiqjbjb9pb6amH1_")).sendKeys("admin@gmail.com");
		
		//password textbox
		driver.findElement(By.id("_R_oqqjbjb9pb6amH1_")).sendKeys("admin");

			
	}
}
