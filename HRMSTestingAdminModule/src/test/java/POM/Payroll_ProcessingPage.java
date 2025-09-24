package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Payroll_ProcessingPage {

	
	public WebDriver driver;
	 
    public Payroll_ProcessingPage (WebDriver driver)
    {
     this.driver=driver;
   	 PageFactory.initElements(driver, this);	
    }
    
    @FindBy(xpath = "//select[@formcontrolname='employeeId']")
    WebElement selectEMp;
    
    @FindBy(xpath = "//select[@formcontrolname='month']")
    WebElement Selectmonth;
    
    @FindBy(xpath = "//select[@formcontrolname='year']")
    WebElement selectYear;
    @FindBy(xpath = "//input[@placeholder='Enter your username']")
    WebElement userName;
    
    @FindBy(xpath = "//input[@placeholder='Enter your password']")
    WebElement Password;
    
    @FindBy(xpath = "//button[text()='Login']")
    WebElement LoginButton;
    
    @FindBy(xpath = "//span[text()='Payroll Processing']")
    WebElement ClickSalaryProcessing;
    
    public void ClickSalaryProcessingg()
    {
    	ClickSalaryProcessing.click();
    }
    public void userName(String UserName)
    {
    	userName.sendKeys(UserName);	
    }
    public void pass(String Pass)
    {
    	Password.sendKeys(Pass);	
    }
    public void Login()
    {
    	LoginButton.click();;	
    }
    
    @FindBy(xpath = "//button[text()=' Generate Payroll ']")
    WebElement ClickGeneratesal;
    
    public void Genrate()
    {
    	ClickGeneratesal.click();	
    }
    @FindBy(xpath = "//button[text()=' View Payroll ']")
    WebElement ViewPayroll;
    
    public void View()
    {
    	ViewPayroll.click();
    }
    
   public void SelectEmppp(String Empp)
   {
	   selectEMp.click();
  	 Select sort=new Select(selectEMp);
	   sort.selectByVisibleText(Empp);
   }
   public void SelectMonthh(String month)
   {
	   Selectmonth.click();
  	 Select sort=new Select(Selectmonth);
	   sort.selectByVisibleText(month);
   }
   public void selectYear(String year)
   {
	   selectYear.click();
  	 Select sort=new Select(selectYear);
	   sort.selectByVisibleText(year);
   }
    
    
    
}
