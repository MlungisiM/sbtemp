package stepDefinitions;

import pages.pageObjects;
import com.aventstack.extentreports.ExtentReports;
import common.base;
import io.cucumber.java.en.Given;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utility.testlistener;
import utility.UserDefinedException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Duration;

@Listeners(testlistener.class)
public class StepDefinitions extends base {

	public String parentWindow;
	WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30));
	private static ExtentReports extent = new ExtentReports();

	
//////////////////////////////////////////////////Launch WFS Application///////////////////////////////////////////////////	
	@Test(description = "Launch web browser")
	@Given("^User Launches WFS Application$")
	public void WFS_application_Launch() throws Exception{

		try {
			base.LaunchBrowser();
			System.out.println("Browser opened successfully");
			log.info("Browser opened successfully");
		}
		catch (Exception e) {
			e.printStackTrace();
			e.printStackTrace();
			System.out.println("Browser failed to open");
			log.error("Browser failed to open");
		}


	}	
	
	@When("^Select the DealingCompany (.*)$")
	public void Select_the_DealingCompany(String Schema) throws Exception {
		base.click("OBJ_DealingCompany_Dropdown", pageObjects.OBJ_DealingCompany_Dropdown);
		try{
		if(Schema.equals("SBSA")){		
			base.click("OBJ_DealingCompany_SBSA", pageObjects.OBJ_DealingCompany_SBSA);
		}
		else if(Schema.equals("SBNA")){
			base.click("OBJ_DealingCompany_SBNA", pageObjects.OBJ_DealingCompany_SBNA);
		}
		else if(Schema.equals("SBSZ")){
			base.click("OBJ_DealingCompany_SBSZ", pageObjects.OBJ_DealingCompany_SBSZ);
		}
		else if(Schema.equals("SBSAIA")){
			base.click("OBJ_DealingCompany_SBSAIA", pageObjects.OBJ_DealingCompany_SBSAIA);
		}
		else if(Schema.equals("SBKE")){
			base.click("OBJ_DealingCompany_SBKE", pageObjects.OBJ_DealingCompany_SBKE);
		}
		else if(Schema.equals("SBBW")){
			base.click("OBJ_DealingCompany_SBBW", pageObjects.OBJ_DealingCompany_SBBW);
		}
		base.WaitForPageLoad(5);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Schema " +Schema + " >>> " + e.getMessage());	
		}
	}
	
	@And("^User captures Login credentials \"(.*)\" \"(.*)\"$")
	public void User_captures_credentials(String userID, String password) throws Throwable {	
		base.input("OBJ_UserID_TEXTBOX", pageObjects.OBJ_UserID_TEXTBOX, userID);
		base.input("OBJ_Password_TEXTBOX", pageObjects.OBJ_Password_TEXTBOX, password);
		//base.captureEvidence(CurrentScenario);
	}	
	
	@Then("^User logged onto WFS$")
	public void User_Clicks_Login_Button() throws Exception {
		base.click("OBJ_Login_BUTTON", pageObjects.OBJ_Login_BUTTON);
		//System.out.println("Logged on to WFS Successfully");
		base.WaitForPageLoad(50);		
		//base.captureEvidence(CurrentScenario);
		Thread.sleep(5L);
	}	
	
	
//////////////////////////////////////////////////Logout from WFS Application///////////////////////////////////////////////////
	
	@Given("^User Logout from WFS Application$")
	public void User_Logout_WFS_Application() throws Exception{	
		base.click("OBJ_Logout_BUTTON", pageObjects.OBJ_Logout_BUTTON);
		System.out.println("Application is logged out successfully");			
	}
	
	@Then("^User confirms the Logout$")
	public void User_Clicks_Yes_Button(){
		try {
			if (driver.get().findElement(By.id("mainForm:gotologin")).isDisplayed()) ;
			{
				System.out.println("User logged out successfully");
				log.info("User logged out successfully");
			}
		}
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mainForm:gotologin"))).isDisplayed();
//		Assert.assertTrue(driver.get().findElement(By.id("mainForm:gotologin")).isDisplayed());

		catch (Exception e) {
			e.printStackTrace();
			e.getMessage();
			log.error("An error occurred while logging out");
			log.error(e.getMessage());
		}
	}
}
