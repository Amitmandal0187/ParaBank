package Day01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElementsSelenium {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();

		// find element = its find single loactor or xpath in web elements =web brpwser
	WebElement element=	driver.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy']"));
	element.sendKeys("dshtgjh");
	element.clear();
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("gcvsgsx");
	//	driver.findElement(By.xpath("//button[@name='login']")).click();

	}

}
