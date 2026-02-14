package day9;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program3_Selenium {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.spicejet.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//div[text()='From']")).click();	
		Thread.sleep(3000);
		driver.findElement(By.tagName("input")).sendKeys("pun");	
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input)[2]")).sendKeys("che");	


	
	  
	}

}
