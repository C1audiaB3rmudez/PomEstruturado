package com.example.tests;

import java.io.IOException;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.example.base.TestBase;
import com.example.pages.MercuryPage;

public class MercuryToursRegTest extends TestBase {

	String loginBaseURL;

	@Test
	public void regiMercury() throws IOException, InterruptedException {

		loginBaseURL = config.getProperty("mercuryUrl");
		driver.get(loginBaseURL);
		driver.manage().window().maximize();

		MercuryPage mPage = new MercuryPage(driver, OR);

		mPage.registro(inputData.getProperty("userValue"), inputData.getProperty("pseValue"),
				inputData.getProperty("confPswValue"));
		ExtentTest test = this.report.createTest("TC-001 - Registrar Usuario (Page Object Model)");

		test.log(Status.INFO, "Datos del login");
		test.info(MediaEntityBuilder
				.createScreenCaptureFromPath(utils.captureScreen(this.driver, config.getProperty("testEvidencePath")))
				.build());

	}
}
