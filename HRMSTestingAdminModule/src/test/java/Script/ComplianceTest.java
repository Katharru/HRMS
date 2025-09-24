package Script;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.CompliancePage;
import utilities.Report;
@Listeners(Report.class)
public class ComplianceTest extends ProjectLevelSetup {


	@Test(priority = 1)
	public void CheckCompliance() throws InterruptedException
	{
		CompliancePage Com=new CompliancePage(driver);
		driver.get("http://54.172.43.105:4200/login");
		Com.userName("admin");
		Com.pass("Admin@123");
		Com.Login();
		Com.Compl();
		Com.EnterComplianceName("Rushii");
		Thread.sleep(3000);
		Com.EnterDiscription("Hi");
		Thread.sleep(3000);
		Com.SelectDropdown("STATUTORY");
		Thread.sleep(3000);
		Com.selectFre("MONTHLY");
		Thread.sleep(2000);
	    Com.datePeeker("19092025");
	    Thread.sleep(2000);
		Com.EnterPenalty("5000");
		Thread.sleep(2000);
		Com.ClickOnCreateButton();
		Thread.sleep(2000);
		Com.ClickOnPOPup();
		
	String Actual=	driver.findElement(By.xpath("//td[text()='Rushi']")).getText();
	String Expected="Rushi";
	
	Assert.assertEquals(Actual, Expected);
	}
	
}
