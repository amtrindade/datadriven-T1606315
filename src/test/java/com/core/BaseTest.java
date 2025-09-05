package com.core;


import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.openqa.selenium.OutputType;
import static com.core.DriverFactory.*;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

public abstract class BaseTest {
	
	@AfterMethod
	public void tearDownMethod(ITestResult testResult) throws IOException {
		//Captura a imagem da tela
		File screenshot = ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot, new File("target"+ File.separator + testResult.getName()+LocalDateTime.now()+".jpg"));
				
	}
	
	@AfterTest
	public void tearDown() throws IOException {		
		DriverFactory.killDriver();		
	}

}
