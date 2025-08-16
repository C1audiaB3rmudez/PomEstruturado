package com.example.pages;

import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyShopLogInPage {
	
	public WebDriver driver;
	public Properties OR;

	// Elementos
	public By email;
	public By pssww;
	public By btnSgnIn;

	public MyShopLogInPage(WebDriver driver, Properties props) {
		this.driver = driver;
		this.OR = props;

		email = By.id(OR.getProperty("emailInputID"));
		pssww = By.id(OR.getProperty("pswInputID"));
		btnSgnIn = By.name("SubmitLogin");

	}
	
	//Acciones
	public void llenarEmail(String mail) {
		driver.findElement(email).sendKeys(mail);
	}
	
	public void llenarpsw(String ppssww) {
		driver.findElement(pssww).sendKeys(ppssww);
	}
	
	public void clicBotonSign() {
		driver.findElement(btnSgnIn).click();
	}
	
	public void login(String usuaMail, String password) {
		this.llenarEmail(usuaMail);
		this.llenarpsw(password);
		this.clicBotonSign();
	}

}
