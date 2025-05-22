package stepDefinitions;

import common.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import org.testng.ITestListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.testlistener;

import java.time.Duration;


@Listeners(testlistener.class)
public class CoAuthorisation extends base {

	//////////////////////////////////////////////////Approve from CoAuthorization///////////////////////////////////////////////////
	
	@Given("^User navigates to CoAuthorisation$")
	public void user_navigates_to_CoAuthorisation() throws Throwable {
		base.click("OBJ_CoAuthorisation_MENU", WFSObjectsDefinition.OBJ_CoAuthorisation_MENU);
	}
	@When("^User clicks on Referral Suspense$")
	public void user_clicks_on_Referral_Suspense() throws Throwable {
		base.click("OBJ_ReferralSuspense_SubMenu", WFSObjectsDefinition.OBJ_ReferralSuspense_SubMenu);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@And("^User clicks on Identification in the TEXTBOX \"([^\"]*)\"$")
	public void user_clicks_on_Identification_in_the_TEXTBOX(String arg1) throws Throwable {
	  	//driver.findElement(By.name("stockSearch_identificationFilter_Input")).click();
		//driver.findElement(By.name("stockSearch_identificationFilter_Input")).sendKeys(arg1,Keys.ENTER);
	  //@And("^User searches Identification2(.*)$")
//public void User_searches_Identification2(String arg) throws Throwable {	
	//base.click("OBJ_stockSearch_Identification", WFSObjectsDefinition.OBJ_stockSearch_Identification);
	//base.actions.moveToElement(driver.findElement(By.id("stockSearch_identificationFilter_Input"))).click().sendKeys(arg, Keys.ENTER).build().perform();
	//@And("^User searches stockSearchFilter(.*)$")
	//public void User_searches_stockSearchFilter(String arg) throws Throwable {
		//WebElement stockSearchFilter = driver.findElement(By.id("stockSearch_identificationFilter_Input"));
		//stockSearchFilter.sendKeys(arg,Keys.ENTER);
        //driver.manage().timeouts().implicitlyWait(5, TimeUnit.MINUTES);
		//base.click("OBJ_stockSearch_Identification", WFSObjectsDefinition.OBJ_stockSearch_Identification);
		base.WaitForPageLoad(2);
		driver.get().findElement(By.xpath("//input[@id='stockSearch_identificationFilter_Input']")).sendKeys(arg1,Keys.ENTER);
		//base.actions.moveToElement(driver.findElement(By.id("stockSearch_identificationFilter_Input"))).click().sendKeys(arg, Keys.ENTER).build().perform();
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
		@And("^User selects the StockItem2$")
		public void User_selects_StockItem2() throws Throwable {		
			base.click("OBJ_TransactionSelect_CHECKBOX1", WFSObjectsDefinition.OBJ_TransactionSelect_CHECKBOX1);
			Thread.sleep(2);
			
		}
		/*@And("^User selects Overrridden on AlertStatus$")
		public void user_selects_Overrridden_on_AlertStatus() throws Throwable {
			WebElement selectElement = driver.findElement(By
					.id("mainForm:alerts:0:alert_status"));
			Select selectObject = new Select(selectElement);
			selectObject.selectByVisibleText("OVERRIDDEN");*/

	

	@When("^User clicks on Alert Override$")
	public void user_clicks_on_Alert_Override() throws Throwable {
		base.click("OBJ_AlertOverride_SubMenu", WFSObjectsDefinition.OBJ_AlertOverride_SubMenu);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	
	}
	
	@When("^User clicks on BusinessProcessReview$")
	public void user_clicks_on_BusinessProcessReview() throws Throwable {
		base.click("OBJ_BusinessProcessReview_SubMenu", WFSObjectsDefinition.OBJ_BusinessProcessReview_SubMenu);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		
	}
	@And("^User clicks Reprocess Business Process$")
	public void user_clicks_Reprocess_Business_Process() throws Throwable {
		base.click("OBJ_reProcess_Button", WFSObjectsDefinition.OBJ_reProcess_Button);
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
		@And("^selects the checkbox\"([^\"]*)\"$")
		public void selects_the_checkbox(String arg1) throws Throwable {
			base.click("OBJ_businessProcessReview0", WFSObjectsDefinition.OBJ_businessProcessReview0);
			base.WaitForPageLoad(5);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}
	@And("^User clicks Global Process review \"([^\"]*)\"$")
	public void user_clicks_Global_Process_review(String arg1) throws Throwable {
	//base.click("OBJ_businessProcessReview_Search",WFSObjectsDefinition.OBJ_businessProcessReview_Search);
	 	driver.get().findElement(By.xpath("//html/body/form/div/div[6]/div[6]/div[1]/table/thead/tr[1]/td/table/tbody/tr/td[1]/table[1]/tbody/tr/td[2]/input")).click();
				base.input("OBJ_businessProcessReview_Search",
				WFSObjectsDefinition.OBJ_businessProcessReview_Search, arg1);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		WebElement textbox = driver.get().findElement(By
				.id("mainForm:businessProcessReview:globalSearch"));
		textbox.sendKeys(Keys.ENTER);
}
	@And("^User selects the Transaction$")
	public void user_selects_Transaction() throws Throwable {		
		base.click("OBJ_AlertItemSelect_CHECKBOX1", WFSObjectsDefinition.OBJ_AlertItemSelect_CHECKBOX1);
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	
	@And("^User selects the RescindTransaction$")
	public void user_selects_RescindTransaction() throws Throwable {		
		base.click("OBJ_SelectRescindTrans_LIST", WFSObjectsDefinition.OBJ_SelectRescindTrans_LIST);
		base.click("OBJ_ReProcess_Button", WFSObjectsDefinition.OBJ_ReProcess_Button);
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	
	@And("^User captures Override$")
	public void user_captures_Override() throws Throwable {	
		base.click("OBJ_Override_CHECKBOX", WFSObjectsDefinition.OBJ_Override_CHECKBOX);
		Thread.sleep(5);
	}
	
	@And("^User clicks on OverrideAlert$")
	public void user_clicks_OverrideAlert() throws Throwable {
		base.click("OBJ_OverrideAlert_Button", WFSObjectsDefinition.OBJ_OverrideAlert_Button);
		Thread.sleep(2);
	}
		
	@And("^User captures OverrideDetails \"(.*)\" \"(.*)\" \"(.*)\"$")
	public void user_captures_OverrideDetails(String AlertStatus,String Narrative, String ApproverComments) throws Throwable {		
		base.select("OBJ_AlertStatus_Dropdown", WFSObjectsDefinition.OBJ_AlertStatus_Dropdown, AlertStatus);
		base.WaitForPageLoad(5);
		base.input("OBJ_Narrative_TEXTBOX", WFSObjectsDefinition.OBJ_Narrative_TEXTBOX, Narrative);
		Thread.sleep(2);
		base.input("OBJ_ApproverComments_TEXTBOX", WFSObjectsDefinition.OBJ_ApproverComments_TEXTBOX, ApproverComments);
		Thread.sleep(2);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}

	@Then("^User clicks on Resubmit$")
	public void user_clicks_Resubmit() throws Throwable {
		base.click("OBJ_ReSubmit_Button", WFSObjectsDefinition.OBJ_ReSubmit_Button);
		Thread.sleep(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		
	}
	@Then("^User clicks on Continue$")
	public void user_clicks_Continue() throws Throwable {
		base.click("OBJ_Continue_Button", WFSObjectsDefinition.OBJ_Continue_Button);
		Thread.sleep(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@When("^User selects alert status1$")
	public void user_selects_alert_status1() throws Throwable {
	 WebElement selectElement = driver.get().findElement(By
			.id("mainForm:alerts:0:alert_status"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("OVERRIDDEN");
	}
	
	
	@Then("^User clicks on Rescind Button$")
	public void user_clicks_Rescind_button() throws Throwable {
		base.click("OBJ_Rescind_Button", WFSObjectsDefinition.OBJ_Rescind_Button);
		Thread.sleep(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", WFSObjectsDefinition.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		Thread.sleep(2);
	}
}
