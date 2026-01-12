package program;

import org.openqa.selenium.chrome.ChromeDriver;

public class KalyanSilkTitle {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\USER\\Selenium\\Web driver\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.kalyansilks.com/");
		System.out.println("The title of the webpage is: " + driver.getTitle());
		driver.quit();
	}
}
