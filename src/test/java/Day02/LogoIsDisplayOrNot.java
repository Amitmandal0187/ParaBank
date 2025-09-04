package Day02;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoIsDisplayOrNot {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
/*		WebElement logo=driver.findElement(By.xpath("//img[@class='fb_logo _8ilh img']")); // logo
		
		System.out.println("Logo is display : Facebook  "+ logo.isDisplayed()); //t f
		
*/
		
		boolean logo=driver.findElement(By.xpath("//img[@class='fb_logo _8ilh img']")).isDisplayed();
		
		if (logo==true) {
			
			
			System.out.println("Logo is present : Facebook");
		} else {

			System.out.println("Logo is not present ");
		}
	}

}
