package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CompliancePage {
	public WebDriver driver;
	 
    public  CompliancePage(WebDriver driver)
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
    
    @FindBy(xpath = "//span[text()='Compliance']")
    WebElement Complicancebutton;
    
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
    public void Compl()
    {
    	Complicancebutton.click();;	
    }
    
    @FindBy(xpath = "//input[@placeholder='Enter compliance name']")
    WebElement CompliaceName;
    
    @FindBy(xpath = "//textarea[@placeholder='Enter compliance description']")
    WebElement Description;
    
    @FindBy(xpath = "//select[@formcontrolname='type']")
    WebElement selectTypeClick;
    
   @FindBy(xpath = "//select[@formcontrolname='frequency']")
   WebElement Frequency;
   
   @FindBy(xpath = "//input[@formcontrolname='dueDate']")
   
   WebElement CalanderClick;
   
   
   @FindBy(xpath = "//input[@placeholder='Enter penalty amount']")
   WebElement Penlty;
   
   @FindBy(xpath = "//button[text()=' Create ']")
   WebElement CreateComliance;
   @FindBy(xpath = "//span[text()='Yes']")
   WebElement ClickopUp;
   
   public void EnterComplianceName(String Name)
   {
	   CompliaceName.sendKeys(Name);
   }
   public void EnterDiscription(String Descrip)
   {
	   Description.sendKeys(Descrip);
   }
   
   public void SelectDropdown(String Enterval)
   {
	   selectTypeClick.click();
	   Select sort=new Select(selectTypeClick);
	   sort.selectByVisibleText(Enterval);
   }
   
   public void selectFre(String Freq)
   {
	   Frequency.click();
	   Select sort1=new Select(Frequency);
	   sort1.selectByVisibleText(Freq);
   }
   
   public void datePeeker(String Date)
   {
	   CalanderClick.sendKeys(Date);  
   }
   
   public void EnterPenalty(String PenaltyAmount)
   {
	   Penlty.sendKeys(PenaltyAmount);
   }
  
   public void ClickOnCreateButton()
   {
	   CreateComliance.click();
   }
   
   public void ClickOnPOPup()
   {
	   ClickopUp.click();
   }
}
