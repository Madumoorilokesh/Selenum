package dropdownselection;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;

public class DropDownOptions {
	WebDriver driver;
	
  @Test
  public void dropdownvalues() throws InterruptedException {
	  driver.get("https://www.redmine.org/");
	  driver.findElement(By.xpath("//a[@class='register']")).click();
	  Thread.sleep(2000);
	  
	  driver.findElement(By.xpath("//*[@id=\"user_mail\"]")).sendKeys("lokeshmadumoori@gmail.com");
	  Thread.sleep(2000);
	  
	  Select langu = new
			  Select(driver.findElement(By.xpath("//*[@id=\"user_language\"]")));
	  //langu.selectByVisibleText("Korean (한국어)");
	  //langu.selectByValue("ja");
	 //langu.selectByIndex(5);
	  langu.selectByContainsVisibleText("Ja");
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
  }
  
}