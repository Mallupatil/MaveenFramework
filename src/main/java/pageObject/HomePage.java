package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage{
	
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}

	public void clickOnMyAccount() {
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		
	}
	
	public void selectLoginOption() {
		driver.findElement(By.linkText("Login")).click();
	}
	
	public void QuitBrowser() {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.quit();
	}
	
	public void selectRegisterOption() {
		driver.findElement(By.linkText("Register")).click();
	}
	public void selectaddressbook() throws Exception
	{
		driver.findElement(By.xpath("//a[text()='Address Book']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='New Address']")).click();
	}
}
