package Script;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


import Base.ProjectLevelSetup;
import POM.BenifitsPage;
import utilities.Report;
@Listeners(Report.class)
public class BenifiteTest extends ProjectLevelSetup {
  
	@Test(priority = 0)
	public void CheckBenifit() throws InterruptedException
	{
		driver.get("http://54.172.43.105:4200/login");
		BenifitsPage Ben=new BenifitsPage(driver);
		Ben.userName("admin");
		Ben.pass("Admin@123");
		Ben.Login();
	WebElement element=driver.findElement(By.xpath("//span[text()='Benefits']"));
	Actions actions =new Actions(driver);
	
	actions.moveToElement(element).perform();
		Ben.Benifit();
	    Ben.EnterBenifitName("sddd");
		Thread.sleep(3000);
		Ben.EnterDescri("NAAA");
		Thread.sleep(3000);
		Ben.SelectDrop("MONETARY");
		Thread.sleep(3000);
		Ben.CheckBoxClick();
		Thread.sleep(3000);
		Ben.CreateButtonClick();
	String Actual=	driver.findElement(By.xpath("//tr[@class=\"ng-star-inserted\"]")).getText();
    String Expected="sddd NAAA MONETARY Yes Edit Delete";
	assertEquals(Actual,Expected );
	}
//	@AfterMethod
//	public void AfterMethod()
//	{
//		driver.quit();
//	}
}
