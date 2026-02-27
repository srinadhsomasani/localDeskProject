package com.yatra.automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YatraAutomationScript {
	public static void main(String[] args) {
		//disable notification in chrome like allow/ block location
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--disable-notifications");
		
		//Launch  the browser
		WebDriver wd = new ChromeDriver(chromeOptions);
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(20)); // Synchronizing the webdriver! (Explicit Wait)
		//step2: //load the page 
		wd.get("https://www.yatra.com");
		
	//Maximize the window
		wd.manage().window().maximize();
		
		//close login pop up
//		try {
//			Thread.sleep(50000);// Implicit wait
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		By loginPopupCloseButtonLocator = By.xpath("//span[@class=\"style_cross__q1ZoV\"]/img");
//		WebElement loginPopupCloseButton = wd.findElement(loginPopupCloseButtonLocator);
//		
//		loginPopupCloseButton.click();
		
		
		
		
		//Locators----> By
		//Why dont you create a object of By (Because By class is an abstract class & static method we dont create objects for static methods
		By departureDateButtonLocator =By.xpath("//div[@aria-label=\"Departure Date inputbox\"  and @role=\"button\"]");
		
//		WebElement departureDateButton = wd.findElement(departureDateButtonLocator); //non synchronize 
		WebElement departureDateButton = wait
				.until(ExpectedConditions.elementToBeClickable(departureDateButtonLocator)); // synchronize
		
		departureDateButton.click();
		
		By calenderMonthsLocator = By.xpath("//div[@class=\"react-datepicker__month-container\"]");
		List<WebElement> calenderMonthsWebElement = wd.findElements(calenderMonthsLocator);
		
		System.out.println(calenderMonthsWebElement.size());
	}

}
