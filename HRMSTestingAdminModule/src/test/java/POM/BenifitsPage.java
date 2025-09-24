package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class BenifitsPage {
	public WebDriver driver;
	 
    public  BenifitsPage(WebDriver driver)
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
    
    @FindBy(xpath = "//span[text()='Benefit Types']")
    WebElement BenifitType;
    
    @FindBy(xpath = "//span[text()='Benefits']")
    WebElement ClickBenifit;
    
    
    
    @FindBy(xpath = "//input[@formcontrolname='name']")
    WebElement BenifiteName;
    
    @FindBy(xpath = "//textarea[@formcontrolname='description']")
    WebElement Description;
    
    @FindBy(xpath = "//select[@id='type']")
    WebElement selectTypeClick;
    
    @FindBy(xpath = "//input[@id='isTaxable']")
    WebElement CheckBox;
    
    @FindBy(xpath = "//button[@type=\"submit\"]")
    WebElement CreateButton;
    
    
    public void EnterBenifitName(String Benifit)
    {
    	BenifiteName.sendKeys(Benifit);
    	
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
    public void BenifitClickk()
    {
    	ClickBenifit.click();	
    }
    public void Benifit()
    {
    	BenifitType.click();	
    }
    public void EnterDescri(String Des)
    {
    	Description.sendKeys(Des);
    }
    public void SelectDrop(String BenifitType)
    {
    	selectTypeClick.click();
    	 Select sort=new Select(selectTypeClick);
  	   sort.selectByVisibleText(BenifitType);
    }
    public void CheckBoxClick()
    {
    	CheckBox.click();	
    }
    public void CreateButtonClick()
    {
    	CreateButton.click();
    }
    
}
