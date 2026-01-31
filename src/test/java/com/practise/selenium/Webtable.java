package com.practise.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtable {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//Thread.sleep(5000);
		//JavascriptExecutor js = (JavascriptExecutor)driver; 
		//js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		//driver.findElement(By.id("singleFileInput")).sendKeys("D:\\Imran\\IMRAN-PRACTISE\\AFSHAN AUTO\\testdata\\Introduction Kubernetes.pdf");
		 int rowcount = driver.findElements(By.cssSelector("table[name='BookTable'] tbody tr")).size();
		 System.out.println(rowcount);
		 for(int i=2; i<=rowcount; i++)
		 {
			WebElement columnvalue = driver.findElement(By.cssSelector("table[name='BookTable'] tbody tr:nth-child("+i+") td:nth-child(1)"));
			 	System.out.println(columnvalue.getText());
		 }
	}

}
