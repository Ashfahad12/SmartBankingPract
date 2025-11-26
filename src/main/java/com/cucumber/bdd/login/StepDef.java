package com.cucumber.bdd.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	
	WebDriver driver;
	
	@Given ("Open browser")
	public void goBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	
	@Given ("Go to application page")
	public void goApp() {
		driver.get("file:///C:/Users/tefa2/Downloads/qa_online%20Banking%20monthly_yearly%20statement%20-bug%20fixed.html");
		
	}
	
	@When ("Enter Username {string}")
	public void enterUser(String Username) {
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys(Username);
		
	}
	
	@When ("Enter Password {string}")
	public void enterPass(String Password) {
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys(Password);
		
	}
	
	@When ("Click Login button")
	public void clickLogin() {
		driver.findElement(By.xpath("//*[@value='Login']")).click();
		
	}
	
	@Then ("Check login should pass or fail")
	public void checkLogin() {
		try {
			boolean status = driver.findElement(By.xpath("//*[@id='logoutButton']")).isDisplayed();
			System.out.println("Logout button is visible = " +status);
		} catch (Exception e) {
		}
		
		driver.quit();
		
	}
	
}
