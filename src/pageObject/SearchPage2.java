package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage2 {

	WebDriver driver;
	public SearchPage2(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@type='text'")
	WebElement search;
	public WebElement getSearchBox() {
		return (search);
	}

}
