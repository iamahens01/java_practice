package day11;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_WindowHandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(3000);
		List<WebElement>linkList=driver.findElements(By.xpath("//button[starts-with(text(),'Open')]"));
		String parentWin=driver.getWindowHandle();
		String parentTitle=driver.getTitle();
		for(WebElement link:linkList) {
			link.click();
			Thread.sleep(5000);
			driver.switchTo().window(parentWin);
			Thread.sleep(5000);
		}
		Set<String>windows=driver.getWindowHandles();
		Iterator<String>it=windows.iterator();
		it.next();
		while(it.hasNext()) {
			String child=it.next();
			Thread.sleep(3000);
			driver.switchTo().window(child);
			Thread.sleep(3000);
			if(!driver.getTitle().equals(parentTitle))
				driver.close();
		}
		
		driver.switchTo().window(parentWin);
		Thread.sleep(3000);
		driver.quit();

	}

}
