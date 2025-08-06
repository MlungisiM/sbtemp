package stepDefinitions;

import pages.pageObjects;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import common.base;

public class Work extends base {

	// ////////////////////////////////////////////////Assign sundry from
	// Work///////////////////////////////////////////////////
	@Given("^User navigates to Work Menu$")
	public void user_navigates_to_Work_Menu() throws Throwable {
		base.click("OBJ_WorkMenu", pageObjects.OBJ_WorkMenu);
		base.WaitForPageLoad(10);
	}

	@Given("^User clicks Work Admin Submenu$")
	public void user_clicks_Work_Admin_Submenu() throws Throwable {
		base.click("OBJ_workadmin_SubMenu",
				pageObjects.OBJ_workadmin_SubMenu);
		//base.captureEvidence(CurrentScenario);
		base.WaitForPageLoad(5);
	}

	@And("User selects work category")
	public void user_selects_work_category() throws Throwable {
		WebElement selectElement = driver.get().findElement(By.id("mainForm:filterWorkCategory"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("SupplierEditWorkflow");
		//base.click("WorkCategory_DropDown", pageObjects.WorkCategory_DropDown);
		base.WaitForPageLoad(5);
	}

	@Given("^User Clicks Edit$")
	public void user_Clicks_Edit() throws Throwable {
		base.click("OBJ_edit_button", pageObjects.OBJ_edit_button);
	}
		/*@Given("^User selects Assigned To(.*)$")
	public void user_selects_Assigned_To(String AssignedTo) throws Throwable {
	if(AssignedTo.equals("TesterCSManager")){
			WebElement selectElement = driver.get().findElement(By.id("mainForm:assignedTo"));
			Select selectObject = new Select(selectElement);
			selectObject.selectByVisibleText("TesterCSManager" );}
	
			else if(AssignedTo.equals("BEManagerT")){
			WebElement selectElement = driver.get().findElement(By.id("mainForm:assignedTo"));
			Select selectObject = new Select(selectElement);
			selectObject.selectByVisibleText("BEManagerT" );
			base.WaitForPageLoad(5);
			//base.captureEvidence(CurrentScenario);*/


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
							//base.captureEvidence(CurrentScenario);*/
	@Given("^User selects Assigned To<BEManagerT>$")
	public void user_selects_Assigned_To_BEManagerT() throws Throwable {
		WebElement selectElement = driver.get().findElement(By.id("mainForm:assignedTo"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("BEManagerT");
	}

//	@Given("^User selects assigned to <To>$")
//	public void user_selects_Assigned_To() throws Throwable {
//		WebElement selectElement = driver.get().findElement(By.id("mainForm:assignedTo"));
//		Select selectObject = new Select(selectElement);
//		selectObject.selectByVisibleText("TesterCSManager" );}


	@Given("^User Clicks Assign$")
	public void user_Clicks_Assign() throws Throwable {
		base.click("OBJ_Assign", pageObjects.OBJ_Assign);
		//base.captureEvidence(CurrentScenario);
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
				pageObjects.OBJ_Change_button);
		//base.captureEvidence(CurrentScenario);
	}

	@And("User selects assigned to {}")
	public void userSelectsAssignedTo(String to) throws Exception {
		WebElement selectElement = driver.get().findElement(By.id("mainForm:filterAssignedTo"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText(to);
	}
}