package genericUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class WebDriverUtility {
public static WebDriver driver;
	public static void scrolltoElement(WebElement ele)
	{
		Actions act = new Actions(driver);
		WebElement element=driver.findElement(By.id("address1"));
		act.scrollToElement(element);
	}
}
