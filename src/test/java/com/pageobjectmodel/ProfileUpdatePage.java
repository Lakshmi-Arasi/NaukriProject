package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v115.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.ProfileUpdateInterfaceElemets;
import com.pageobjectmanager.PageObjectManager;

public class ProfileUpdatePage extends Base_Class implements ProfileUpdateInterfaceElemets {
	
	
	@FindBy(linkText=view_linkText)
	private WebElement view;
	@FindBy(xpath=edit_xpath)
	private WebElement edit;
	@FindBy(xpath=country_xpath)
	private WebElement country;
	@FindBy(id=city_id)
	private WebElement city;
	@FindBy(xpath=chennai_xpath)
	private WebElement chennai;
	@FindBy(xpath=availability_xpath)
	private WebElement availability;
	@FindBy(linkText=cancel_linkText)
	private WebElement cancel;
	
//	@FindBy(xpath=save_xpath)
//	private WebElement save;
	
	public ProfileUpdatePage() {
		PageFactory.initElements(driver, this);
	}
	public void validProfile() throws IOException, InterruptedException {
		implicitWait(10);
		
		explicitWait("seconds", 3, view);
		clickOnElement(view);
//		clickOnElement(edit);
//		implicitWait(10);
//		country.clear();
//	
//		clickOnElement(country);
//		clickOnElement(city);
//		city.clear();
//		clickOnElement(chennai);
//		//availability.clear();
//		clickOnElement(availability);
//		clickOnElement(cancel);
//		
		
	}
	
}
