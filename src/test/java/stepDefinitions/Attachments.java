package stepDefinitions;

import java.time.Duration;

import common.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.testlistener;
//import com.thoughtworks.selenium.webdriven.commands.KeyEvent;


//import cucumber.deps.com.thoughtworks.xstream.io.path.Path;
@Listeners(testlistener.class)
public class Attachments extends base{

	///////////////////////////////////////////////////Attaching of same name documents on a loan///////////////////////////////////////////////////
	@Then("^Enter VINNumber(.*)$")
	public void enter_VINNumber(String VINNumber) throws Throwable {
		WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30));
		WebElement globalSearchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mainForm:globalSearchInput")));
		globalSearchInput.sendKeys("CIVICH123SBSA1117");
		globalSearchInput.sendKeys(Keys.ENTER);

	}
	@Then("^Clicks StockHeader$")
	public void clicks_StockHeader() throws Throwable {
	driver.get().findElement(By.className("stockHeader")).click();
		
	}
	
	@Then("^User Clicks View$")
	public void user_Clicks_View() throws Throwable {
	base.click("OBJ_viewAgreement_Button", WFSObjectsDefinition.OBJ_viewAgreement_Button);
	}
	
	@And("^User Clicks Add Note$")
	public void user_clicks_Add_Note() throws Throwable
	{
		driver.get().findElement(By.name("mainForm:agreementViewloanNotesaddButton")).click();
		
	}
	
	@Then("^User Add File$")
	public void user_Add_File() throws Throwable {
	
		{
			//driver.findElement(By.xpath("//input[@id='mainForm:agreementViewloanNotesnotes:0:agreementViewnotesFileUpload:loanNotesnoteFileUpload_trigger']")).click();
			WebElement element = driver.get().findElement(By.xpath("//input[@id='mainForm:agreementViewloanNotesnotes:0:agreementViewnotesFileUpload:loanNotesnoteFileUpload_trigger']"));
			element.sendKeys("C:\\Users\\a159225\\OneDrive - Standard Bank\\Pictures\\Pictures\\WSFTestDOC1.webp");
			//C:\\POC\\Testing Documents\\TestDoc1WFS.doc
		}
			//WebDriver driver = new ChromeDriver();			
	    //driver.get("mainForm:agreementViewloanNotesnotes:0:agreementViewnotesFileUpload:loanNotesnoteFileUpload_trigger");
		//driver.findElement(By.id("uploadhere")).click();
	   // driver.switchTo()
        //.activeElement();
	   //driver.findElement(By.id("DialogueBox")).click();
			 //driver.switchTo().activeElemen
	  // .sendKeys("C:\\POC\\Testing Documents\\TestDoc1WFS.doc");
		
			    
	   //StringSelection ss = new StringSelection("C:\\POC\\Testing Documents\\TestDoc1WFS.doc");
	  // Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
	   //driver.switchTo()
	   //.activeElement()
	   //.sendKeys(
	    // "/C:\\POC\\Testing Documents\\TestDoc1WFS.doc");
	   //driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
	  // driver.findElement(By.id("convertButton"));}

    }
	 
	 
	
	@Then("^User Clicks save$")
	public void user_Clicks_save() throws Throwable {
		driver.get().findElement(By.id("mainForm:agreementViewloanNotesnotes:0:loanNotessaveButton")).click();
	}
}
	
	
	
	




	

	
	
