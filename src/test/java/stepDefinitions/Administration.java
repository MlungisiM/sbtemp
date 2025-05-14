package stepDefinitions;

import common.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.WFSObjectsDefinition;
import utility.UserDefinedException;
import org.testng.ITestListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;


public class Administration extends base implements ITestListener {


	@BeforeMethod
	public void launchBrowser() throws Exception
	{
		try {
			openBrowser();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			log.info("Browser started successfully");
		}
		catch (Exception e)
		{
			e.printStackTrace();
			e.getMessage();
			log.error("Browser was not launched successfully");
		}

	}

	@AfterMethod
	public static void closeBrowser() {
		try {
			closeBrowser();
		}
		catch (Exception e)
		{
			e.printStackTrace();
			e.getMessage();
			log.error("Browser was not closed successfully");
		}

	}

//////////////////////////////////////////////////Approve from CoAuthorization///////////////////////////////////////////////////
	@Given("^User navigates to Administration$")
	public void  user_navigates_to_Administration() throws Throwable {
	base.click("OBJ_Administration_Menu", WFSObjectsDefinition.OBJ_Administration_Menu);
	}

	@When("^User clicks on Users$")
	public void user_clicks_on_Users() throws Throwable {
		base.click("OBJ_Users_SubMenu", WFSObjectsDefinition.OBJ_Users_SubMenu);
		base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	
	@And("^User clicks on CreateUser$")
	public void user_clicks_on_CreateUser() throws Throwable {
		base.click("OBJ_CreateUser_Button", WFSObjectsDefinition.OBJ_CreateUser_Button);
		base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	
	@And("^User captures UserName (.*)$")
	public void user_captures_UserName(String UserName) throws Throwable {			
		base.input("OBJ_UserName_TEXTBOX", WFSObjectsDefinition.OBJ_UserName_TEXTBOX, UserName);
	}
	
	@And("^Select the Department (.*)$")
	public void Select_the_Department(String Department) throws Exception {
		base.click("OBJ_Department_Dropdown", WFSObjectsDefinition.OBJ_Department_Dropdown);
		try{
		if(Department.equals("BEAdmin")){		
			base.click("OBJ_Department_BEAdmin", WFSObjectsDefinition.OBJ_Department_BEAdmin);
		}
		else if(Department.equals("BEManager")){
			base.click("OBJ_Department_BEManager", WFSObjectsDefinition.OBJ_Department_BEManager);
		}
		else if(Department.equals("BESupport")){
			base.click("OBJ_Department_BESupport", WFSObjectsDefinition.OBJ_Department_BESupport);
		}
		else if(Department.equals("CSAgent")){
			base.click("OBJ_Department_CSAgent", WFSObjectsDefinition.OBJ_Department_CSAgent);
		}
		else if(Department.equals("CSManager")){
			base.click("OBJ_Department_CSManager", WFSObjectsDefinition.OBJ_Department_CSManager);
		}
		else if(Department.equals("DealerAdmin")){
			base.click("OBJ_Department_DealerAdmin", WFSObjectsDefinition.OBJ_Department_DealerAdmin);
		}
		else if(Department.equals("DealerFinance")){
			base.click("OBJ_Department_DealerFinance", WFSObjectsDefinition.OBJ_Department_DealerFinance);
		}
		else if(Department.equals("DealerManager")){
			base.click("OBJ_Department_DealerManager", WFSObjectsDefinition.OBJ_Department_DealerManager);
		}
		else if(Department.equals("DealerStock")){
			base.click("OBJ_Department_DealerStock", WFSObjectsDefinition.OBJ_Department_DealerStock);
		}
		else if(Department.equals("SupplierAdmin")){
			base.click("OBJ_Department_SupplierAdmin", WFSObjectsDefinition.OBJ_Department_SupplierAdmin);
		}		
		base.WaitForPageLoad(5);
		base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Department " +Department + " >>> " + e.getMessage());	
		}
	}
	
	@And("^User updates Department (.*)$")
	public void user_updates_Department(String Department) throws Throwable {			
		base.click("OBJ_UserDepartment_Dropdown", WFSObjectsDefinition.OBJ_UserDepartment_Dropdown);
		try{
		if(Department.equals("BEAdmin")){		
			base.click("OBJ_Department_BEAdmin", WFSObjectsDefinition.OBJ_Department_BEAdmin);
		}
		else if(Department.equals("BEManager")){
			base.click("OBJ_Department_BEManager", WFSObjectsDefinition.OBJ_Department_BEManager);
		}
		else if(Department.equals("BESupport")){
			base.click("OBJ_Department_BESupport", WFSObjectsDefinition.OBJ_Department_BESupport);
		}
		else if(Department.equals("CSAgent")){
			base.click("OBJ_Department_CSAgent", WFSObjectsDefinition.OBJ_Department_CSAgent);
		}
		else if(Department.equals("CSManager")){
			base.click("OBJ_Department_CSManager", WFSObjectsDefinition.OBJ_Department_CSManager);
		}
		else if(Department.equals("DealerAdmin")){
			base.click("OBJ_Department_DealerAdmin", WFSObjectsDefinition.OBJ_Department_DealerAdmin);
		}
		else if(Department.equals("DealerFinance")){
			base.click("OBJ_Department_DealerFinance", WFSObjectsDefinition.OBJ_Department_DealerFinance);
		}
		else if(Department.equals("DealerManager")){
			base.click("OBJ_Department_DealerManager", WFSObjectsDefinition.OBJ_Department_DealerManager);
		}
		else if(Department.equals("DealerStock")){
			base.click("OBJ_Department_DealerStock", WFSObjectsDefinition.OBJ_Department_DealerStock);
		}
		else if(Department.equals("SupplierAdmin")){
			base.click("OBJ_Department_SupplierAdmin", WFSObjectsDefinition.OBJ_Department_SupplierAdmin);
		}		
		base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Department " +Department + " >>> " + e.getMessage());	
		}
	}
	
	@And("^User clicks on Next$")
	public void user_clicks_Next() throws Throwable {
		base.click("OBJ_Next_Button", WFSObjectsDefinition.OBJ_Next_Button);
		base.WaitForPageLoad(5);
	}
	
	@And("^User selects Organisation (.*)$")
	public void user_selects_Organisation(String Organisation) throws Throwable {	
		base.select("OBJ_Organisationlist_Dropdown", WFSObjectsDefinition.OBJ_Organisationlist_Dropdown, "100");
		base.WaitForPageLoad(5);
		try{
			if(Organisation.equals("SBSA")){
				base.click("OBJ_OrgSelection_SBSA", WFSObjectsDefinition.OBJ_OrgSelection_SBSA);
			}
			else if(Organisation.equals("ArnoldChatz")){
				base.click("OBJ_DealerSelection_ArnoldChatz", WFSObjectsDefinition.OBJ_DealerSelection_ArnoldChatz);
			}
			else if(Organisation.equals("AstonCars")){
				base.click("OBJ_DealerSelection_AstonCars", WFSObjectsDefinition.OBJ_DealerSelection_AstonCars);
			}
			else if(Organisation.equals("FORDSA")){
				base.click("OBJ_OrgSelection_FordSA", WFSObjectsDefinition.OBJ_OrgSelection_FordSA);
			}
			else if(Organisation.equals("HyundaiSA")){
				base.click("OBJ_OrgSelection_HyundaiSA", WFSObjectsDefinition.OBJ_OrgSelection_HyundaiSA);
			}
			else if(Organisation.equals("Suzuki")){
				base.click("OBJ_OrgSelection_SASA", WFSObjectsDefinition.OBJ_OrgSelection_SASA);
			}
			else if(Organisation.equals("TiffanyCars")){
				base.click("OBJ_DealerSelection_TiffanyCars", WFSObjectsDefinition.OBJ_DealerSelection_TiffanyCars);
			}
		base.WaitForPageLoad(5);
		base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.click("OBJ_OrgSelect_Button", WFSObjectsDefinition.OBJ_OrgSelect_Button);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Organisation " +Organisation + " >>> " + e.getMessage());	
		}
	}
	
	@And("^User captures Userdetails \"(.*)\" \"(.*)\" \"(.*)\" \"(.*)\"$")
	public void User_captures_credentials(String FirstName, String SurName, String Email, String Position) throws Throwable {	
		base.input("OBJ_FirstName_TEXTBOX", WFSObjectsDefinition.OBJ_FirstName_TEXTBOX, FirstName);
		base.input("OBJ_SurName_TEXTBOX", WFSObjectsDefinition.OBJ_SurName_TEXTBOX, SurName);
		base.input("OBJ_Email_TEXTBOX", WFSObjectsDefinition.OBJ_Email_TEXTBOX, Email);
		base.input("OBJ_Position_TEXTBOX", WFSObjectsDefinition.OBJ_Position_TEXTBOX, Position);
		base.click("OBJ_Language_Dropdown", WFSObjectsDefinition.OBJ_Language_Dropdown);
		base.click("OBJ_Language_EngZA", WFSObjectsDefinition.OBJ_Language_EngZA);
	}	
	
	@Then("^User clicks on Save$")
	public void user_clicks_Save() throws Throwable {
		base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.click("OBJ_Save_Button", WFSObjectsDefinition.OBJ_Save_Button);
		base.WaitForPageLoad(5);
	}
	
	@And("^User searches for SelectUser (.*)$")
	public void user_searches_SelectUser(String ViewUser) throws Throwable {	
		base.select("OBJ_Userslist_Dropdown", WFSObjectsDefinition.OBJ_Userslist_Dropdown, "50");
		base.WaitForPageLoad(5);
		try{
			if(ViewUser.equals("A145545")){
				base.click("OBJ_UserSelect_List", WFSObjectsDefinition.OBJ_UserSelect_List);
			}
			else if(ViewUser.equals("BE_Admin")){
				base.click("OBJ_UserSelect_BEAdmin", WFSObjectsDefinition.OBJ_UserSelect_BEAdmin);
			}
			else if(ViewUser.equals("A_Test")){
				base.click("OBJ_UserSelect_ATest", WFSObjectsDefinition.OBJ_UserSelect_ATest);
			}
			else if(ViewUser.equals("CarolNolo")){
				base.click("OBJ_UserSelect_CarolNolo", WFSObjectsDefinition.OBJ_UserSelect_CarolNolo);
			}
			else if(ViewUser.equals("CharneTerblance")){
				base.click("OBJ_UserSelect_CharneTerblance", WFSObjectsDefinition.OBJ_UserSelect_CharneTerblance);
			}
			base.captureEvidence(BaseStepDefs.CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to select the User " +ViewUser + " >>> " + e.getMessage());	
			}
	}
	
	@And("^User clicks on Enable$")
	public void user_clicks_Enable() throws Throwable {
		base.click("OBJ_EnableUser_Checkbox", WFSObjectsDefinition.OBJ_EnableUser_Checkbox);
		base.WaitForPageLoad(5);
		base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	
	@And("^User clicks on ResetPassword$")
	public void user_clicks_ResetPassword() throws Throwable {
		base.click("OBJ_ResetPassword_Button", WFSObjectsDefinition.OBJ_ResetPassword_Button);
		base.WaitForPageLoad(5);
		base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
		
	@Then("^User clicks on Maintain (.*)$")
	public void user_clicks_maintain(String Maintain) throws Throwable {
		try{
			if(Maintain.equals("Delete")){
				base.click("OBJ_Delete_Button", WFSObjectsDefinition.OBJ_Delete_Button);
				base.checkAlert_Accept();
			}
			else if(Maintain.equals("Edit")){
				base.click("OBJ_Edit_Button", WFSObjectsDefinition.OBJ_Edit_Button);
			}
			else if(Maintain.equals("View")){
				base.click("OBJ_View_Button", WFSObjectsDefinition.OBJ_View_Button);
			}
			base.captureEvidence(BaseStepDefs.CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to click on Maintain Users " +Maintain + " >>> " + e.getMessage());	
			}
	}
}