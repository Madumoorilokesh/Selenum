package Actionclassoptions;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;

public class RCDCDDMOKF {
	WebDriver driver;
	
  @Test
  public void rightclickonwebelement() throws InterruptedException {
	  driver.get("https://www.techlearn.in");
	  Thread.sleep(2000);
	  
	  Actions act = new Actions(driver);
	  act.contextClick(driver.findElement(By.xpath("//*[@id=\"mega-menu-item-20\"]/a"))).build().perform();
  }
  @Test
  public void doubleclickonwebelement() throws InterruptedException {
	  driver.get("https://www.techlearn.in/code/double-tap/");
	  Thread.sleep(2000);
	  
	  Actions act = new Actions(driver);
	 // act.doubleClick(driver.findElement(By.xpath("//button[@ondblclick='handleDoubleTap()']"))).build().perform();
	  
	  act.moveToElement(driver.findElement(By.xpath("//button[@ondblclick='handleDoubleTap()']"))).doubleClick().build().perform();
  }
  @Test
  public void draganddrop() throws InterruptedException {
	  driver.get("https://www.techlearn.in/code/drag-and-drop/");
	  Thread.sleep(2000);
	  
	  Actions act = new Actions(driver);
	  WebElement source = driver.findElement(By.xpath("//*[@id=\"drag1\"]"));
	  WebElement target = driver.findElement(By.xpath("//*[@id=\"div1\"]"));
	  act.dragAndDrop(source, target).build().perform();
	  
  }
  @Test
	public void mouseoverfeature() throws InterruptedException {
		driver.get("https://www.techlearn.in/");
		Thread.sleep(3000);
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//a[normalize-space()='Tutorials']"))).build().perform();
	//	act.moveToElement(driver.findElement(By.xpath("//a[normalize-space()='Versions']"))).click().build().perform();
		driver.findElement(By.xpath("//a[normalize-space()='Versions']")).click();
	
		
	}
  @Test
 	public void keyboardfunction() throws InterruptedException {
	  driver.get("https://www.techlearn.in/admin");
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//*[@id=\"user_login\"]")).sendKeys("Lokesh@123");
	  Actions act = new Actions(driver);
	  act.sendKeys(Keys.TAB).build().perform();
}

 
  @BeforeTest
  public void beforeTest() {
	   driver = new ChromeDriver();
	  driver.manage().window().maximize();
  }

}
