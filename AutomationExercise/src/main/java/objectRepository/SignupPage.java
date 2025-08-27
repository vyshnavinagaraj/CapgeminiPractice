package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignupPage {
	public SignupPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	public WebElement getNameSignup() {
		return nameSignup;
	}

	public WebElement getEmailSignup() {
		return emailSignup;
	}

	public WebElement getSignupbtn() {
		return signupbtn;
	}


	@FindBy(xpath = "//input[@data-qa='signup-name']")
	private WebElement nameSignup;
	
	@FindBy(xpath = "//input[@data-qa='signup-email']")
	private WebElement emailSignup;
	
	@FindBy(xpath = "//button[@data-qa='signup-butto']")
	private WebElement signupbtn ;

}
