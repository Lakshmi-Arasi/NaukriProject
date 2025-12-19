package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.ProjectsInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class ProjectsPage extends Base_Class implements ProjectsInterfaceElements {
	@FindBy(xpath=add_xpath)
	private WebElement add;
	@FindBy(xpath=clickpro_xpath)
	private WebElement clickpro;
	@FindBy(xpath=clickempl_xpath)
	private WebElement clickempl;
	@FindBy(xpath=soft_xpath)
	private WebElement soft;
	@FindBy(xpath=client_xpath)
	private WebElement client;
	@FindBy(xpath=selectyear_xpath)
	private WebElement selectyear;
	@FindBy(xpath=year_xpath)
	private WebElement year;
	@FindBy(xpath=selectmonth_xpath)
	private WebElement selectmonth;
	@FindBy(xpath=month_xpath)
	private WebElement month;
	@FindBy(xpath=details_xpath)
	private WebElement details;
	@FindBy(xpath=save_xpath)
	private WebElement save;
	 
	public ProjectsPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void validProject() throws IOException {
		implicitWait(20);
		
		clickOnElement(add);
		clickOnElement(clickpro);
		passInputs(clickpro, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Key Skills"));
		clickOnElement(clickempl);
		clickOnElement(soft);
		clickOnElement(client);
		passInputs(client, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Key Skills"));
		clickOnElement(selectyear);
		clickOnElement(year);
		clickOnElement(selectmonth);
		clickOnElement(month);
		clickOnElement(details);
		passInputs(clickpro, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Resume headline"));
		clickOnElement(save);
	
	
	}

	
	

}
