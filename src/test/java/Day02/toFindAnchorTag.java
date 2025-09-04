package Day02;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class toFindAnchorTag {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		// find anchor tag =size  a:herf
		
	List<WebElement> ww=	driver.findElements(By.tagName("input"));
		System.out.println(ww.size());  //6
		
		for (WebElement w : ww) {
			System.out.println(w.getAttribute("type")); // Attribute--- "type=hidden"
		}
	}

}
