package learning_iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AWP_frames {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://automationwithpiyush.vercel.app/frames.html");
		
//		switch to frame then perform task
//		driver.switchTo().frame("frame_d");
//		driver.switchTo().frame("frame_h");
//		driver.switchTo().frame("frame_i");
//		driver.switchTo().frame("frame_j");
		
		driver.switchTo().frame(3);
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		
		
		driver.findElement(By.id("secret_code")).sendKeys("Kallu Kaliya...");
		
		Thread.sleep(3000);
		driver.quit();
	}
}
