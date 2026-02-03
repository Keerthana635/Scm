package properties;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PropertiesConfigfile {

	public static void main(String[] args) throws IOException {

		FileInputStream openFile = new FileInputStream(
				System.getProperty("user.dir") + "/properties/configuration.properties");

		Properties proobject = new Properties();
		proobject.load(openFile);

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		String appUrl = proobject.getProperty("appurl");
		driver.get(appUrl);
		driver.manage().window().maximize();

		String userName = proobject.getProperty("username");
		driver.findElement(By.name("Email")).sendKeys(userName);

		String passwords = proobject.getProperty("password");
		driver.findElement(By.name("Password")).sendKeys(passwords);

		driver.findElement(By.xpath("//button[contains(text(),'Log In')]")).click();

		driver.quit();
	}

}
