package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.EducationInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class EducationPage extends Base_Class implements EducationInterfaceElements {
	@FindBy(xpath=addedu_xpath)
	private WebElement education;
	@FindBy(xpath=edu_xpath)
	private WebElement edu;
	@FindBy(linkText=selectedu_linkText)
	private WebElement selectedu;
	@FindBy(id=univ_id)
	private WebElement univ;
	@FindBy(xpath=course_xpath)
	private WebElement course;
	@FindBy(xpath=selectcourse_xpath)
	private WebElement selectcourse;
	@FindBy(id=speci_id)
	private WebElement specialization;
	@FindBy(xpath=selectspeci_xpath)
	private WebElement selectspeci;
	@FindBy(xpath=startyear_xpath)
	private WebElement startyear;
	@FindBy(xpath=selectyear_xpath)
	private WebElement selectyear;
	@FindBy(xpath=endyear_xpath)
	private WebElement endyear;
	@FindBy(xpath=selectend_xpath)
	private WebElement selectend;
	@FindBy(xpath=grade_xpath)
	private WebElement grade;
	@FindBy(linkText=selectGrade_xpath)
	private WebElement selectGrade;
	@FindBy(id=marks_id)
	private WebElement marks;
	@FindBy(xpath=save_xpath)
	private WebElement save;
	
	public EducationPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void validEducation() throws IOException {
		//scrollDown(500);
		explicitWait("seconds", 10, education);
		clickOnElement(education);
		clickOnElement(edu);
		clickOnElement(selectedu);
		clickOnElement(univ);
		univ.clear();
		passInputs(univ, PageObjectManager.getPageObjectManager().getExcelUtility().getCellValue("DATA", "ID", "University"));
		clickOnElement(course);
		clickOnElement(selectcourse);
		clickOnElement(specialization);
		clickOnElement(selectspeci);
		clickOnElement(startyear);
		clickOnElement(startyear);
		clickOnElement(endyear);
		clickOnElement(selectend);
		clickOnElement(grade);
		clickOnElement(marks);
		clickOnElement(save);
		
	}
}
