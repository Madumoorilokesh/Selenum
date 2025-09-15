package javademo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaBasics {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		 driver = new ChromeDriver();
		 Thread.sleep(3000);
		 driver.manage().window().maximize();
		 driver.get("https://www.google.com");
		 Thread.sleep(3000);
		 driver.navigate().to("https://facebook.com");
		 Thread.sleep(3000);
		 driver.navigate().back();
		 driver.navigate().forward();
		 Thread.sleep(3000);
		 driver.navigate().refresh();
		 driver.quit();

	}

}
