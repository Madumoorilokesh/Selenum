package alertshandels;

import org.testng.annotations.Test;
import org.junit.jupiter.api.Disabled;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class  AlertWindowHandles {
	WebDriver driver;
  @Test @Disabled
  public void okbuttoninalertwindow() throws InterruptedException {
	  driver.get("https://www.techlearn.in/code/confirmation-dialog-box/");
	  Thread.sleep(2000);
	  
	  driver.findElement(By.xpath("//*[@id=\"post-725\"]/div/div/div/div/div/div/div/button")).click();
	  Thread.sleep(2000);
	  driver.switchTo().alert().accept();
	  
  }
  @Test
  public void cancelbuttoninalertwindow() throws InterruptedException {
	  driver.get("https://www.techlearn.in/code/confirmation-dialog-box/");
	  Thread.sleep(2000);
	  
	  driver.findElement(By.xpath("//*[@id=\"post-725\"]/div/div/div/div/div/div/div/button")).click();
	  Thread.sleep(2000);
	  driver.switchTo().alert().dismiss();
  }
  @Test
	public void sendtextokcancelbuttoninalertwindow() throws InterruptedException {
		driver.get("https://www.techlearn.in/code/prompt-dialog-box/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@onclick=\"myFunction()\"]")).click();
		Thread.sleep(2000);
		
		/*Alert a = driver.switchTo().alert();
		a.sendKeys("LokiLokesh");
		a.accept();*/
		driver.switchTo().alert().sendKeys("blacky");
		driver.switchTo().alert().accept();
	}


  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
  }

}
