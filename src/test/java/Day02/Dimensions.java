package Day02;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Dimensions {

	public static void main(String[] args) {


		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		// delete all cookies
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/"); 
		
		// Dimensions iska object creation padta hai
		
	//	Dimension dimension=new Dimension(400, 200);
	//	driver.manage().window().setSize(dimension); // 400,200
		
		// point 
		
		Point point=new Point(400,300);
		driver.manage().window().setPosition(point);
	}

}
