package com.maleeshatest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LunchURL {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://sjycpamunugama.lovable.app");

		// Wait for page to load
		Thread.sleep(3000);

		// Enter Email
		driver.findElement(By.id("email")).sendKeys("maleeshananayakkara@gmail.com");

		Thread.sleep(1000);

		// Enter Password
		driver.findElement(By.id("password")).sendKeys("Maleesha123");

		Thread.sleep(1000);

		// Click Sign in
		driver.findElement(By.xpath("(//button[normalize-space()='Sign in'])[1]")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[normalize-space()='Income']")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[normalize-space()='Expenses']")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[normalize-space()='Members & Payments']")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[normalize-space()='Collections']")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[normalize-space()='Reports']")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[normalize-space()='AI Assistant']")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[normalize-space()='Users']")).click();

		Thread.sleep(5000);

		// Close browser
		driver.quit();
	}
}