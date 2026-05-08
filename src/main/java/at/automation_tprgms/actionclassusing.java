package at.automation_tprgms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionclassusing 
{
	//declaring chrome driver
	ChromeDriver driver;
	
	//action class=used to perform action without using keyboard or mouse
	Actions act;

	void moursehover() throws InterruptedException
   {
	//launch browser
	driver=new ChromeDriver();

	//maximize the window
	driver.manage().window().maximize();
	
	//open the website
	driver.get("https://demo.nopcommerce.com/");

	//web driver will wait for 5 sec to execute script
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	//initializing action object
	act=new Actions(driver);

	//Web element is an interface used to perform actions on web elements
	WebElement comp=driver.findElement(By.linkText("Computers"));
	
	//using class reference variable and parsing element using web element variable and performing action using build
	act.moveToElement(comp).build().perform();
	
	//wait for 2 sec
	Thread.sleep(2000);
   }
	
	void search() throws InterruptedException
	{
		//navigating to different web site
		driver.navigate().to("https://demo.nopcommerce.com/");

		//wait for 2 sec
		Thread.sleep(2000);

		//initializing action object
		act=new Actions(driver);	
		
		//storing web element(search bar input box) in WebElement interface by using reference variable se
		WebElement se=driver.findElement(By.xpath("//input[@id='small-searchterms']"));
		
		//Finding the search button and storing value in button variable
		WebElement button=driver.findElement(By.xpath("//button[@type='submit']"));
		
		//using action class reference variable to enter test data laptop in the input box and clicking to perform action on search button
		act.sendKeys(se,"laptop").click(button).build().perform();
	}
	
	void draganddrop()
	{
		//navigating to different site 
		driver.navigate().to("https://demo.automationtesting.in/Static.html");

		//initializing the action objects
		act=new Actions(driver);
				
		//finding the element to drag
		WebElement drag=driver.findElement(By.id("angular"));
		
		//finding the text area to drop the drag element
		WebElement drop=driver.findElement(By.id("droparea"));
		
		//using action class reference variable to drag the element and drop the element on other side 
		act.dragAndDrop(drag, drop).build().perform();
	}
	
	void widget() throws InterruptedException
	{
		//navigating new
		driver.navigate().to("https://demo.automationtesting.in/Static.html");
	
		//initializing the action object
		act=new Actions(driver);
			
		//finding the widget web element  
		WebElement widget=driver.findElement(By.linkText("Widgets"));

		//using class reference variable and parsing element using web element variable and performing action using build
		act.moveToElement(widget).build().perform();
		
		//finding the slider drop down item in widget web element   
		WebElement slider=driver.findElement(By.linkText("Slider"));

		//using class reference variable and parsing element using web element variable and performing action using build
		act.moveToElement(slider).click().build().perform();
		
		//wait for 2 sec
        Thread.sleep(2000);
        
        //finding the slider
		WebElement slider1=driver.findElement(By.xpath("//a[@class='ui-slider-handle ui-state-default ui-corner-all']"));

		act.dragAndDropBy(slider1, 20, 0).build().perform();
	}
	
public static void main(String args[]) throws InterruptedException
{
actionclassusing ob=new actionclassusing();
ob.moursehover();
ob.search();
ob.draganddrop();
//ob.widget();
}

/*
 * we can use without action class for easy text box or fields
 * void searchbar()
{

  driver.get("https://demo.nopcommerce.com/");

  driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("laptop");

  driver.findElement(By.xpath("//button[@type='submit']")).click();
	
}*/


}
