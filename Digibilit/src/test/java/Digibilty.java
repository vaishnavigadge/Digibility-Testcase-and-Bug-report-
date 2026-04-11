import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Digibilty {
	@Test
	public void testValidData()
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://app.digibility.ai/");
		driver.findElement(By.id("email")).sendKeys("vaishnavigadge53@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Pass@123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		String actualTitle=driver.getTitle();
		String expectedTitle="Digibility: Marketing AI Auto-Pilot";
		Assert.assertEquals(actualTitle, expectedTitle);
	}
	@Test
	public void testSpaces()
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://app.digibility.ai/");
		driver.findElement(By.id("email")).sendKeys(" ");
		driver.findElement(By.id("password")).sendKeys(" ");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		String actualUrl=driver.getCurrentUrl();
		Assert.assertTrue(actualUrl.contains("login"));
	}
	@Test
	public void testSpecialsymbol()
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://app.digibility.ai/");
		driver.findElement(By.id("email")).sendKeys("#$%^&*");
		driver.findElement(By.id("password")).sendKeys("#$%^&*");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		String actualUrl=driver.getCurrentUrl();
		Assert.assertTrue(actualUrl.contains("login"));
	}
}
	
		


