package day21;


import org.openqa.selenium.By;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*Test case1
 *1)Launch the browser(chrome)
 *2) open url  https://demo.opencart.com/
 * 3) validate title should be "your store"
 * 4)close Browser
 */
public class FirstTestCase {

 public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get(" https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		
//		String act_title = driver.getTitle();
//		if(act_title.equals("Your Store")) {
//			System.out.println("Test passed");
//		}
//		else {
//			System.out.println("Test failed");
//		}
		driver.close();
	}

}
