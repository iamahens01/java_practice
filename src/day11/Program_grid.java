package day11;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Program_grid {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		
		
		// TODO Auto-generated method stub
		
		ChromeOptions chromeOptions= new ChromeOptions();
		chromeOptions.setCapability("platformName","Windows");
		
		WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444"),chromeOptions);
		driver.get("http://www.google.com");

	}

}
