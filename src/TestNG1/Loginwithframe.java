package TestNG1;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Ignore;
public class Loginwithframe {
	WebDriver driver;
	
  @Test
  public void techlearn1() {
	  driver.get("https://www.techlearn.in/admin");
	  driver.findElement(By.id("user_login")).sendKeys("Lokesh");
	  driver.findElement(By.name("pwd")).sendKeys("Darlinglokesh123@");
	  driver.findElement(By.id("rememberme")).click();
	  driver.findElement(By.id("wp-submit")).click();
	  driver.findElement(By.xpath("//*[@id=\"nav\"]/a")).click();
	  driver.findElement(By.xpath("//*[@id=\"backtoblog\"]/a")).click();
  }
  @Test
  public void techlearn2() {
	  driver.get("https://www.techlearn.in/admin");
	  driver.findElement(By.id("user_login")).sendKeys("Radha");
	  driver.findElement(By.name("pwd")).sendKeys("radha123@");
	  driver.findElement(By.id("rememberme")).click();
	  driver.findElement(By.id("wp-submit")).click();
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
  }

}
