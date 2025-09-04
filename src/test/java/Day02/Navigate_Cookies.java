package Day02;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Navigate_Cookies {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		// delete all cookies
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/"); 

		// navigate()
		//driver.navigate().to("https://mvnrepository.com/artifact/commons-io/commons-io");

		Thread.sleep(2000);

	//	driver.navigate().back(); // to nviagte back page

		driver.navigate().refresh();

	/*	System.out.println("current url is :" + driver.getCurrentUrl());
		
		System.out.println("title is :"+driver.getTitle());
		
		System.out.println("resource page: "+driver.getPageSource());
*/
	}

}
