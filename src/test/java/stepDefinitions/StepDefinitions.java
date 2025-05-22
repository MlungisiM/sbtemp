package stepDefinitions;

import common.base;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.DriverFactory;
import utility.GlobalVariable;
import utility.UserDefinedException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.testlistener;

import java.sql.DriverManager;
import java.time.Duration;

@Listeners(testlistener.class)
public class StepDefinitions extends base {
	public String parentWindow;

	//////////////////////////////////////////////////Launch WFS Application///////////////////////////////////////////////////
	
	@Given("^User Launches WFS Application$")
	public void WFS_application_Launch() throws Exception{
		try {
			LaunchBrowser();
			System.out.println("Browser launched successfully");
			log.info("browser launched successfully");
		}
		catch (Exception e) {
			e.printStackTrace();
			e.getMessage();
			System.out.println("Browser could not launch");
			log.info("Browser could not launch");
		}
	     //StepDefinitions.navigateTo(GlobalVariable.AUT_URL);
	     ////base.captureEvidence(BaseStepDefs.CurrentScenario);
	}	
	
	@When("^Select the DealingCompany (.*)$")
	public void Select_the_DealingCompany(String Schema) throws Exception {
		base.click("OBJ_DealingCompany_Dropdown", WFSObjectsDefinition.OBJ_DealingCompany_Dropdown);
		try{
		if(Schema.equals("SBSA")){		
			base.click("OBJ_DealingCompany_SBSA", WFSObjectsDefinition.OBJ_DealingCompany_SBSA);
		}
		else if(Schema.equals("SBNA")){
			base.click("OBJ_DealingCompany_SBNA", WFSObjectsDefinition.OBJ_DealingCompany_SBNA);
		}
		else if(Schema.equals("SBSZ")){
			base.click("OBJ_DealingCompany_SBSZ", WFSObjectsDefinition.OBJ_DealingCompany_SBSZ);
		}
		else if(Schema.equals("SBSAIA")){
			base.click("OBJ_DealingCompany_SBSAIA", WFSObjectsDefinition.OBJ_DealingCompany_SBSAIA);
		}
		else if(Schema.equals("SBKE")){
			base.click("OBJ_DealingCompany_SBKE", WFSObjectsDefinition.OBJ_DealingCompany_SBKE);
		}
		else if(Schema.equals("SBBW")){
			base.click("OBJ_DealingCompany_SBBW", WFSObjectsDefinition.OBJ_DealingCompany_SBBW);
		}
		base.WaitForPageLoad(5);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Schema " +Schema + " >>> " + e.getMessage());	
		}
	}
	
	@And("^User captures Login credentials \"(.*)\" \"(.*)\"$")
	public void User_captures_credentials(String userID, String password) throws Throwable {	
		base.input("OBJ_UserID_TEXTBOX", WFSObjectsDefinition.OBJ_UserID_TEXTBOX, userID);
		base.input("OBJ_Password_TEXTBOX", WFSObjectsDefinition.OBJ_Password_TEXTBOX, password);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}	
	
	@Then("^User logged onto WFS$")
	public void User_Clicks_Login_Button() throws Exception {
		base.click("OBJ_Login_BUTTON", WFSObjectsDefinition.OBJ_Login_BUTTON);
		System.out.println("Logged on to WFS Successfully");
		base.WaitForPageLoad(50);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		Thread.sleep(5L);
	}	
	
	
//////////////////////////////////////////////////Logout from WFS Application///////////////////////////////////////////////////
	
	@Given("^User Logout from WFS Application$")
	public void User_Logout_WFS_Application() throws Exception{	
		base.click("OBJ_Logout_BUTTON", WFSObjectsDefinition.OBJ_Logout_BUTTON);
		System.out.println("Application is logged out successfully");			
	}
	
	@Then("^User confirms the Logout$")
	public void User_Clicks_Yes_Button() throws Exception{
		base.checkAlert_Accept();
	}
	
	@Then("^Close the Browser$")
	public void User_Closes_Browser() throws Exception{
		Thread.sleep(5L);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.closeBrowser();
	}
}
