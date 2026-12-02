package learning_javascript;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice_Zomato {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

//		driver.get("https://www.zomato.com/");

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.location='https://www.zomato.com/';");
//		 jse.executeAsyncScript("");
//
//		 jse.executeScript("window.scrollBy(0,500);");
//		 Thread.sleep(500);
//		 jse.executeScript("window.scrollBy(0,500);");
//		 Thread.sleep(500);
//		 jse.executeScript("window.scrollBy(0,500);");
//		 Thread.sleep(500);
//		 jse.executeScript("window.scrollBy(0,500);");

//		String url1 = "https://www.instagram.com/";
		String url2 = "https://automationwithpiyush.vercel.app/locatorsSignin.html";
//		String url3 = "https://www.amazon.com/";

//		jse.executeScript("window.location='https://www.instagram.com/';");
//		jse.executeScript("window.location='" + url1 + "';");
//		Thread.sleep(1000);
		jse.executeScript("window.location='" + url2 + "';");
//		Thread.sleep(1000);
//		jse.executeScript("window.location='" + url3 + "';");

//		jse.executeScript("window.location=arguments[0];", url1);
//		Thread.sleep(1000);
//		jse.executeScript("window.location=arguments[0];", url2);
//		Thread.sleep(1000);
//		jse.executeScript("window.location=argument[2];", url1, url2, url3); 
//		JavascriptException: javascript error: argument is not defined

		WebElement un = driver.findElement(By.id("email"));
		jse.executeScript("arguments[0].value='admin';", un);

//		https://www.oracle.com/java/technologies/javase-jdk26-doc-downloads.html
//		jse.executeScript("");

//		driver.navigate().to("https://www.oracle.com/java/technologies/javase-jdk26-doc-downloads.html");
		jse.executeScript("window.location='https://www.oracle.com/java/technologies/javase-jdk26-doc-downloads.html';");
		
		WebElement link = driver.findElement(By.linkText("jdk-26.0.1_doc-all.zip"));
//		link.click();
		jse.executeScript("arguments[0].click();", link);

		WebElement button = driver.findElement(By.linkText("Download jdk-26.0.1_doc-all.zip"));
//		button.click();
		jse.executeScript("arguments[0].click();", button);

		Thread.sleep(3000);
		driver.quit();
	}
}
