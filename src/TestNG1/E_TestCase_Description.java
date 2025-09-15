package TestNG1;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class E_TestCase_Description {
	WebDriver driver;
  @Test(groups={"food"})
  public void Zomato() {
	  driver.get("https://www.zomato.com");
  }
  @Test(groups={"food"})
  public void Swiggy() {
	  driver.get("https://www.swiggy.com");
  }
  @Test(groups={"social"})
  public void Facebook() {
	  driver.get("https://www.facebook.com");
  }
  @Test(groups={"search", "ai"})
  public void Google() {
	  driver.get("https://www.google.com");
  }
  @Test(groups={"tech"})
  public void Selenium() {
	  driver.get("https://www.selenium.dev");
  }
  @Test(groups={"social"})
  public void Twitter() {
	  driver.get("https://www.x.com");
  }
  @BeforeTest(groups={"search", "ai", "food", "social", "tech"})
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
  }

}
