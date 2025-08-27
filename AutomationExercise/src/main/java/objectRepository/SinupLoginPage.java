package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SinupLoginPage {
	
	
	public SinupLoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	@FindBy(xpath = "//button[text()='Login']")
	private WebElement logbtn;
	
	@FindBy(xpath = "//input[@data-qa='login-email']")
	private WebElement email;
	
	@FindBy(xpath = "//input[@data-qa='login-password']")
	private WebElement password;
	
	

	
	public WebElement getEmail() {
		return email;
	}


	public WebElement getPassword() {
		return password;
	}


	public WebElement getLogbtn() {
		return logbtn;
	}

	
}
