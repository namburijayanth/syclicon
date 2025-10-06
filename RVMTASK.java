package Task;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class RVMTASK {

	@Test
	public void login() throws InterruptedException, EncryptedDocumentException, IOException {

		WebDriver driver= new ChromeDriver();
		driver.get("http://49.207.10.149:8882/master-sign-in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("peramsons@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Welcome@123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		//		driver.findElement(By.xpath("(//a[@class='nav-link menu-link  '])[1]")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		for(int i=0;i<2 ;i++) {
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@class='nav-link menu-link  '])[1]"))).click();
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h4[text()='New Registration']"))).click();
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[text()='🚶 Walk-in'])[1]"))).click();
			Faker jay=new Faker();
			WebElement ele= driver.findElement(By.xpath("//select[@class='form-select salutation_title']"));
			Select act=new Select(ele);
			act.selectByIndex(3);
			String firstname=jay.name().firstName();
			String lastname=jay.name().lastName();
			Date dob = (Date) jay.date().birthday(18, 60); 
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			String dateofbirth = formatter.format(dob);
			String address=jay.address().fullAddress();
			System.out.println("User "  + firstname  + lastname);
			System.out.println("DOB: " + dateofbirth);
			System.out.println("Address: " + address);
			
			driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys(firstname);
			driver.findElement(By.xpath("(//input[@type='text'])[4]")).sendKeys(lastname);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@type='date']")).sendKeys(dateofbirth );
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//input[@class='form-check-input'])[3]")).click();
			WebElement ele1=driver.findElement(By.xpath("(//button[@type='button'])[17]"));
			Actions se=new Actions(driver);
			se.moveToElement(ele1). click().build().perform();


			File file=new File("./Excelsheet.xlsx");
			FileInputStream obj=new FileInputStream(file);
			Workbook oj= WorkbookFactory.create(obj);
			Sheet sheet = oj.getSheetAt(0);
			DataFormatter jaya = new DataFormatter();
			String value = jaya.formatCellValue(sheet.getRow(3).getCell(1));
			WebElement str=	driver.findElement(By.xpath("(//input[@type='text'])[14]"));
			str.sendKeys(value);
			Thread.sleep(1000); 
			str.sendKeys(Keys.ARROW_DOWN);
			str.sendKeys(Keys.ENTER);
			
			driver.findElement(By.xpath("(//textarea[@class='form-control'])[1]")).sendKeys(address);
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			WebElement ele2=	driver.findElement(By.xpath("//a[text()='Skip Verification ?']"));
			Actions set=new Actions(driver);
			set.moveToElement(ele2). click().build().perform();
			Thread.sleep(2000);
			String registerTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
			System.out.println(" User " + i + " registered at: " + registerTime);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@placeholder='Select Specialty']")).sendKeys("ca");
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//div[@role='option'])[3]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@placeholder='Select Team']")).click();
			driver.findElement(By.xpath("//div[text()='TEAM-A']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@id='tomselect-5-ts-control']")).click();
			driver.findElement(By.xpath("(//div[@aria-selected='true'])[5]")).click();
			driver.findElement(By.xpath("(//select[@class='form-select'])[3]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//option[text()='Consultancy']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//input[@value='yes'])[1]")).click();
			driver.findElement(By.xpath("//input[@id='cash']")).click();
			WebElement ele5=driver.findElement(By.xpath("(//button[@type='submit'])[2]"));
			Actions ok=new Actions(driver);
			ok.moveToElement(ele5).click().build().perform();
			
			
			
			  
		}
	}


}
