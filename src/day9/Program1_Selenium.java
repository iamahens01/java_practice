package day9;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program1_Selenium {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(3000);
		List<WebElement>list=driver.findElements(By.xpath("//td//a[@data-discover='true']"));
		for(WebElement data:list) {
			System.out.println(data.getText());
		}

	}

}
