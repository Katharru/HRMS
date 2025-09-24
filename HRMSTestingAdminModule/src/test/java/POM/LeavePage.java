package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class LeavePage {
	public WebDriver driver;
	 
    public  LeavePage(WebDriver driver)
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
    
    @FindBy(xpath = "//span[text()='Leave Types']")
    WebElement ClickLeaveType;
    
    @FindBy(xpath = "//input[@id=\"leaveTypeId\"]")
    WebElement LeaveId;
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
    public void ClickLeave()
    {
    	ClickLeaveType.click();;	
    }
    public void LeaveID(String ID)
    {
    	LeaveId.sendKeys(ID);
    }
    
    @FindBy(xpath = "//input[@id='maxDays']")
    WebElement MaxDayy;
    @FindBy(xpath = "//select[@id='leaveTypeName']")
    WebElement SelectLeaveType;
    
    @FindBy(xpath = "//textarea[@formcontrolname='description']")
    WebElement Description;
    
    public void MaximumDay(String Max)
    {
    	MaxDayy.sendKeys(Max);
    }
    public void selectLeaveTypee( String LeaveType)
    {
    	SelectLeaveType.click();
   	 Select sort=new Select(SelectLeaveType);
 	   sort.selectByVisibleText(LeaveType);
    }
    public void Dis(String DIS)
    {
    	Description.sendKeys(DIS);
    	
    }
    @FindBy(xpath = "//input[@formcontrolname='approvalFlow']")
    WebElement ApproveFlow;
    
    public void ap(String Approve)
    {
    	Description.sendKeys(Approve);
    	
    }  
    @FindBy(xpath = "//button[text()='💾 Save Leave Type']")
    WebElement SaveButton;
    
    public void Save()
    {
    	SaveButton.click();
    	
    }
    @FindBy(xpath = "//span[text()='Yes']")
    WebElement Pop;
    
    public void Popp()
    {
    	Pop.click();
    }
    @FindBy(xpath = "//button[text()='🔍 Fetch by ID']")
    WebElement FetchID;
    public void Fetch()
    {
    	FetchID.click();
    }
    @FindBy(xpath="//button[text()='🗑️ Delete by ID']")
    WebElement Deleteb;
    
    public void Delet()
    {
    	Deleteb.click();
    }
}
