package com.TestNG_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LinkedInMessage {

	public static void main(String[] args) throws InterruptedException {

		// Setup Chrome driver
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		// 1. Open LinkedIn
		driver.get("https://www.linkedin.com/login");

		// 2. Login
		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));

		username.sendKeys("akkisettisaikiran3@gmail.com"); // <-- replace with your LinkedIn email
		password.sendKeys("Roshan@08"); // <-- replace with your LinkedIn password
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		Thread.sleep(5000); // wait for login

		// 3. Search Profile
		WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search']"));
		searchBox.sendKeys("Roshitha A");
		searchBox.submit();

		Thread.sleep(5000); // wait for search results

		// 4. Click the first profile (you can refine locator)
		WebElement profile = driver.findElement(By.xpath("(//a[contains(@href,'/in/')])[1]"));
		profile.click();

		Thread.sleep(5000);

		// 5. Click on Message button
		WebElement messageBtn = driver.findElement(By.xpath("//button[contains(@class,'message-anywhere-button')]"));
		messageBtn.click();

		Thread.sleep(3000);

		// 6. Type and Send Message
		WebElement messageBox = driver.findElement(By.xpath("//div[@role='textbox']"));
		String message = "Hi Sharma,\n\n"
				+ "I’m Saikiran Akkisetti, a QA Automation Engineer with 2.5+ years of experience in Selenium with Java, Manual Testing, and API Testing.\n\n"
				+ "I’m currently looking for an immediate opportunity and would appreciate your support with referrals or consideration for any relevant openings in your organization.\n\n"
				+ "Please let me know if there’s anything I can apply for — your help would really make a huge difference in my search.\n\n"
				+ "Thank you!\n" + "Saikiran Akkisetti\n" + "Email: akkisettisaikiran3@gmail.com\n"
				+ "Mobile: 9154222208";

		messageBox.sendKeys(message);

		// Click Send
		driver.findElement(By.xpath("//button[@type='submit' and text()='Send']")).click();

		System.out.println("Message sent successfully!");

		// Close browser
		driver.quit();
	}
}
