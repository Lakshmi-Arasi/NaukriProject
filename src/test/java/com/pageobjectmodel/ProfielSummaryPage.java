package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.ProfileSummaryInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class ProfielSummaryPage extends Base_Class implements ProfileSummaryInterfaceElements  {
	
	@FindBy(xpath=edit_xpath)
	private WebElement edit;
	@FindBy(xpath=textarea_xpath)
	private WebElement text;
	@FindBy(xpath=save_xpath)
	private WebElement save;
	
	public ProfielSummaryPage() {
		PageFactory.initElements(driver, this);
	}
	public void validProfileSummary() throws IOException, InterruptedException {
		
		implicitWait(10);
		//scrollDown(500);
		explicitWait("seconds", 10, edit);
		clickOnElement(edit);
		clickOnElement(text);
		text.clear();
		passInputs(text, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Resume headline"));
		clickOnElement(save);
	}

}
