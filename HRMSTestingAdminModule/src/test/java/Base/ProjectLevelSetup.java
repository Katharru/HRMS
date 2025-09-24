package Base;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.junit.AfterClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

public class ProjectLevelSetup {
	public WebDriver driver;
	@BeforeClass
	public void MethodSetup()
	{
    driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	 public String captureScreenshot(String testName) {
	        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(0));
	        String path = System.getProperty("user.dir")+"/screenshots"+ testName +".png";

	        try {
	            File folder = new File("(\"user.dir\")+\"/screenshots\"+ testName +\".png\"");
	            if (!folder.exists()) {
	                folder.mkdirs();
	            }

	            TakesScreenshot ts = (TakesScreenshot) driver;
	            File src = ts.getScreenshotAs(OutputType.FILE);
	            File dest = new File(path);
	            FileUtils.copyFile(src, dest);

	            System.out.println("✅ Screenshot saved at: " + path);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return path;
	    }
	@AfterClass()
	public void AfterMethodsetup()
	{
		driver.quit();
	}
	
}
