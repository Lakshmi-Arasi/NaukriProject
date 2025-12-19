package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.EmployeementInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class EmployeementPage extends Base_Class implements EmployeementInterfaceElements {
	@FindBy(xpath=employ_xpath)
	private WebElement employ;
	@FindBy(xpath=clickyears_xpath)
	private WebElement clickyears;
	@FindBy(xpath=years_xpath)
	private WebElement years;
	@FindBy(xpath=clickmonths_xpath)
	private WebElement clickmonths;
	@FindBy(xpath=months_xpath)
	private WebElement months;
	@FindBy(id=company_id)
	private WebElement company;
	@FindBy(name=job_name)
	private WebElement job;
	@FindBy(xpath=startyear_xpath)
	private WebElement startyear;
	@FindBy(xpath=clickyear_xpath)
	private WebElement clickyear;
	@FindBy(xpath=startmonth_xpath)
	private WebElement startmonth;
	@FindBy(xpath=clickmonth_xpath)
	private WebElement clickmonth;
	@FindBy(id=salary_id)
	private WebElement salary;
	@FindBy(id=salarycompo_id)
	private WebElement salarycompo;
	@FindBy(xpath=fixed_xpath)
	private WebElement fixed;
	@FindBy(name=skillused_name)
	private WebElement skillused;
	@FindBy(id=jobdesc_id)
	private WebElement jobdesc;
	@FindBy(xpath=notice_xpath)
	private WebElement notice;
	@FindBy(xpath=save_xpath)
	private WebElement save;
	@FindBy(id=notice1_id)
	private WebElement notice1;
	
	public EmployeementPage() {
		PageFactory.initElements(driver, this);
	}
	public void validEmployement() throws IOException {
		clickOnElement(employ);
		clickOnElement(clickyears);
		clickOnElement(years);
		clickOnElement(clickmonths);
		clickOnElement(months);
		clickOnElement(company);
		company.clear();
		passInputs(company, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Company"));
		job.clear();
		passInputs(job, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Job Title"));
		scrollIntoElement(startyear);
		clickOnElement(startyear);
		clickOnElement(clickyear);
		clickOnElement(startmonth);
		clickOnElement(clickmonth);
		salary.clear();
		passInputs(salary, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Salary"));
		clickOnElement(salarycompo);
		clickOnElement(fixed);
		clickOnElement(skillused);
		skillused.clear();
		passInputs(skillused, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Skills Used"));
		clickOnElement(jobdesc);
		jobdesc.clear();
		passInputs(jobdesc, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "Job Title"));
		clickOnElement(notice1);
		clickOnElement(notice);
		clickOnElement(save);
	}
	

	

}



