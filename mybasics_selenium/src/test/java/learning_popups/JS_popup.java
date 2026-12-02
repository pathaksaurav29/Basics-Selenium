package learning_popups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JS_popup {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://automationwithpiyush.vercel.app/popups.html");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.alertIsPresent());

		Alert ale = driver.switchTo().alert();

		ale.sendKeys("Dingesh");
		ale.accept();

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.alert('welcome to automationwithpiyush !!!')");
		Thread.sleep(2000);
		ale.accept();

		jse.executeScript("window.confirm('Are you sure, you wanna become an SDET ?');");
		Thread.sleep(2000);
		ale.dismiss();

		jse.executeScript("window.prompt('Enter your designation...');");
		Thread.sleep(2000);
		ale.sendKeys("SDET");
		ale.accept();

		Thread.sleep(3000);
		driver.quit();
	}
}
