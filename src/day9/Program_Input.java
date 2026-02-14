package day9;

import org.openqa.selenium.*;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.*;

public class Program_Input {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(3000);
//		WebElement inputBox = driver.findElement(By.id("input_text"));
//		inputBox.clear();
//		Thread.sleep(3000);
//		inputBox.sendKeys("hello all");
//		Thread.sleep(3000);
		List<WebElement>radioBtnList=driver.findElements(By.name("gender"));
				 radioBtnList.get(1).click();
//				 List<WebElement>checkBtnList=driver.findElements(By.name("programmingLang"));
//				 checkBtnList.get(1).click();
//				 List<WebElement>radioBtnList1=driver.findElements(By.name("gender"));
//				 radioBtnList1.get(1).click();
				 driver.findElement(By.id("date")).sendKeys("31-01-2027");
				 
				 
				 WebElement country= driver.findElement(By.id("country"));
				 Select selectCountry= new Select(country);
				 selectCountry.selectByIndex(12);
				 Thread.sleep(3000);
				 selectCountry.selectByVisibleText("Russia");
				 Thread.sleep(3000);
				 selectCountry.selectByValue("japan"); 
				 
				 
				 
				 WebElement input2=driver.findElement(By.id("input_text"));
				 System.out.println(input2.getAttribute("placeholder"));
				 System.out.println(input2.getTagName());
				 System.out.println(input2.getText());
				 System.out.println(input2.getRect().getX());
				 System.out.println(input2.getSize().getHeight() );
				 
				 
				 WebElement disableBtn= driver.findElement(By.xpath("/html/body/div/div[2]/div/div/section[4]/div/div/button"));
				 System.out.println("Enable:"+disableBtn.isEnabled());
				 
				 WebElement dropSelect= driver.findElement(By.xpath("/html/body/div/div[2]/div/div/section[2]/div/div/select"));
				 System.out.println("Enable:"+dropSelect.isEnabled());
				 
				 WebElement inputDisplay= driver.findElement(By.id("hiddenInput"));
				 System.out.println("Enable:"+inputDisplay.isDisplayed());
				 System.out.println(disableBtn.getCssValue("background"));

				 
	}
 

}
