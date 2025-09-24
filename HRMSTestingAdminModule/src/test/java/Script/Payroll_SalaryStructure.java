package Script;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.Payrollpage;
import utilities.Report;
@Listeners(Report.class)
public class Payroll_SalaryStructure extends ProjectLevelSetup{

	  Payrollpage Pay;
  @Test(priority = 1,enabled = true)
  public void SelectEmployeeInSalaryStructureAndFetch() throws InterruptedException
  {
	  
	  Pay=new Payrollpage(driver);
	  driver.get("http://54.172.43.105:4200/login");// Update Salary Structure 
	   Pay.userName("admin");
	   Pay.pass("Admin@123");
	   Pay.Login();
	   WebElement element=driver.findElement(By.xpath("//span[text()='Payroll']"));
	 		Actions actions =new Actions(driver);
	 		actions.moveToElement(element).perform();
	 		 Pay.ClicksalrayPay();
	  Thread.sleep(2000);
	  Pay.EmployeeSelect("shubhangi patil (patilshubhangi1416@gmail.com)");
	  Pay.clickOnFetchButton();
	String Actual=  driver.findElement(By.xpath("//button[text()=' Update Salary Structure ']")).getText();
	String Expected="Update Salary Structure";
	Assert.assertEquals(Actual, Expected);
  }
  @Test(priority = 2,enabled =true)
  public void UpdateDeatilsOfEmployee() throws InterruptedException
  {
	   Pay=new Payrollpage(driver);
	   driver.get("http://54.172.43.105:4200/login");
	   Pay.userName("admin");
	   Pay.pass("Admin@123");
	   Pay.Login();
	   
	   WebElement element=driver.findElement(By.xpath("//span[text()='Payroll']"));
		Actions actions =new Actions(driver);
		actions.moveToElement(element).perform();
	   Pay.ClicksalrayPay();
	   
	   Pay.EmployeeSelect("  pranita nikhade (pranitatesting@gmail.com)  ");
	   Pay.clickOnFetchButton();
	  Pay.EnterBasicSal("1");
	  Thread.sleep(2000);
	  Pay.EnterHRA("1");
	  Pay.SpecialAnno("21");
	  Pay.Bonues("2");
	  Thread.sleep(2000);
	  Pay.PFDeducation("3");
	  Thread.sleep(2000);
	  Pay.TAXD("3");
	  Thread.sleep(2000);
//	  Pay.EffectiveFrom("02022024");
	  Thread.sleep(2000);
//	  Pay.EffectiTO("02022025");
//	  Pay.ClickButton();
	  Pay.updateB();
	  Pay.ClickYes();
	  
	String Actual=  driver.getCurrentUrl();
	String Expected="http://54.172.43.105:4200/salary-structure";
	Assert.assertEquals(Actual, Expected);
  }
  
//  @AfterMethod
//  public void SetUp()
//  {
//	  driver.quit();
//  }
	
}
