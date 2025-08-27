package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountDetails {
	
public AccountDetails(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getPassword() {
	return password;
}

	@FindBy(id = "password")
	private WebElement password;

	
}
