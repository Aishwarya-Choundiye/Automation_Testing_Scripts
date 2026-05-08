package at.automation_tprgms;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertboxtesting 
{

	//launch browser
	ChromeDriver driver=new ChromeDriver();

	void starting()
	{
	//maximize the window
	//driver.manage().window().maximize();
	
	//open the website
	driver.get("https://demo.automationtesting.in/Alerts.html");

	//webdriver will wait for 5 sec to execute script
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	}

	void alert_with_ok()
	{
		starting();
		
		//click on text   
        driver.findElement(By.cssSelector("button[onClick='alertbox()']")).click();
			    
		//alert is an interface used for clicking the button on alert box
		Alert al=driver.switchTo().alert();
			    
		//alert with ok
		al.accept();	    
	}
	
	void alert_with_ok_cancel()
	{
		starting();
	
		//driver.findElement(By.xpath("//a[@class='analystic']")).click();
		driver.findElement(By.xpath("//a[@class='analystic' and text()='Alert with OK & Cancel ']")).click();
		
		//click on text   
        driver.findElement(By.cssSelector("button[onClick='confirmbox()']")).click();
			    
		//alert is an interface used for clicking the button on alert box
		Alert al=driver.switchTo().alert();
			    
		//alert with ok
		al.accept();
	
		//clicking again confirmed box
		driver.findElement(By.xpath("//button[@onClick='confirmbox()']")).click();
	
		//need to create again 
		Alert al2=driver.switchTo().alert();
		
		//alert with cancel
	    al2.dismiss();
	}
	
	
	void alert_with_textbox()
	{
	    starting();
	    
	    //click on alert with textbox
	    driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();	
		
	    //clicking on the prompt box
	    driver.findElement(By.xpath("//button[@onClick='promptbox()']")).click();
	  
	    //switching to alert   
	    Alert al3=driver.switchTo().alert();
	    
	    //entering test data in prompt box
	    al3.sendKeys("Aarti");
	    
	    //clicking on ok
	    al3.accept();
	    
	    //clicking again on the prompt box
	    driver.findElement(By.xpath("//button[@onClick='promptbox()']")).click();
	  
	    //switching again to alert
	    Alert al4=driver.switchTo().alert();
		al4.dismiss();
	}
	
	public static void main(String args[])
	{
		alertboxtesting a1=new alertboxtesting();
		a1.alert_with_ok();
		a1.alert_with_ok_cancel();
		a1.alert_with_textbox();
	}
}
