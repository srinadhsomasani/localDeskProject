package com.yatra.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class YatraAutomationScript2 {
	public static void main(String[] args) {
		//disable notifications in chrome browser like enable location allow/ block using chromeOptions
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--disable-notifications");
		
		
		
		//Launch a chrome Browser
		WebDriver wd = new ChromeDriver(chromeOptions);
		
		//get yatra website
		wd.get("https://www.yatra.com");
		
		//maximize the window 
		wd.manage().window().maximize();
		
		//Locators----> By
		//Why dont you create a object of By (Because By class is an abstract class & static method we dont create objects for static methods
		By departureDateLocator =By.xpath("//div[@aria-label=\"Departure Date inputbox\"  and @role=\"button\"]");
	}

}
