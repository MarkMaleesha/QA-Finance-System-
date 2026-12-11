package com.maleeshatest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Income {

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
		 
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click(); 
 
		Thread.sleep(3000); 
		 
		driver.findElement(By.xpath("//input[@id='amount']")).sendKeys("1000"); 
 
		Thread.sleep(1000); 
		 
		// Click Category dropdown
		driver.findElement(By.xpath("(//button[@class='flex h-9 w-full items-center justify-between whitespace-nowrap rounded-md border border-input bg-transparent px-3 py-2 text-sm shadow-sm ring-offset-background cursor-pointer data-[placeholder]:text-muted-foreground focus:outline-none focus:ring-1 focus:ring-ring disabled:cursor-not-allowed disabled:opacity-50 [&>span]:line-clamp-1'])[1]")).click();

		Thread.sleep(1000);

		// Select Easter
		driver.findElement(By.xpath("//div[@role='option' and normalize-space()='Easter']")).click();

		Thread.sleep(1000);
		 
		driver.findElement(By.xpath("//input[@id='desc']")).sendKeys("Test"); 
 
		Thread.sleep(1000); 
		 
		driver.findElement(By.xpath("//button[normalize-space()='Save']")).click(); 
 
		Thread.sleep(5000); 
		 
		// Close browser 
		driver.quit(); 
	} 
}