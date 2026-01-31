import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe"); 
		 WebDriver driver = new ChromeDriver();
		 //driver.get("https://www.tpointtech.com/java-for-loop");
		 driver.get("https://demo.automationtesting.in/Register.html");
		 Thread.sleep(5000);
		 WebElement dropdown = driver.findElement(By.id("Skills"));
		 		 
		 Select sel = new Select(dropdown);
		 String firstvalue = sel.getOptions().get(0).getText();
		 System.out.println(firstvalue);
		 
		 String Secondvalue = sel.getOptions().get(1).getText();
		 System.out.println(Secondvalue);
		 
		 for(int i=0; i<sel.getOptions().size(); i++)
		 {
			 String dropdownvalues = sel.getOptions().get(i).getText();
			 System.out.println(dropdownvalues);
		 }
		 
		 driver.close();

	}

}
