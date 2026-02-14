package day9;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_ScreenSize {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.engineerdiaries.com/selenium");
	Thread.sleep(3000);
	driver.manage().window().maximize();
	Thread.sleep(3000);
	driver.manage().window().fullscreen();
	Thread.sleep(3000);
	driver.manage().window().minimize();
	Thread.sleep(3000);
	driver.manage().window().setSize(new Dimension(300,600));
	
	
	}

}
