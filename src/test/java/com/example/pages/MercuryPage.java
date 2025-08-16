package com.example.pages;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MercuryPage {

	public WebDriver driver;
	public Properties OR;

	// Definir elementos

	public By user;
	public By pssW;
	public By confPassw;
	public By btnSubmit2;

	public MercuryPage(WebDriver driver, Properties props) {
		this.driver = driver;
		this.OR = props;

		user = By.id(OR.getProperty("usernameInput"));
		pssW = By.name(OR.getProperty("passwordInput"));
		confPassw = By.name(OR.getProperty("confpasswordInput"));
		btnSubmit2 = By.name(OR.getProperty("submit1"));

	}

	// Acciones de los elementos
	public void addUsuario(String User) {
		driver.findElement(user).sendKeys(User);
	}

	public void addPs(String pPssW) {
		driver.findElement(pssW).sendKeys(pPssW);
	}

	public void addConfpS(String confPPassw) {
		driver.findElement(confPassw).sendKeys(confPPassw);
	}
	
	public void btnSubmit () {
		// Espera explícita para el botón
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(btnSubmit2));
		driver.findElement(btnSubmit2).click();
	}
	
	public void registro (String user, String Ps, String confPs) {
		
			
		this.addUsuario(user);
		this.addPs(Ps);
		this.addConfpS(confPs);
		//this.btnSubmit();
	
		
		
		
	}

}
