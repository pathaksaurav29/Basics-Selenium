package learning_window_handle;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AWP_windowHandle {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		driver.get("https://automationwithpiyush.vercel.app/");
		
//		step 1> get the home address 
		String PID = driver.getWindowHandle();
		
//		step 2> perform the task which will open new window/s or tab/s
		driver.findElement(By.xpath("//button[contains(text(), 'Everywhere')]")).click();
		
//		Step 3> once all the windows are opened, get their addresses
		Set<String> CIDs = driver.getWindowHandles();
		
//		step 4> go through each and every window
		for( String i : CIDs ) {
			driver.switchTo().window(i);
//		step 5> give condition for your desired web-page and break the loop
			if (driver.getTitle().contains("X")) {
				break;
			}
			Thread.sleep(2000);
		}
//		step 6> perform the task on your desired web-page
		Thread.sleep(2000);
		driver.close();
		
		Thread.sleep(3000);
//		step 7> come back to home
		driver.switchTo().window(PID);

		Thread.sleep(3000);
		driver.quit();
	}
}
