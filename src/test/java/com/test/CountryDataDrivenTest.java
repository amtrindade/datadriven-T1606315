package com.test;

import static org.testng.Assert.assertEquals;

import java.io.File;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.core.BaseTest;
import com.core.SpreedSheetData;
import com.page.DetailPage;
import com.page.MainPage;

public class CountryDataDrivenTest extends BaseTest{
	
	private DetailPage detailPage;
	private MainPage mainPage;
	
	@Test(dataProvider = "countriesList")
	public void searchCountry(String searchCountry, String expectedCountry) throws InterruptedException {
		
		mainPage = new MainPage();
		mainPage.open("https://en.wikipedia.org/wiki/Main_Page");		
		detailPage = mainPage.search(searchCountry);
		Thread.sleep(1000);
		assertEquals(detailPage.getH1Text(), expectedCountry);
	}
	
	@DataProvider(name = "countriesList")
	public Object[][] dataProviderContriesList() {
		return new Object[][] {
			{ "India", "India" }, 
			{ "Brazil", "Brazil" }, 
			{ "Argentina", "Argentina" },
			{ "Italy", "Italy" },
			{ "Paraguay", "Paraguay" },
			{ "England", "England" }
		};		
	}
	
	@Test(dataProvider = "countriesListExcel")
	public void searchCountryExcel(String searchCountry, String expectedCountry) throws InterruptedException {
		
		mainPage = new MainPage();
		mainPage.open("https://en.wikipedia.org/wiki/Main_Page");		
		detailPage = mainPage.search(searchCountry);
		Thread.sleep(1000);
		assertEquals(detailPage.getH1Text(), expectedCountry);
	}
	
	@DataProvider(name = "countriesListExcel")
	public Object[][] dataProviderContriesListExcell() {
		
		return SpreedSheetData.readExcelData("Paises", 
				"src"+File.separator+
				"test"+File.separator+
				"resources"+File.separator+ "paises.xls", 
				"Dados");
		
	}
}
