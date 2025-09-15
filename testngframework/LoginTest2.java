import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class LoginTest2 {
	WebDriver driver;
	
	@Test()
	  public void googel() {
		  driver.get("https://www.google.com");
	  }
	  @Test
	  public void zomato() {
		  driver.get("https://www.zomato.com");
	  }
	  @Test
	  public void facebook() {
		  driver.get("https://www.facebook.com");
	  }
	  @Test
	  public void twitter() {
		  driver.get("https://www.x.com");
	  }
	  @Test
	  public void techlearn() {
		  driver.get("https://www.techlearn.in/admin");
	  }
	  @Test
	  public void swiggy() {
		  driver.get("https://www.swiggy.com");
	  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }

}
