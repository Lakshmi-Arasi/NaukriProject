package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.KeySkillsInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class KeySkillsPage extends Base_Class implements KeySkillsInterfaceElements{
	@FindBy(xpath=keyskill_xpath)
	private WebElement keyskill;
	@FindBy(xpath=java_xpath)
	private WebElement java;
	@FindBy(id=skillsugg_id)
	private WebElement sugg;
	@FindBy(xpath=save_xpath)
	private WebElement save;
	@FindBy(linkText=clear_linkText)
	private WebElement clear;
	//@FindBy(id=selenium_id)
	//private WebElement selenium;
	
	public KeySkillsPage() {
		PageFactory.initElements(driver, this);
	}
	public void validKeySkills() throws IOException {
		implicitWait(10);
		scrollDown(500);		
		explicitWait("seconds", 10, keyskill);
		clickOnElement(keyskill);
		//clear.clear();
		clickOnElement(sugg);
		//sugg.clear();
		passInputs(sugg,PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Key Skills"));
		//clickOnElement(java);
		clickOnElement(save);
		
		
		
		
	}

}
