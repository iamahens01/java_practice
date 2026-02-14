package day9;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program2_Selenium {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(3000);
		List<WebElement>list=driver.findElements(By.xpath("//table//tbody//tr"));
		
		List<String> nameList= new ArrayList<String>();
		for(int i=1;i<=list.size();i++) {
			String name= driver.findElement(By.xpath("(//table//tbody//tr)["+i+"]/td[2]")).getText();
			WebElement id=driver.findElement(By.xpath("(//table//tbody//tr)["+i+"]/td[4]"));
			
			
			
			String idValue=id.getText();
			id.findElement(By.tagName("a")).click();
			Thread.sleep(3000);
			String idValue2=driver.findElement(By.xpath("(//td)[last()]")).getText();
		if(!idValue.equals(idValue2))
			nameList.add(name);
		driver.navigate().back();
		}
		System.out.println(nameList);
		
		}
	}


