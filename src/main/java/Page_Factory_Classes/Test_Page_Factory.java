package Page_Factory_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Resources.Utils_Classes;

public class Test_Page_Factory extends Utils_Classes {
	WebDriver driver;
	
	public Test_Page_Factory(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//a[@id=\"brz-customer-account\"]")
	WebElement lonInIcon;
	
	public void click_On_LogIn_Icon() {
		clickButton(lonInIcon);
	}
	
}
