package com.LoginOrgan.pages;//Page Object Stored in Page Class

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {

	public WebDriver driver;
	//create constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(id = "log_email")
	public WebElement email;
	
	@FindBy(name = "log_password")
	public WebElement password;
	
	@FindBy(xpath = "//input[@name='log_submit']")
	public WebElement loginbtn;
	
	//create method
	public void LoginEasy(String uname, String Psd) {
		email.sendKeys(uname);
		password.sendKeys(Psd);
		loginbtn.click();
	}
}