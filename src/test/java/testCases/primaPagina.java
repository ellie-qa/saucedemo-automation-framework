package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;



public class primaPagina {

	public static void main(String[] args) {
		// acesta este un comentariu Single Line
		
		/*
		 * acesta este un comentariu Multi Line
		 */

		FirefoxDriver driver=new FirefoxDriver();//cream obiectul firefoxdriver si il stabilim variabila driver, pe care ulterior o v-om putea apela  
		driver.get("https://saucedemo.com");
		driver.manage().window().maximize();
 driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
 driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
 driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
 driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-fleece-jacket\"]")).click();
 driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[1]/div[3]/a/span")).click();
 driver.findElement(By.xpath("//*[@id=\"checkout\"]")).click();
 driver.findElement(By.xpath("//*[@id=\"first-name\"]")).sendKeys("Standard");
 driver.findElement(By.xpath("//*[@id=\"last-name\"]")).sendKeys("User");
 driver.findElement(By.xpath("//*[@id=\"postal-code\"]")).sendKeys("2026");
 driver.findElement(By.xpath("//*[@id=\"continue\"]")).click();
 driver.findElement(By.xpath("//*[@id=\"finish\"]")).click();
		
		
		
		
	}

}
