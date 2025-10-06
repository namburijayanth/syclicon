package Task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Employee {
	@Test
	public void employee() {
		
		WebDriver driver= new ChromeDriver();
		driver.get("http://49.207.10.149:8882/employee/");
		driver.findElement(By.xpath(""));
		
		
	}

}
