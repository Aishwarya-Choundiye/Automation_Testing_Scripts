package at.automation_tprgms;

import org.openqa.selenium.chrome.ChromeDriver;

public class test1 
{
public static void main(String args[])	
{ 
	//To launch browser
	ChromeDriver driver=new ChromeDriver();
	
	//used to maximize the window
	driver.manage().window().maximize();
	
	//used to open the current web page
	driver.get("https:www.facebook.com/");
	
	//used to navigate from current page
	driver.navigate().to("https:www.fortunecloudindia.com");
	
	System.out.println("tittle of fct:"+driver.getTitle());
	//used to navigate back 
	driver.navigate().back();
	
	System.out.println("url of fb:"+driver.getCurrentUrl());
	//use forward, refresh 
	//used to close the browser
	driver.close();  
	
}
}
