
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GFG_Chrome {

	public static void main(String args[])
	{
		
		WebDriver driver = new ChromeDriver();
		
		// Maximize the browser
		driver.manage().window().maximize();

		// Launch Website
		driver.get("https://www.facebook.com");
		System.out.println(driver.getTitle());
		
		driver.findElement(By.name("email")).sendKeys("JohnDoe@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("John@123");
		driver.findElement(By.name("login")).click();
	}
}
