package Resources;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utils_Classes {
	WebDriver driver;
	protected Utils_Classes(WebDriver driver){
		this.driver=driver;
	}
	
	public void clickButton(WebElement element) {
		explicit_Wait_Clickable(element,5);
		element.click();
	}
	
	public void enter_Data_In_Textfield(WebElement element, String text) {
		explicit_Wait_Visibility(element,5);
		element.sendKeys(text);
	}
	
	public String get_Text(WebElement element) {
		explicit_Wait_Visibility(element, 5);
		return element.getText();
	}
	
	public void explicit_Wait_Visibility(WebElement element, int time) {
		WebDriverWait w= new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void explicit_Wait_Visibility_Of_All_Element(List<WebElement> element, int time) {
		WebDriverWait w= new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.visibilityOfAllElements(element));
	}
	
	public void explicit_Wait_Clickable(WebElement element, int time) {
		WebDriverWait w= new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void explicit_Wait_Selected(WebElement element, int time) {
		WebDriverWait w= new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.elementToBeSelected(element));
	}
	
	public void explicit_Wait_Invisibility(WebElement element, int time) {
		WebDriverWait w= new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.invisibilityOf(element));
	}
	
	public void click_On_Same_Element_From_List(List<WebElement>  elements, String input ) {
		explicit_Wait_Visibility_Of_All_Element(elements,5);
		for(int i=0;i<elements.size();i++) {
			String actualText=get_Text(elements.get(i));
			if (actualText.toLowerCase().contains(input)) {
				 clickButton(elements.get(i));
				 break;
			}
		}
	}
	
	public void click_On_Element_Base_On_Index_Number(List <WebElement> element, int index) {
		clickButton(element.get(index-1));
	}

}
