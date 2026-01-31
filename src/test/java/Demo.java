import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stubno

		// TODO Auto-generated method stub
		
		 System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe"); 
		 WebDriver driver = new ChromeDriver();
		 //driver.get("https://www.tpointtech.com/java-for-loop");
		 driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		 String Acttitle = driver.getTitle();
		 String exptitle = "Account Login";
		if(Acttitle.equals(exptitle))
		{
			System.out.println("the title is correct");
		}
		 driver.close();
		 /*
		 Set<String> m = driver.getWindowHandles();
		 Iterator<String> i = m.iterator();		
		 WebElement e = driver.findElement(By.id(""));
		 List<WebElement> me = driver.findElements(By.id(""));
		 */
	

	}

}
