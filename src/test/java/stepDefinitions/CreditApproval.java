package stepDefinitions;

import common.base;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

import org.testng.ITestListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.UserDefinedException;
import utility.testlistener;

import java.time.Duration;


@Listeners(testlistener.class)
public class CreditApproval extends base {

	//////////////////////////////////////////////////Load a Credit Approval///////////////////////////////////////////////////
	public Object objDriver;
	public Object element;
	private static final String RegistrationNumber = null;
	@Then("^User navigates to LoanManagementMenu$")
	public void user_navigates_to_LoanManagementMenu() throws Throwable {
	 base.click("OBJ_LoanManagement_Menu", WFSObjectsDefinition.OBJ_LoanManagement_Menu);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@Then("^Clicks on Credit Approval$")
	public void clicks_on_Credit_Approval() throws Throwable {
	   	base.click("OBJ_credit_approval", WFSObjectsDefinition.OBJ_credit_approval);
	   	//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@Then("^Clicks on Create$")
	   	public void clicks_on_Create() throws Throwable {
	   	 base.click("OBJ_createButton1",
		 WFSObjectsDefinition.OBJ_createButton1);
	   	 
}
	@Then("^Selects Dealer  from idColumn \"([^\"]*)\"$")
	public void selects_Dealer_from_idColumn(String DealerName) throws Throwable {
	    base.click("OBJ_idColumn7",WFSObjectsDefinition.OBJ_idColumn7);
	    driver.get().findElement(By.id("mainForm:selectOrganisationButton")).click();
		
	}
	
	/*@Then("^User captures SupplierName in the TEXTBOX \"([^\"]*)\"$")
	public void user_captures_SupplierName_in_the_TEXTBOX(String SupplierName) throws Throwable {
		base.input("OBJ_globalSearch_TextBox",
				WFSObjectsDefinition.OBJ_globalSearch_TextBox, SupplierName);
		  		//base.captureEvidence(BaseStepDefs.CurrentScenario);
				WebElement textbox = driver.findElement(By
						.name("mainForm:organisationTable_globalSearch"));
				textbox.sendKeys(Keys.ENTER);
				driver.findElement(
						By.id("mainForm:organisationTable:0:companyNameColumn"))
						.click();
		  		driver.findElement(By.id("mainForm:selectOrganisationButton")).click();*/

@When("^selects  IdColumn2 \"([^\"]*)\"$")
public void selects_IdColumn2(String arg1) throws Throwable {
		try{
			if(arg1.equals("HavalSA")){
				//base.click("OBJ_RefHavalSA", WFSObjectsDefinition.OBJ_RefHavalSA);
				driver.get().findElement(
						By.id("mainForm:organisationTable:3:idColumn"))
						.click();
			}
			else if(arg1.equals("MahindraSA")){
				//base.click("OBJ_RefMahindraSA", WFSObjectsDefinition.OBJ_RefMahindraSA);
				driver.get().findElement(
						By.id("mainForm:organisationTable:2:idColumn"))
						.click();
			}
			else if(arg1.equals("TACSA")){
				//base.click("OBJ_TACSA", WFSObjectsDefinition.OBJ_TACSA);
				driver.get().findElement(
						By.id("|mainForm:organisationTable:1:idColumn"))
						.click();
			}
			else if(arg1.equals("RenaultSA")){
				//base.click("OBJ_RenaultSA", WFSObjectsDefinition.OBJ_RenaultSA);
				driver.get().findElement(
						By.id("mainForm:organisationTable:0:idColumn"))
						.click();
			}
			base.WaitForPageLoad(5);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
			base.click("OBJ_Select_HyperLink", WFSObjectsDefinition.OBJ_Select_HyperLink);
			}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Supplier " +arg1 + " >>> " + e.getMessage());	
		}
}

	@Then("^Selects Finance Plan  from PlanRefId \"([^\"]*)\"$")
	public void selects_Finance_Plan_from_PlanRefIdC(String FP) throws Throwable {
	    base.click("OBJ_planRefId1",WFSObjectsDefinition.OBJ_planRefId1);
	    driver.get().findElement(By.id("mainForm:selectButton")).click();
	}  		  	
	@Then("^User captures ItemDetails1 \"(.*)\" \"(.*)\" \"(.*)\"$")
	public void user_captures_ItemDetails1(String Make, String Model, String Derivative) throws Throwable {	
		base.input("OBJ_Make_TEXTBOX", WFSObjectsDefinition.OBJ_Make_TEXTBOX, Make);
		base.input("OBJ_Model_TEXTBOX", WFSObjectsDefinition.OBJ_Model_TEXTBOX, Model);
		base.input("OBJ_Derivative_TEXTBOX", WFSObjectsDefinition.OBJ_Derivative_TEXTBOX, Derivative);
	}
		@Then("^User captures DemoDescriptiveData \"([^\"]*)\" \"([^\"]*)\"$")
		public void user_captures_DemoDescriptiveData(String Vin, String RegistrationNumber) throws Throwable {
		base.input("OBJ_Vin_TEXTBOX", WFSObjectsDefinition.OBJ_Vin_TEXTBOX, Vin);
		base.input("OBJ_RegistrationNumber_TEXTBOX", WFSObjectsDefinition.OBJ_RegistrationNumber_TEXTBOX, RegistrationNumber);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		Thread.sleep(2);
}
	@Then("^User clicks on Update$")
	public void user_clicks_on_Update() throws Throwable {
	    base.click("OBJ_Update_button",WFSObjectsDefinition.OBJ_Update_button);
	    driver.get().findElement(By.id("mainForm:update")).click();
	    base.click("OBJ_main",WFSObjectsDefinition.OBJ_main);
	    //base.captureEvidence(BaseStepDefs.CurrentScenario);
		Thread.sleep(2);
}
}
