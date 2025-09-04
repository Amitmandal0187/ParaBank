package Day03;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();

		// check box

		List<WebElement> chechkBox = driver.findElements(By.xpath("//input[@type='checkbox']"));

		/*
		 * for (WebElement webElement : chechkBox) { webElement.click(); }
		 */

		for (int i = 0; i < chechkBox.size(); i++) {

			if (chechkBox.get(i).getAttribute("value").equals("Hockey")
					|| chechkBox.get(i).getAttribute("value").equals("Cricket")) {

				chechkBox.get(i).click();
			}

			if(chechkBox.get(i).isSelected()) {
				
				System.out.println(chechkBox.get(i).getAttribute("value"));
			}
		}

	}

}
