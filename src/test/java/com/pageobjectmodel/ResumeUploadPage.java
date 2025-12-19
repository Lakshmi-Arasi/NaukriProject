package com.pageobjectmodel;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.ResumeUploadInterfaceElements;

public class ResumeUploadPage extends Base_Class implements ResumeUploadInterfaceElements {
	@FindBy(xpath=resume_xpath)
	private WebElement resume;
	
	public ResumeUploadPage() {
		PageFactory.initElements(driver, this);
	}
	public void uploadResume() throws AWTException, InterruptedException {
		//explicitWait("seconds", 10, resume);
		scrollDown(500);
		clickOnElement(resume);
		fileUpload("\"D:\\Arun Bharath Raja Y\\Simple Books API.pdf\"");
	}

}
