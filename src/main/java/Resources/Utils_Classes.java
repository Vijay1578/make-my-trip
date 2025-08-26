package Resources;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utils_Classes {
	WebDriver driver;

	protected Utils_Classes(WebDriver driver) {
		this.driver = driver;
	}

	public void clickButton(WebElement element) {
		explicit_Wait_Clickable(element, 5);
		element.click();
	}

	public void enter_Data_In_Textfield(WebElement element, String text) {
		explicit_Wait_Visibility(element, 5);
		element.sendKeys(text);
	}

	public String get_Text(WebElement element) {
		explicit_Wait_Visibility(element, 5);
		return element.getText();
	}

	public void explicit_Wait_Visibility(WebElement element, int time) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.visibilityOf(element));
	}

	public void explicit_Wait_Visibility_Of_All_Element(List<WebElement> element, int time) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.visibilityOfAllElements(element));
	}

	public void explicit_Wait_Clickable(WebElement element, int time) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.elementToBeClickable(element));
	}

	public void explicit_Wait_Selected(WebElement element, int time) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.elementToBeSelected(element));
	}

	public void explicit_Wait_Invisibility(WebElement element, int time) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(time));
		w.until(ExpectedConditions.invisibilityOf(element));
	}

	public void click_On_Same_Element_From_List(List<WebElement> elements, String input) {
		explicit_Wait_Visibility_Of_All_Element(elements, 5);
		for (int i = 0; i < elements.size(); i++) {
			String actualText = get_Text(elements.get(i));
			if (actualText.toLowerCase().contains(input)) {
				clickButton(elements.get(i));
				break;
			}
		}
	}
	
	public int get_Current_Date_Without_Month_Year() {
		 int day = LocalDate.now().getDayOfMonth();
		 return day;
	}

	public void click_On_Element_Base_On_Index_Number(List<WebElement> element, int index) {
		clickButton(element.get(index - 1));
	}

	public void select_Date_On_Base_Of_Month_And_Date(List<WebElement> monthName, String selectedMonth,
			List<WebElement> date_List, int selected_Date) {
		for (int i = 0; i < monthName.size(); i++) {
			String monthNameWithYear = get_Text(monthName.get(i));// should be in "September2025" this format
			if (monthNameWithYear.equalsIgnoreCase(selectedMonth)) {
				clickButton(monthName.get(i));
				for (int j = 0; j < date_List.size(); j++) {
					int date = Integer.parseInt(get_Text(date_List.get(j)));
					if (date == 1) {
						for(int k=j;k<date_List.size();k++) {
							int date1 = Integer.parseInt(get_Text(date_List.get(k)));
							if (date1 ==selected_Date && selected_Date>=get_Current_Date_Without_Month_Year()) {
								clickButton(date_List.get(k));
								break;
							}
						}
						clickButton(date_List.get(j));
						break;
					}
				}
			}
		}
	}
}
