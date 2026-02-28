package Helper;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class Config {
	public static WebDriver driver;
	public static void maximiseWindow() {
		driver.manage().window().maximize();
		
	}
public static void attent () {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
}
