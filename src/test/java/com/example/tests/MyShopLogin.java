package com.example.tests;

import java.io.IOException;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.example.base.TestBase;
import com.example.pages.MyShopLogInPage;

public class MyShopLogin extends TestBase{
	
	String loginBaseURL;

	@Test(priority = 1)
	public void loginExitosoPOM() throws IOException {

		loginBaseURL = config.getProperty("myShopURL");

		driver.get(loginBaseURL);
		driver.manage().window().maximize();

		ExtentTest test = this.report
				.createTest("TC-001 - Login de usuario exitoso con credenciales válidas (Page Object Model)");

		test.log(Status.INFO, "Datos del login");
		test.info(MediaEntityBuilder
				.createScreenCaptureFromPath(utils.captureScreen(this.driver, config.getProperty("testEvidencePath")))
				.build());

		MyShopLogInPage myShopLogInPage = new MyShopLogInPage(driver, OR);
		myShopLogInPage.login(inputData.getProperty("emailUserValue"), inputData.getProperty("pswUserValue"));
		myShopLogInPage.clicBotonSign();
	}

	@Test(priority = 2)
	public void loginFallidoPOM() throws IOException {

		loginBaseURL = config.getProperty("myShopURL");
		driver.navigate().to(loginBaseURL);

		ExtentTest test2 = this.report
				.createTest("TC-002 - Login de usuario fallido con credenciales intercambiadas (Page Object Model)");

		test2.log(Status.INFO, "Datos del login");
		test2.info(MediaEntityBuilder
				.createScreenCaptureFromPath(utils.captureScreen(this.driver, config.getProperty("testEvidencePath")))
				.build());

		MyShopLogInPage myShopLogInPage = new MyShopLogInPage(driver, OR);
		myShopLogInPage.login(inputData.getProperty("pswUserValue"), inputData.getProperty("emailUserValue"));
		myShopLogInPage.clicBotonSign();

	}

}
