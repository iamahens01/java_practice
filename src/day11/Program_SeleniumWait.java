package day11;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Program_SeleniumWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Sneha.Saxena/Downloads/example3.html");
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("foodHeading"))));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("category"))));

		driver.findElement(By.xpath("//*[text()='Dessert'] ")).click();
		driver.findElement(By.xpath("//*[text()='Brownie']/following-sibling::button")).click();
		wait.until(ExpectedConditions.textToBe(By.id("cartCount"),"1"));
		driver.findElement(By.id("confirmOrderBtn")).click();
		driver.findElement(By.id("closePopupBtn")).click();

		

	}

}
