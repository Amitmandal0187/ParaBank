package Day03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleRadioButton {

	public static void main(String[] args) throws InterruptedException {

	WebDriver driver=new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Register.html");
	driver.manage().window().maximize();
	
	WebElement radiobutton=driver.findElement(By.xpath("//input[@value='FeMale']"));
	radiobutton.click();
	
	
//	boolean radiobutton=driver.findElement(By.xpath("//input[@value='Male']")).isEnabled();
	
	if (radiobutton.isEnabled()) {
		System.out.println("radio button is selected");
	} else {

		System.out.println("radio button is not selected");
	}
	
	Thread.sleep(3000);
	driver.quit();
	
	}

}
