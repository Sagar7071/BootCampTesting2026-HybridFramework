package com.coforge.LoginPage.TestCases;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import com.LoginOrgan.pages.BaseClass;
import com.LoginOrgan.pages.LoginPage;
import utility.ExcelDataReader;
public class LoginOraganHRM extends BaseClass {
	@Test
	public void loginApp() throws Exception {	
		ExcelDataReader excel =  new ExcelDataReader();
		excel.getStringData("LoginHRM", 0, 0);
		LoginPage loginHRM = PageFactory.initElements(driver, LoginPage.class);
		loginHRM.LoginEasy(excel.getStringData("LoginHRM", 0, 0), excel.getStringData("Sheet1", 0, 1));
		Thread.sleep(5000);
	}
	
}