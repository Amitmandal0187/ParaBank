package Day01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class webDriverInstallation {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver(); // chrome driver object creration, chrome extestion
		// edge opera chrome 
		
		
		driver.get("http://www.automationpractice.pl/index.php?");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	//	driver.manage().window().minimize();
		
		driver.close();
		
		
		
	}

}
