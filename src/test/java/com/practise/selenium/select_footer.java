package com.practise.selenium;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class select_footer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/books");
		
		//select the footer links of social media.
		String text_follow = driver.findElement(By.cssSelector(".follow-us")).getText();
		System.out.println(text_follow);
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		System.out.println(driver.findElement(By.cssSelector(".follow-us ul li:nth-child(1)")).getText());
		driver.findElement(By.cssSelector("div[class='block block-category-navigation'] li:nth-child(2) a:nth-child(1)")).click();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		//driver.findElement(By.cssSelector(".follow-us ul li:nth-child(1)")).sendKeys(Keys.ENTER);
		//WebElement hiddenElement = driver.findElement(By.cssSelector(".follow-us ul li:nth-child(2)"));
		//js.executeScript("arguments[0].click();",  hiddenElement);
		//driver.close();
		}

}
