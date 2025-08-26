package Test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Base_Classes.Webdriver_Launch;
import Page_Factory_Classes.Make_My_Trip_Home_Page;
import Page_Factory_Classes.Test_Page_Factory;

public class TestClass extends Webdriver_Launch {
	
	@Test
	public void Search_Flight() throws InterruptedException {
		Make_My_Trip_Home_Page mmt= new Make_My_Trip_Home_Page(driver);
		mmt.click_On_Cross_Button_From_Login_Tab();
		mmt.click_On_Booking_Type("Flights");
		mmt.click_On_Trip_Type(2);
		mmt.select_From_City("dehra");
		mmt.select_To_City("delhi");
		Thread.sleep(3000);
		mmt.select_Departure_Date("August2025", 29);
	}

}
