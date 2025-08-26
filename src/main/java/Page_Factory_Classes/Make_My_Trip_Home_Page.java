package Page_Factory_Classes;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Resources.Utils_Classes;

public class Make_My_Trip_Home_Page extends Utils_Classes {
	
	WebDriver driver;
	public Make_My_Trip_Home_Page (WebDriver driver) {
		super(driver);
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (css= ".commonModal__close")
	WebElement close_Tab_Button;
	
	@FindBy(css=".chNavText")
	List <WebElement> booking_Options;
	
	@FindBy(xpath="//div[@class=\"makeFlex hrtlCenter\"]/ul/li")
	List <WebElement> flight_Trip_Type;//1. One Way, 2. Round Trip,3. Multi City 
	
	@FindBy(css= ".flt_fsw_inputBox.searchCity")
	WebElement fromCity;
	
	@FindBy(xpath="//input[@placeholder=\"From\"]")
	WebElement from_City_Search_Textfield;
	
	@FindBy(xpath="//input[@placeholder=\"To\"]")
	WebElement to_City_Search_Textfield;
	
	@FindBy(xpath="//li[@role=\"option\"]/div/div/p/span/span")
	List <WebElement> search_City_List;
	
	@FindBy(css=".flt_fsw_inputBox.searchToCity")
	WebElement To_City;
	
	@FindBy(css="#toCity")
	WebElement selected_To_City;
	
	@FindBy(css="##fromCity")
	WebElement selected_From_City;
	
	@FindBy(xpath="//label[@for=\"departure\"]/span")
	WebElement departure_Date_Drop_Down;
	
	@FindBy(xpath="//div[@class=\"DayPicker-Caption\"]/div")
	List <WebElement> month_Name; //month format= September 2025

	@FindBy(xpath="//div[@class=\"DayPicker-Month\"][1]/div/div/div/div/p[1]")
	List <WebElement> date_List;
	
	@FindBy(xpath="//span[@aria-label=\"Next Month\"]")
	WebElement next_Month_Button;
	
	@FindBy(xpath="//span[@aria-label=\"Previous Month\"]")
	WebElement previous_Month_Button;
	
	@FindBy(xpath="//label[@for=\"travellers\"]/span")
	WebElement traveller_Drop_Down;
	
	@FindBy(xpath="//div/p[@data-cy=\"adultRange\"]/following-sibling::ul[1]/li")
	List <WebElement> adult_Count_List;
	
	@FindBy(xpath="//div/p[@data-cy=\"childrenRange\"]/following-sibling::ul[1]/li")
	List <WebElement> children_Count_List;
	
	@FindBy(xpath="//div/p[@data-cy=\"infantRange\"]/following-sibling::ul[1]/li")
	List <WebElement> infant_Count_List;
	
	@FindBy(xpath="//div/p[@data-cy=\"chooseTravelClass\"]/following-sibling::ul[1]/li")
	List <WebElement> travel_Class_List;
	
	@FindBy(xpath="//button[@data-cy=\"travellerApplyBtn\"]")
	WebElement traveller_Tab_Apply_Btn;
	
	@FindBy(xpath="//div[@class=\"fareCardItem \"]/div[2]/div[1]")
	List <WebElement> special_Fare_List;
	
	@FindBy(xpath=".widgetSearchBtn")
	WebElement search_Btn;
	
	public void click_On_Cross_Button_From_Login_Tab() {
		clickButton(close_Tab_Button);
	}
	
	public void click_On_Booking_Type(String booking_Name) {
		click_On_Same_Element_From_List(booking_Options,booking_Name);
	}
	
	public void click_On_Trip_Type(int index) {
		click_On_Element_Base_On_Index_Number(flight_Trip_Type,index);
	}
	
	public void select_From_City(String city_Name) {
		clickButton(fromCity);
		enter_Data_In_Textfield(from_City_Search_Textfield,city_Name);
		click_On_Same_Element_From_List(search_City_List,city_Name);
	}
	
	public void select_To_City(String city_Name) {
		clickButton(To_City);
		enter_Data_In_Textfield(to_City_Search_Textfield,city_Name);
		click_On_Same_Element_From_List(search_City_List,city_Name);
	}
	
	public void select_Departure_Date(String monthName, int date) {
		clickButton(departure_Date_Drop_Down);
		select_Date_On_Base_Of_Month_And_Date(month_Name,monthName,date_List,date);
	}
}
