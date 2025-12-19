package com.pageobjectmanager;

import com.interfaceelements.ITSkillsInterfaceElements;
import com.pageobjectmodel.EducationPage;
import com.pageobjectmodel.EmployeementPage;
import com.pageobjectmodel.ITSkillsPage;
import com.pageobjectmodel.KeySkillsPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.ProfielSummaryPage;
import com.pageobjectmodel.ProfileUpdatePage;
import com.pageobjectmodel.ProjectsPage;
import com.pageobjectmodel.ResumeHeadLinePage;
import com.pageobjectmodel.ResumeUploadPage;
import com.utility.ExcelUtility;
import com.utility.FileReaderManager;

public class PageObjectManager {
	private FileReaderManager fileReader;
	private LoginPage loginPage;
	private static PageObjectManager pageObjectManager;
	private ProfileUpdatePage profileUpdate;
	private ResumeUploadPage resumeUpload;
	private ResumeHeadLinePage resumeHeadline;
	private KeySkillsPage keySkills;
	private ExcelUtility excelUtility;
	private EmployeementPage employeement;
	private EducationPage educationPage;
	private ITSkillsPage itSkillsPage;
	private ProjectsPage projectsPage;
	private ProfielSummaryPage profileSummary;

	public FileReaderManager getFileReader() {
		if (fileReader == null) {
			fileReader = new FileReaderManager();
		}
		return fileReader;
	}

	public LoginPage getLoginPage() {
		if (loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}

	public static PageObjectManager getPageObjectManager() {
		if (pageObjectManager == null) {
			pageObjectManager = new PageObjectManager();
		}
		return pageObjectManager;
	}

	public ProfileUpdatePage getProfileUpdate() {
		if (profileUpdate == null) {
			profileUpdate = new ProfileUpdatePage();
		}
		return profileUpdate;
	}

	public ResumeUploadPage getResumeUpload() {
		if (resumeUpload == null) {
			resumeUpload = new ResumeUploadPage();
		}
		return resumeUpload;
	}

	public ResumeHeadLinePage getResumeHeadline() {
		if (resumeHeadline == null) {
			resumeHeadline = new ResumeHeadLinePage();
		}
		return resumeHeadline;
	}

	public KeySkillsPage getKeySkills() {
		if (keySkills == null) {
			keySkills = new KeySkillsPage();
		}
		return keySkills;
	}

	public ExcelUtility getExcelUtility() {
		if (excelUtility == null) {
			excelUtility = new ExcelUtility();
		}
		return excelUtility;
	}

	public EmployeementPage getEmployeement() {
		if (employeement == null) {
			employeement = new EmployeementPage();
		}
		return employeement;
	}

	public EducationPage getEducationPage() {
		if (educationPage == null) {
			educationPage = new EducationPage();
		}
		return educationPage;
	}

	public ITSkillsPage getItSkillsPage() {
		if (itSkillsPage == null)
			itSkillsPage = new ITSkillsPage();
		return itSkillsPage;
	}

	public ProjectsPage getProjectsPage() {
		if (projectsPage == null) {
			projectsPage = new ProjectsPage();
		}
		return projectsPage;
	}

	public ProfielSummaryPage getProfileSummary() {
		if (profileSummary == null) {
			profileSummary = new ProfielSummaryPage();
		}
		return profileSummary;
	}

}
