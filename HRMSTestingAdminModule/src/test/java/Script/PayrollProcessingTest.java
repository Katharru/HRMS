package Script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.Payroll_ProcessingPage;
import POM.Payrollpage;
import utilities.Report;
@Listeners(Report.class)
public class PayrollProcessingTest extends ProjectLevelSetup {

	@Test(priority = 1)
	public void PayrollProcessing()
	{
		
		
		Payroll_ProcessingPage p=new Payroll_ProcessingPage(driver);
	
		   driver.get("http://54.172.43.105:4200/login");
		   p.userName("admin");
		   p.pass("Admin@123");
		   p.Login();
		   
		   WebElement element=driver.findElement(By.xpath("//span[text()='Payroll']"));
			Actions actions =new Actions(driver);
			actions.moveToElement(element).perform();
		p.ClickSalaryProcessingg();
		p.SelectEmppp(" shubhangi patil (EMP001) ");
		p.SelectMonthh("Sep");
		p.selectYear("2025");
		p.Genrate();
//	String Actual=	driver.findElement(By.xpath("//h4[text()='Payroll Details:']")).getText();
//	String Expected="Payroll Details:";
//	Assert.assertEquals(Actual, Expected);
		String Actual=driver.getCurrentUrl();
		String Expected="http://54.172.43.105:4200/payroll";
		
		Assert.assertEquals(Actual, Expected);
		
		
	}
	
	@Test(priority = 2,enabled = true)
	public void ViewPayroll()
	{
		Payroll_ProcessingPage p=new Payroll_ProcessingPage(driver);
		
		   driver.get("http://54.172.43.105:4200/login");
		   p.userName("admin");
		   p.pass("Admin@123");
		   p.Login();
		   
		   WebElement element=driver.findElement(By.xpath("//span[text()='Payroll']"));
			Actions actions =new Actions(driver);
			actions.moveToElement(element).perform();
		p.ClickSalaryProcessingg();
		p.SelectEmppp("pranita nikhade (EMP0123)");
		p.SelectMonthh("Jun");
		p.selectYear("2025");
		p.View();
		String Actual=	driver.findElement(By.xpath("//h4[text()='Payroll Details:']")).getText();
		String Expected="Payroll Details:";
		Assert.assertEquals(Actual, Expected);
	}
}
