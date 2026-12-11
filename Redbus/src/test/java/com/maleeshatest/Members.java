package com.maleeshatest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Members {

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

		driver.findElement(By.xpath("//span[normalize-space()='Members & Payments']")).click();

		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//button[normalize-space()='Add Member']")).click();

		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//input[@class='flex h-9 w-full rounded-md border border-input bg-transparent px-3 py-1 text-base shadow-sm transition-colors file:border-0 file:bg-transparent file:text-sm file:font-medium file:text-foreground placeholder:text-muted-foreground focus-visible:outline-none focus-visible:ring-1 focus-visible:ring-ring disabled:cursor-not-allowed disabled:opacity-50 md:text-sm'])[1]")).sendKeys("Tester");

		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input)[3]")).sendKeys("0112241842");

		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("Tester@hotmail.com");

		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

		Thread.sleep(5000);
		
		

		// Close browser
		driver.quit();
	}
}