package testngframework;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class  B_TestNG_TestCases_Execution_AlphabaticalOrder {
	WebDriver driver;
	
  @Test(priority=2)
  public void google() {
	  driver.get("https://www.google.com");
  }
  @Test(priority=1)
  public void techlearn() {
	  driver.get("https://www.techlearn.in/admin");
  }
  @Test
  public void swiggy() {
	  driver.get("https://www.swiggy.com");
  }
  @Test
  public void facebook() {
	  driver.get("https://www.facebook.com");
  }
  @Test
  public void selenium() {
	  driver.get("https://www.selenium.dev");
  }
  @Test
  public void twitter() {
	  driver.get("https://www.x.com");
  }
  @BeforeTest
  public void beforeTest() {
	  driver = ChromeDriver();
	  driver.manage().window().maximize();
  }

}
