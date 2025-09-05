package com.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.core.DriverFactory;

public class DetailPage {
	
	public String getH1Text() {
		WebElement h1Title = DriverFactory.getDriver()
				.findElement(By.xpath("//h1[@id='firstHeading']//span[@class='mw-page-title-main']"));
		
		return h1Title.getText();
		
	}

}
