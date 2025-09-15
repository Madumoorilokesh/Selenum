package alertshandels;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class iframes {
	WebDriver driver;
	
  @Test
  public void frames() throws InterruptedException {
	  driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_alert");
	  Thread.sleep(3000);
	  
	  /*WebElement obj = driver.findElement(By.xpath("//*[@id=\"iframeResult\"]"));
	  driver.switchTo().frame(obj);*/
	  
	  driver.switchTo().frame(driver.findElement(By.xpath("//*[@id=\"iframeResult\"]")));
	  
	  // driver.switchTo().frame(2);
	  
	  //  driver.switchTo().frame("iframeResult");
	  
	  driver.findElement(By.xpath("/html/body/button")).click();
	  Thread.sleep(2000);
	  driver.switchTo().alert().accept();
	  Thread.sleep(2000);
	  driver.switchTo().defaultContent();
	  Thread.sleep(2000);
	  
	  driver.switchTo().parentFrame();
	  
	  driver.findElement(By.xpath("//*[@id=\"getwebsitebtn\"]")).click();
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
  }

}
