package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.ITSkillsInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class ITSkillsPage extends Base_Class implements ITSkillsInterfaceElements {
	@FindBy(xpath=addit_xpath)
	private WebElement add;
	@FindBy(id=skill_id)
	private WebElement skill;
	@FindBy(xpath=soft_xpath)
	private WebElement soft;
	@FindBy(xpath=last_xpath)
	private WebElement last;
	@FindBy(xpath=year_xpath)
	private WebElement year;
	@FindBy(xpath=exp_xpath)
	private WebElement exp;
	@FindBy(xpath=slectexp_xpath)
	private WebElement selectexp;
	@FindBy(xpath=month_xpath)
	private WebElement month;
	@FindBy(xpath=selectmonth_xpath)
	private WebElement selectmonth;
	@FindBy(xpath=save_xpath)
	private WebElement save;
	
   public ITSkillsPage() {
	   PageFactory.initElements(driver, this);
   }
   public void validITSkills() throws IOException, InterruptedException {
	   scrollDown(500);
	   //scrollIntoElement(add);
//	   explicitWait("seconds", 10, add);
	   clickOnElement(add);
	   clickOnElement(skill);
	   passInputs(soft, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Key Skills"));
	   clickOnElement(last);
	   clickOnElement(year);
	   clickOnElement(exp);
	   clickOnElement(selectexp);
	   clickOnElement(month);
	   clickOnElement(selectmonth);
	   clickOnElement(save);
   }
	
}
