package com.runner;

import java.awt.AWTException;
import java.io.IOException;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;

public class NaukriRunner extends Base_Class{
	@BeforeTest
	private void setupProperty() throws IOException {
		browserLaunch(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
		getUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
		}
	@Test(priority = 1)
	private void validLoginTestMethod() throws IOException {
		PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
	}
	@Test(priority = 2)
	private void validProfileUpdate() throws IOException, InterruptedException {
		PageObjectManager.getPageObjectManager().getProfileUpdate().validProfile();
	}
//	@Test(priority=3)
//	private void validResume() throws AWTException, InterruptedException {
//		PageObjectManager.getPageObjectManager().getResumeUpload().uploadResume();
//		Thread.sleep(5000);
//	}
	@Test(priority = 4)
	private void validHeadline() throws IOException, InterruptedException {
		PageObjectManager.getPageObjectManager().getResumeHeadline().resumeHeadline();
	}
	@Test(priority=5)
	private void keySkills() throws IOException {
		PageObjectManager.getPageObjectManager().getKeySkills().validKeySkills();
	}
	@Test(priority=6)
	private void employeementUpdate() throws IOException {
		PageObjectManager.getPageObjectManager().getEmployeement().validEmployement();
	}
//	@Test(priority=7)
//	private void educationUpdate() throws IOException {
//		PageObjectManager.getPageObjectManager().getEducationPage().validEducation();
//	}
//	@Test(priority=8)
//	private void itSkillsPage() throws IOException, InterruptedException {
//		PageObjectManager.getPageObjectManager().getItSkillsPage().validITSkills();
//	}
//	@Test(priority=9)
//	private void projectsUpdate() throws IOException {
//		PageObjectManager.getPageObjectManager().getProjectsPage().validProject();
//	}
	@Test(priority=10)
	private void profileSummaryUpdate() throws IOException, InterruptedException {
		PageObjectManager.getPageObjectManager().getProfileSummary().validProfileSummary();
	}
	@AfterTest
	private void closeBrowserTestMethod() throws InterruptedException {
		
		//quitBrowser();
	}

}
