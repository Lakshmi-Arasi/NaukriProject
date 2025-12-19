package com.listner;

import java.io.IOException;

import com.aventstack.extentreports.ExtentTest;
import com.base.Base_Class;

public class ExtentReport_Test extends Base_Class{
public static ExtentTest extentTest;
	
	public void extentTestReportStartup() {
		extentReportStart(null);
	}
	public void extentReportEnd() throws IOException {
		extentReportTearDown(null);
	}


}
