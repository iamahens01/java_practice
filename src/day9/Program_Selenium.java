package day9;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_Selenium {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(4000);
		driver.findElement(By.id("input_text"))
		.sendKeys("hello");
		// TODO Auto-generated method stub

	}

}
