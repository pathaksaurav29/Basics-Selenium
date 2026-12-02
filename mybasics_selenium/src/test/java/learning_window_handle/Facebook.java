package learning_window_handle;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.facebook.com/");

//		step 1> get the home address 
		String PID = driver.getWindowHandle(); // 32 digits unique session id in string format
		System.out.println(PID);
//		step 2> perform the task which will open new window/s or tab/s
		driver.findElement(By.linkText("Meta Pay")).click();

//		Step 3> once all the windows are opened, get their addresses
		Set<String> CIDs = driver.getWindowHandles(); // returns Set<String> of multiple unique session ids

//		step 4> go through each and every window
		for (String i : CIDs) {
			driver.switchTo().window(i);
			String title = driver.getTitle();
//		step 5> give the condition for your desired webpage and break the loop
			if (title.contains("Pay")) {
				break;
			}
		}

//		step 6> perform the task on your desired webpage
		Thread.sleep(2000);
		driver.close();

//		step 7> come back to home
		driver.switchTo().window(PID);

		Thread.sleep(3000);
		driver.quit();
	}
}
