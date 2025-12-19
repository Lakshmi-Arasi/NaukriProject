package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends Base_Class implements LoginPageInterfaceElements {
	
	@FindBy(id=username_id)
	private WebElement username;
	@FindBy(id=password_id)
	private WebElement password;
	@FindBy(xpath=login_xpath)
	private WebElement login;
	@FindBy(xpath=update_xpath)
	private WebElement update;
	@FindBy(xpath = title_xpath)
	private WebElement title;
	@FindBy(xpath= close_xpath)
	private WebElement close;
	
//	@FindBy(id=experience_id)
//	private WebElement experience;
//	@FindBy(xpath=save_xpath)
//	private WebElement save;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
public void validLogin() throws IOException {
	passInputs(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
	passInputs(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
	clickOnElement(login);
	//explicitWait("seconds", 10, close);
	//clickOnElement(close);
	explicitWait("seconds", 10, update);
	clickOnElement(update);
	explicitWait("seconds", 5, title);
	
	hardAssert(title,PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Title"));
	
	
	//explicitWait("seconds", 10, experience);
//	passInputs(experience, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("experience"));
//	clickOnElement(save);
}

}
