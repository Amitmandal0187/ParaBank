package Day03;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectDropdown {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		
		WebElement element=driver.findElement(By.id("Skills"));
		
		Select select=new Select(element);  // upcasting
		
		select.selectByValue("Android");
		
		Thread.sleep(4000);
		select.selectByValue("Configuration");
		
	/*	List<WebElement> dropdown=select.getAllSelectedOptions();
		
		
		for (WebElement slectedValue : dropdown) {
			
			System.out.println(slectedValue.getAttribute("value"));
		}
		*/
	}

}
