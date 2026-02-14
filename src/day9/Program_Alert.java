package day9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_Alert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		WebElement alertBtn=driver.findElement(By.id("alert"));
		alertBtn.click();
		Thread.sleep(2000);
		Alert alertBox= driver.switchTo().alert();
		System.out.println(alertBox.getText());
		alertBox.accept();

		
		WebElement confirmBtn=driver.findElement(By.id("confirm"));
		confirmBtn.click();
		Thread.sleep(2000);
		Alert confirmBox= driver.switchTo().alert();
		System.out.println(confirmBox.getText());
		confirmBox.accept();

		

	}

}
