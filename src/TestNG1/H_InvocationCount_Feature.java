package TestNG1;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class H_InvocationCount_Feature { 
	WebDriver driver;
  @Test(invocationCount=5)
  public void method1() {
	  driver.get("https://www.techlearn.in/admin");
	  driver.findElement(By.xpath("//*[@id=\"user_login\"]")).sendKeys("Lokesh");
		driver.findElement(By.xpath("//*[@id=\"user_pass\"]")).sendKeys("LokeshKing123@");
		driver.findElement(By.xpath("//*[@id=\"rememberme\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"wp-submit\"]")).click();
		}
	    @Test
		public void method2() {
		driver.get("https://www.techlearn.in/admin");
		driver.findElement(By.xpath("//*[@id=\"user_login\"]")).sendKeys("Radha");
		driver.findElement(By.xpath("//*[@id=\"user_pass\"]")).sendKeys("Radha123@");
		driver.findElement(By.xpath("//*[@id=\"rememberme\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"wp-submit\"]")).click();
		}
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
  }

}
