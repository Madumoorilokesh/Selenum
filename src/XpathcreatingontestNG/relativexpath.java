package XpathcreatingontestNG;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;

public class relativexpath {
	WebDriver driver;
  @Test
  public void Xpath() throws InterruptedException {
	  driver.get("https://www.flipkart.in/");
	  Thread.sleep(2000);
	  
	  Actions amo = new Actions(driver);
	  amo.contextClick(driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/header/div[1]/div[2]/form/div/div/input"))).sendKeys("Mobiles");
	  amo.sendKeys(Keys.ENTER).build().perform();
	  amo.contextClick(driver.findElement(By.xpath("//*[@src=\"https://rukminim2.flixcart.com/image/312/312/xif0q/mobile/r/3/d/-original-imahea37xrfzhuty.jpeg?q=70\"]")));
	  amo.click().build().perform();
	  
	  
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize()
	  
  }

}
