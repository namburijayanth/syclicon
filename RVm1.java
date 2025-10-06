package Task;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.github.javafaker.Faker;

public class RVm1 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("http://49.207.10.149:8882/master-sign-in/");
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("riskerjayanth143@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Jaya@123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		JavascriptExecutor obj= (JavascriptExecutor)driver;
		obj.executeScript("window.scrollBy(0,800)");
		Thread.sleep(2000);
		WebElement ele=driver .findElement(By.xpath("//i[@class='ri-user-settings-fill ']"));
		Actions n=new Actions(driver);
		n.moveToElement(ele).click().perform();
		Thread.sleep(2000);
		for(int i=0;i<2;i++) {
		driver.findElement(By.xpath("(//div[@class='flex-grow-1'])[7]")).click();
		WebElement ele1=driver.findElement(By.xpath("(//select [@class='form-select'])[1]"));
		Select act=new Select (ele1);
		act.selectByVisibleText(" Mr");
		Faker clss= new Faker();
		String a=clss.name().firstName();
		String b=	clss.name().fullName();	
		String c=clss.address().fullAddress();
		 String d= clss.numerify("6#########");
		driver.findElement(By.xpath("(//input[@class='form-control'])[3]")).sendKeys(a);
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@class='form-control'])[5]")).sendKeys(b);
		driver.findElement(By.xpath("(//input[@name='gender'])[1]")).click();
		driver.findElement(By.xpath("(//input[@name='marital_status'])[2]")).click();
		driver.findElement(By.xpath("(//input[@type='text'])[5]")).sendKeys(d);
		driver.findElement(By.xpath("(//input[@type='text'])[7]")).sendKeys("jani@gmail.com");
		driver.findElement(By.xpath("//input[@id='date_of_birth']")).sendKeys("29-03-2000");
		driver.findElement(By.xpath("(//input[@type='text'])[10]")).sendKeys("470968036950");
		driver.findElement(By.xpath("(//input[@type='text'])[11]")).sendKeys("BUXPK9973G");
		WebElement ele2=driver.findElement(By.xpath("//button[@data-next-tab='step-contact-tab']"));
		Actions ac=new Actions(driver);
		ac.moveToElement(ele2).click().build().perform();
		driver.findElement(By.xpath("(//input[@autocomplete='off'])[2]")).sendKeys("a");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@role='option'])[2]")).click();
		driver.findElement(By.xpath("(//textarea[@class='form-control'])[1]")).sendKeys(c);
		WebElement ele3=driver.findElement(By.xpath("//button[@data-next-tab='step-address-tab']"));
		Actions on= new Actions(driver);
		on.moveToElement(ele3).click().build().perform();
		WebElement ele4=driver.findElement(By.xpath("//button[@data-next-tab='step-guardian-tab']"));
		Actions no=new Actions(driver);
		no.moveToElement(ele4).click().build().perform();
		WebElement ele5=	driver.findElement(By.xpath("//button[@data-next-tab='step-professional-tab']"));
		Actions of= new Actions(driver);
		of.moveToElement(ele5).click().build().perform();
		driver.findElement(By.xpath("(//span[@class='select2-selection__rendered'])[1]")).click();
		driver.findElement(By.xpath("(//li[@role='option'])[2]")).click();
		WebElement ele6=driver.findElement(By.xpath("//select[@class='form-select designation']"));
		Select obj1= new Select(ele6);
		obj1.selectByIndex(1);
		driver.findElement(By.xpath("(//span[@class='select2-selection__rendered'])[2]")).click();
		driver.findElement(By.xpath("(//li[@role='option'])[2]")).click();
		driver.findElement(By.xpath("(//input[@class='form-control'])[30]")).sendKeys("29-03-2025");
		WebElement ele7=driver.findElement(By.xpath("(//select[@class='form-select'])[5]"));
		Select act1= new Select(ele7);
		act1.selectByIndex(2);
		WebElement ele8=	driver.findElement(By.xpath("//button[@data-next-tab='step-salary-account-tab']"));
		Actions acc=new Actions(driver);
		acc.moveToElement(ele8).click().build().perform();
		driver.findElement(By.xpath("(//input[@class=\"form-control\"])[35]")).sendKeys("30000");
		WebElement ele9=	driver.findElement(By.xpath("//button[@id='submit-btn']"));
		Actions s=new Actions(driver);
		s.moveToElement(ele9).click().build().perform();
		Thread.sleep(2000);
		TakesScreenshot k=(TakesScreenshot)driver;
		File file=k.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file,new File("C:\\Users\\DELL\\eclipse-workspace\\Ztask\\rvm.png"));

		}

	}

}