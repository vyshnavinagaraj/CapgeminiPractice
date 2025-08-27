package BaseClass;

import java.io.IOException;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import genericUtility.ExcelUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import objectRepository.AccountDetails;
import objectRepository.SignupPage;
import objectRepository.SinupLoginPage;
import objectRepository.WelcomePage;

public class BaseClass {
	public WebDriver driver;
	public static WebDriver sDriver =null;
	PropertyUtility putil= new PropertyUtility();
	ExcelUtility eutil = new ExcelUtility();
	WebDriverUtility wutil = new WebDriverUtility();
	
@BeforeClass
public void loadtheBrowser() {
	driver= new ChromeDriver();
	sDriver =driver;
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://automationexercise.com/");
	
}


@BeforeMethod
public void gettheLogin() throws IOException {
	
	WelcomePage wp = new WelcomePage(driver);
	wp.getLogin().click();
	
	String exc="New User Signup!";
	String act = driver.findElement(By.xpath("//h2[text()='New User Signup!']")).getText();
	//Assert.assertEquals(act, exc,"It's not matching");
	Assert.assertEquals(exc, act,"Its not match");
	Reporter.log("New User Signup!",true);
  
	
	String UserName =eutil.ExcelUtility("AutomationExercise", 0, 1);
	String Email = eutil.ExcelUtility("AutomationExercise", 1,1);
	String Password = eutil.ExcelUtility("AutomationExercise", 2, 1);
	SignupPage sup = new SignupPage(driver);
	
//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-qa='signup-name']")));
	
	
	sup.getNameSignup().sendKeys(UserName);
	sup.getEmailSignup().sendKeys(Email);
	sup.getSignupbtn().click();
	
//	AccountDetails acd = new AccountDetails(driver);
//	acd.getPassword().sendKeys(Password);
//	
//	wutil.scrolltoElement(ele);
	
//	SinupLoginPage sulp = new SinupLoginPage(driver);
//	
//    String UNAME = putil.getTheDataFromPropertyFile("UserName");
//    String PSWD = putil.getTheDataFromPropertyFile("Password");
//    
//    sulp.getEmail().sendKeys(UNAME);
//    sulp.getPassword().sendKeys(PSWD);
//    sulp.getLogbtn().click();
    
    
    
  
}


@AfterClass
public void closetheBrowser() throws InterruptedException {
	Thread.sleep(3000);
	driver.quit();
}
	

}
