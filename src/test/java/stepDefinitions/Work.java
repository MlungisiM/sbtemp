package stepDefinitions;

import common.base;
import io.cucumber.java.en.Given;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import org.testng.ITestListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.testlistener;

import java.time.Duration;
//import com.thoughtworks.selenium.Wait;

@Listeners(testlistener.class)
public class Work extends base  {

	// ////////////////////////////////////////////////Assign sundry from
	// Work///////////////////////////////////////////////////
	@Given("^User navigates to Work Menu$")
	public void user_navigates_to_Work_Menu() throws Throwable {
		base.click("OBJ_WorkMenu", WFSObjectsDefinition.OBJ_WorkMenu);
		base.WaitForPageLoad(10);
	}

	@Given("^User clicks Work Admin Submenu$")
	public void user_clicks_Work_Admin_Submenu() throws Throwable {
		base.click("OBJ_workadmin_SubMenu",
				WFSObjectsDefinition.OBJ_workadmin_SubMenu);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.WaitForPageLoad(5);
	}

	@Given("^User Clicks on Work category table$")
	public void user_Clicks_on_Work_category_table() throws Throwable {
		base.click("OBJ_workcategory_reference",
				WFSObjectsDefinition.OBJ_workcategory_reference);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.WaitForPageLoad(5);
	}

	@Given("^User Clicks Edit$")
	public void user_Clicks_Edit() throws Throwable {
		base
				.click("OBJ_edit_button", WFSObjectsDefinition.OBJ_edit_button);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.WaitForPageLoad(5);
	}
		/*@Given("^User selects Assigned To(.*)$")
	public void user_selects_Assigned_To(String AssignedTo) throws Throwable {
	if(AssignedTo.equals("TesterCSManager")){
			WebElement selectElement = driver.findElement(By.id("mainForm:assignedTo"));
			Select selectObject = new Select(selectElement);
			selectObject.selectByVisibleText("TesterCSManager" );}
	
			else if(AssignedTo.equals("BEManagerT")){
			WebElement selectElement = driver.findElement(By.id("mainForm:assignedTo"));
			Select selectObject = new Select(selectElement);
			selectObject.selectByVisibleText("BEManagerT" );
			base.WaitForPageLoad(5);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);*/
			
				

		
		
	/*String checkval="AssignedTo";
				   WebElement selectElement = null;
				if(checkval =="BEManagerT"){
					Select selectObject = new Select(selectElement);
					selectObject.selectByVisibleText("BEManagerT");
							}
					else if(checkval =="TesterCSManager"){
					Select selectObject = new Select(selectElement);
					selectObject.selectByVisibleText("TesterCSManager");
							}
							base.WaitForPageLoad(5);
							//base.captureEvidence(BaseStepDefs.CurrentScenario);*/
	@Given("^User selects Assigned To<BEManagerT>$")
	public void user_selects_Assigned_To_BEManagerT() throws Throwable {
		WebElement selectElement = driver.get().findElement(By.id("mainForm:assignedTo"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("BEManagerT" );
	}
		
	@Given("^User selects Assigned To <TesterCSManager>$")
	public void user_selects_Assigned_To_TesterCSManager() throws Throwable {
		WebElement selectElement = driver.get().findElement(By.id("mainForm:assignedTo"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("TesterCSManager" );}
		
		
	@Given("^User Clicks Assign$")
	public void user_Clicks_Assign() throws Throwable {
		base.click("OBJ_Assign", WFSObjectsDefinition.OBJ_Assign);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}

	@Given("^User selects Status \"([^\"]*)\"$")
	public void user_selects_Status(String arg1) throws Throwable {
		WebElement selectElement = driver.get().findElement(By.id("mainForm:status"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("Accepted");
	}

	@Given("^User Clicks Change$")
	public void user_Clicks_Change() throws Throwable {
		base.click("OBJ_Change_button",
				WFSObjectsDefinition.OBJ_Change_button);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
}
