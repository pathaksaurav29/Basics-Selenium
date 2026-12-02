package learning_window_handle;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class FB_new_win_tab {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.get("https://facebook.com/");

		String PID = driver.getWindowHandle();
		Thread.sleep(2000);

//		Creates a new browser window and 
//		switches the focus for future commands of this driver to the new window.
//		driver.switchTo().newWindow(WindowType.TAB);
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://instagram.com/");
		System.out.println(driver.getTitle());

		Thread.sleep(2000);
		driver.close();

		driver.switchTo().window(PID);
		System.out.println(driver.getTitle());

		Thread.sleep(3000);
		driver.quit();
	}
}
