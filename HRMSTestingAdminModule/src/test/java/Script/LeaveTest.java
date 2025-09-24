package Script;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.CompliancePage;
import POM.LeavePage;
import utilities.Report;
@Listeners(Report.class)
public class LeaveTest extends ProjectLevelSetup{

	@Test(priority = 1)
	public void AddLeave() throws InterruptedException
	{
		LeavePage Com=new LeavePage(driver);
		driver.get("http://54.172.43.105:4200/login");
		Com.userName("admin");
		Thread.sleep(2000);
		Com.pass("Admin@123");
		Thread.sleep(2000);
		Com.Login();
		
		WebElement element=driver.findElement(By.xpath("//span[text()='Leave']"));
		Actions actions =new Actions(driver);
		actions.moveToElement(element).perform();
		Thread.sleep(2000);
		Com.ClickLeave();
		Thread.sleep(2000);
		Com.MaximumDay("2");
		Thread.sleep(2000);
		Com.selectLeaveTypee("CASUAL LEAVE");
		Thread.sleep(2000);
		Com.Dis("NA");
		Thread.sleep(2000);
		Com.ap("NA");
		Thread.sleep(2000);
		Com.Save();
		Thread.sleep(2000);
		Com.Popp();
		
	String Actual=	driver.findElement(By.xpath("//div[contains(@class,'p-toast-detail')]")).getText();
	System.out.println(Actual);
	String Expected="Leave type added successfully";
	
	Assert.assertEquals(Actual, Expected);
		
	
}
	@Test(priority = 2,enabled = true)
	public void CheckLeaveBYID() throws InterruptedException
	{
		LeavePage Com=new LeavePage(driver);
		driver.get("http://54.172.43.105:4200/login");
		Com.userName("admin");
		Thread.sleep(2000);
		Com.pass("Admin@123");
		Thread.sleep(2000);
		Com.Login();
		
		WebElement element=driver.findElement(By.xpath("//span[text()='Leave']"));
		Actions actions =new Actions(driver);
		actions.moveToElement(element).perform();
		
		Com.ClickLeave();
		Com.LeaveID("46");
		Thread.sleep(2000);
		Com.Fetch();
		
		
	}
	@Test(priority = 3,enabled = true)
	public void DeleteLeave() throws InterruptedException
	{
		LeavePage Com=new LeavePage(driver);
		driver.get("http://54.172.43.105:4200/login");
		Com.userName("admin");
		Com.pass("Admin@123");
		Thread.sleep(2000);
		Com.Login();
		Thread.sleep(2000);
		
		WebElement element=driver.findElement(By.xpath("//span[text()='Leave']"));
		Actions actions =new Actions(driver);
		actions.moveToElement(element).perform();
		Thread.sleep(2000);
		Com.ClickLeave();
		Com.LeaveID("46");
		Com.Delet();
//	String Actual=	driver.findElement(By.xpath("//div[@data-pc-section='detail']")).getText();
//	System.out.println(Actual);
//    String Expected="Leave type deleted successfully";
//   Assert.assertEquals(Actual, Expected);
		
		String Actual=driver.getCurrentUrl();
        String Expected="http://54.172.43.105:4200/leavetype";
        Assert.assertEquals(Actual, Expected);
	}
	
	
	}
