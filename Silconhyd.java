package Task;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Silconhyd {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions op=new  ChromeOptions ();
		op.addArguments("start-maximized");
		op.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		op.setExperimentalOption("useAutomationExtension", false);
		WebDriver driver= new ChromeDriver(op);
		driver.get("https://siliconhyderabad.com/institute/signin/");
		WebElement ele= driver.findElement(By.xpath("//select[@class=\"form-select\"]")); 
		Select act= new Select(ele);
		act.selectByIndex(2);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("harshadevops@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Jaya@143");
		WebElement ele1=driver.findElement(By.xpath("//button[@class='btn btn-success w-100']"));
		Actions act1= new Actions(driver);
		act1.moveToElement(ele1).click().build().perform();
		JavascriptExecutor obj= (JavascriptExecutor)driver;
		obj.executeScript("window.scrollBy(0,800)");
		Thread.sleep(2000);
		WebElement ele2=driver.findElement(By.xpath("(//span[text()='Settings'])[3]"));
		Actions act2= new Actions(driver);
		act1.moveToElement(ele2).click().build().perform();
		driver.findElement(By.xpath("//a[text()='Course Offered']")).click();
		driver.findElement(By.xpath("//a[@href='/institute/create_course/']")).click();
		driver.findElement(By.xpath("//input[@id=\"course_title\"]")).sendKeys("FULLSTACKTESTING");
		driver.findElement(By.xpath("(//span[@class='select2-selection__rendered'])[1]")).click();
		driver.findElement(By.xpath("//li[text()='IT']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='select2-selection__rendered'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Testing Tools']")).click();
		driver.findElement(By.xpath("(//span[@class='select2-selection__rendered'])[3]")).click();
		driver.findElement(By.xpath("//li[text()='Automation Testing']")).click();
		driver.findElement(By.xpath("//input[@type='number']")).sendKeys("15000");
		driver.findElement(By.xpath("//input[@name='discount_fees']")).sendKeys("4");
		driver.findElement(By.xpath("(//span[@class='select2-selection__rendered'])[4]")).click();
		driver.findElement(By.xpath("//li[text()='Core']")).click();
		WebElement ele3=	driver.findElement(By.xpath("//select[@name=\"training_type\"]"));
		Select act3=new Select (ele3);
		act3.selectByIndex(3);
		Thread.sleep(1000);
		WebElement ele4=driver.findElement(By.xpath("//select[@name='batch_level']"));
		Select act4=new Select (ele4);
		act4.selectByIndex(2);
		driver.findElement(By.xpath("//input[@id=\"course_duration\"]")).sendKeys("90");
		Thread.sleep(1000);
		WebElement ele5=driver.findElement(By.xpath("//input[@id='card_img']"));
		ele5.sendKeys("C:\\Users\\DELL\\Downloads\\test.png");
		WebElement ele6=driver.findElement(By.xpath("//select[@name='video_tutorial']"));
		Select act5=new Select(ele6);
		act5.selectByIndex(1);
		WebElement ele7=driver.findElement(By.xpath("//select[@name='quizes_field']"));
		Select act6=new Select(ele7);
		act6.selectByIndex(2);
		WebElement ele8=driver.findElement(By.xpath("//select[@name='mocks_field']"));
		Select act7=new Select(ele8);
		act7.selectByIndex(2);
		WebElement ele9=driver.findElement(By.xpath("//select[@name='assignment_field']"));
		Select act9=new Select(ele9);
		act9.selectByIndex(2);
		WebElement ele10=driver.findElement(By.xpath("//select[@name='worksheet_field']"));
		Select act10=new Select(ele10);
		act10.selectByIndex(2  );
		driver.findElement(By.xpath("(//span[@role='combobox'])[5]")).sendKeys("english");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[text()='English']")).click();
		Thread.sleep(2000);	
		driver.findElement(By.xpath("(//span[@role='combobox'])[6]")).sendKeys("Ameerpet");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[text()='Ameerpet']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//span[@role='combobox'])[7]")).sendKeys("co");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[text()='Core Java']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//textarea[@id='short_desc']")).sendKeys("testing is process of valdition");
		driver.findElement(By.xpath("(//div[@role='textbox'])[1]")).sendKeys("Software testing is the process of evaluating a software application or system to check whether it meets the specified requirements and works as expected. The main goal of testing is to identify defects, ensure quality, and verify that the software is reliable, secure, and user-friendly before it is released.");
		driver.findElement(By.xpath("(//div[@role='textbox'])[2]")).sendKeys("Verification and Validation: Ensures the software is built correctly (verification) and meets user needs (validation).\r\n");
		JavascriptExecutor obj1= (JavascriptExecutor)driver;
		obj1.executeScript("window.scrollBy(0,800)");
		WebElement oG=	driver.findElement(By.xpath("//button[text()='Create ']"));
		Actions oj=new Actions (driver);
		oj.moveToElement(oG).click().build().perform();

	}
}
