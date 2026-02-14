package day11;

import org.openqa.selenium.By;
import org.openqa.selenium.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_Frame {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(3000);
		WebElement outerFrame=driver.findElement(By.id("outer"));
		driver.switchTo().frame(outerFrame);
		driver.findElement(By.id("input1")).sendKeys("hello");
		Thread.sleep(2000);
		WebElement innerFrame=driver.findElement(By.id("inner"));
		driver.switchTo().frame(innerFrame);
		driver.findElement(By.id("input2")).sendKeys("byee");
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		driver.findElement(By.id("input1")).sendKeys("hello2");
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.findElement(By.id("username")).sendKeys("user");

		

	}

}
