package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.ResumeHeadLineInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class ResumeHeadLinePage extends Base_Class implements ResumeHeadLineInterfaceElements{
	@FindBy(xpath=headline_xpath)
	private WebElement headline;
	@FindBy(id=headlinetext_id)
	private WebElement headlineText;
	@FindBy(xpath=save_xpath)
	private WebElement save;

	public ResumeHeadLinePage() {
		PageFactory.initElements(driver, this);
	}
	
	public void resumeHeadline() throws IOException, InterruptedException {
		implicitWait(10);
		scrollDown(500);
		explicitWait("seconds", 10, headline);
		clickOnElement(headline);
		clickOnElement(headlineText);
		headlineText.clear();
		passInputs(headlineText, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Resume headline"));
		//Thread.sleep(5000);
		clickOnElement(save);
	}

}
