package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Payrollpage {
	public WebDriver driver;
	 
    public  Payrollpage(WebDriver driver)
    {
     this.driver=driver;
   	 PageFactory.initElements(driver, this);	
    }
    @FindBy(xpath = "//input[@placeholder='Enter your username']")
    WebElement userName;
    
    @FindBy(xpath = "//input[@placeholder='Enter your password']")
    WebElement Password;
    
    @FindBy(xpath = "//button[text()='Login']")
    WebElement LoginButton;
    @FindBy(xpath = "//span[text()='Salary Structure']")
    WebElement ClickPayrollSal;
    
    @FindBy(xpath = "//span[text()='Yes']")
    WebElement ClickYesOrNo;
    
    @FindBy(xpath = "//button[@type=\"submit\"]")
    WebElement UpdateButton;
    public void updateB()
    {
    	UpdateButton.click();	
    }
    
    public void ClickYes()
    {
    	ClickYesOrNo.click();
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
    public void ClicksalrayPay()
    {
    	ClickPayrollSal.click();;	
    }
    
    @FindBy(xpath = "//select[@formcontrolname='employeeId']")
    WebElement EmployeeDropDown;
    @FindBy(xpath = "//button[text()=' Fetch By Employee ID ']")
    WebElement FetchByID;
    
    
    @FindBy(xpath = "//input[@placeholder='Enter basic salary']")
    WebElement BasicSalary;
    
  
    
    @FindBy(xpath = "//input[@placeholder='Enter HRA']")
    WebElement HRA;
    
    
    
    @FindBy(xpath = "//input[@placeholder='Enter special allowance']")
    WebElement SpecialAnnouces;
    
    @FindBy(xpath = "//input[@placeholder='Enter bonus']")
    WebElement Bonus;
    
    @FindBy(xpath = "//input[@placeholder='Enter PF deduction']")
    WebElement PFDeducation;
    
    @FindBy(xpath = "//input[@placeholder='Enter tax deduction']")
    WebElement TaxDeducation;
    
    
    @FindBy(xpath = "//label[contains(normalize-space(.),'Effective From')]/following::input[1]")
    WebElement EffectiveFrom;
    
    @FindBy(xpath = "//input[@formcontrolname='effectiveTo']")
    WebElement EffectiveTO;
    
    @FindBy(xpath = "//button[text()=' Assign Salary Structure ']")
    WebElement Button;
    
    
    public void EmployeeSelect(String Employee)
    {
       Select sortselect=new Select(EmployeeDropDown);
  	   sortselect.selectByVisibleText(Employee);
    }
    public void clickOnFetchButton()
    {
    	FetchByID.click();	
    }
    public void EnterBasicSal(String sal)
    {
    	BasicSalary.sendKeys(sal);
    }
    public void EnterHRA(String HRAA)
    {
    	HRA.sendKeys(HRAA);
    }
    public void SpecialAnno(String SpeCailAnn)
    {
    	SpecialAnnouces.sendKeys(SpeCailAnn);
    }
    public void Bonues (String Bonuss)
    {
    	Bonus.sendKeys(Bonuss);
    	
    }
     
    public void PFDeducation (String PFD)
    {
    	PFDeducation.sendKeys(PFD);
    	
    }
    public void TAXD (String TAX)
    {
    	TaxDeducation.sendKeys(TAX);
    	
    }
    public void  EffectiveFrom(String EffectoFrom)
    {
    	EffectiveFrom.sendKeys(EffectoFrom);
    	
    }
    public void  EffectiTO(String EffectiveTOO)
    {
    	EffectiveTO.sendKeys(EffectiveTOO);
    	
    }
    public void ClickButton()
    {
    	Button.click();
    }
}
