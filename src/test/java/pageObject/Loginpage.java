package pageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {

	public WebDriver driver;
	public WebDriverWait wait;

	// constructor
	public Loginpage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);

	}

	@FindBy(name = "Email")
	WebElement email;

	@FindBy(name = "Password")
	WebElement pwd;

	@FindBy(xpath = "//button[contains(text(),'Log In')]")
	WebElement loginButton;

	public void setEmail(String username) {
		wait.until(ExpectedConditions.visibilityOf(email));
		email.sendKeys(username);

	}

	public void setPassword(String password) {
		wait.until(ExpectedConditions.visibilityOf(pwd));
		pwd.sendKeys(password);

	}

	public void loginBtn() {
		wait.until(ExpectedConditions.visibilityOf(loginButton));
		loginButton.click();

	}
}
