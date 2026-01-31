import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FormFill {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe"); 
		 WebDriver driver = new ChromeDriver();
		 //driver.get("https://www.tpointtech.com/java-for-loop");
		 driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		 driver.findElement(By.xpath("//input[@name='search']")).sendKeys("Apple");
		 driver.findElement(By.xpath("//*[@name='search']")).sendKeys(Keys.ENTER);
		 driver.manage().window().maximize();
		 Thread.sleep(6000);
		 driver.findElement(By.xpath(" //a[contains(text(), 'Apple Cinema 30')]")).click();
		 Thread.sleep(6000);
		 driver.findElement(By.xpath("( //input[@type = 'checkbox' ])[1]")).click();
		 Thread.sleep(6000);
		 driver.close();
	}

}
