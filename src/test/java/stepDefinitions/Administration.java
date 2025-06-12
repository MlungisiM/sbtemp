package stepDefinitions;

import Pages.pageObjects;
import common.base;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.UserDefinedException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;

import java.time.Duration;

public class Administration extends base {

	WebDriverWait wait =new WebDriverWait(driver.get(), Duration.ofSeconds(30));
//////////////////////////////////////////////////Approve from CoAuthorization///////////////////////////////////////////////////
	@Given("^User navigates to Administration$")
	public void  user_navigates_to_Administration() throws Throwable {
	base.click("OBJ_Administration_Menu", pageObjects.OBJ_Administration_Menu);
	}

	@When("^User clicks on Users$")
	public void user_clicks_on_Users() throws Throwable {
		base.click("OBJ_Users_SubMenu", pageObjects.OBJ_Users_SubMenu);
		//base.captureEvidence(CurrentScenario);
	}
	
	@And("^User clicks on CreateUser$")
	public void user_clicks_on_CreateUser() throws Throwable {
		base.click("OBJ_CreateUser_Button", pageObjects.OBJ_CreateUser_Button);
		//base.captureEvidence(CurrentScenario);
	}
	
	@And("^User captures UserName")
	public void user_captures_UserName() throws Throwable {
		base.input("OBJ_UserName_TEXTBOX", pageObjects.OBJ_UserName_TEXTBOX, generateUsername());
	}
	
	@And("^Select the Department (.*)$")
	public void Select_the_Department(String Department) throws Exception {
		base.click("OBJ_Department_Dropdown", pageObjects.OBJ_Department_Dropdown);
		try{
		if(Department.equals("BEAdmin")){		
			base.click("OBJ_Department_BEAdmin", pageObjects.OBJ_Department_BEAdmin);
		}
		else if(Department.equals("BEManager")){
			base.click("OBJ_Department_BEManager", pageObjects.OBJ_Department_BEManager);
		}
		else if(Department.equals("BESupport")){
			base.click("OBJ_Department_BESupport", pageObjects.OBJ_Department_BESupport);
		}
		else if(Department.equals("CSAgent")){
			base.click("OBJ_Department_CSAgent", pageObjects.OBJ_Department_CSAgent);
		}
		else if(Department.equals("CSManager")){
			base.click("OBJ_Department_CSManager", pageObjects.OBJ_Department_CSManager);
		}
		else if(Department.equals("DealerAdmin")){
			base.click("OBJ_Department_DealerAdmin", pageObjects.OBJ_Department_DealerAdmin);
		}
		else if(Department.equals("DealerFinance")){
			base.click("OBJ_Department_DealerFinance", pageObjects.OBJ_Department_DealerFinance);
		}
		else if(Department.equals("DealerManager")){
			base.click("OBJ_Department_DealerManager", pageObjects.OBJ_Department_DealerManager);
		}
		else if(Department.equals("DealerStock")){
			base.click("OBJ_Department_DealerStock", pageObjects.OBJ_Department_DealerStock);
		}
		else if(Department.equals("SupplierAdmin")){
			base.click("OBJ_Department_SupplierAdmin", pageObjects.OBJ_Department_SupplierAdmin);
		}		
		base.WaitForPageLoad(5);
		//base.captureEvidence(CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Department " +Department + " >>> " + e.getMessage());	
		}
	}
	
	@And("^User updates Department (.*)$")
	public void user_updates_Department(String Department) throws Throwable {			
		base.click("OBJ_UserDepartment_Dropdown", pageObjects.OBJ_UserDepartment_Dropdown);
		try{
		if(Department.equals("BEAdmin")){		
			base.click("OBJ_Department_BEAdmin", pageObjects.OBJ_Department_BEAdmin);
		}
		else if(Department.equals("BEManager")){
			base.click("OBJ_Department_BEManager", pageObjects.OBJ_Department_BEManager);
		}
		else if(Department.equals("BESupport")){
			base.click("OBJ_Department_BESupport", pageObjects.OBJ_Department_BESupport);
		}
		else if(Department.equals("CSAgent")){
			base.click("OBJ_Department_CSAgent", pageObjects.OBJ_Department_CSAgent);
		}
		else if(Department.equals("CSManager")){
			base.click("OBJ_Department_CSManager", pageObjects.OBJ_Department_CSManager);
		}
		else if(Department.equals("DealerAdmin")){
			base.click("OBJ_Department_DealerAdmin", pageObjects.OBJ_Department_DealerAdmin);
		}
		else if(Department.equals("DealerFinance")){
			base.click("OBJ_Department_DealerFinance", pageObjects.OBJ_Department_DealerFinance);
		}
		else if(Department.equals("DealerManager")){
			base.click("OBJ_Department_DealerManager", pageObjects.OBJ_Department_DealerManager);
		}
		else if(Department.equals("DealerStock")){
			base.click("OBJ_Department_DealerStock", pageObjects.OBJ_Department_DealerStock);
		}
		else if(Department.equals("SupplierAdmin")){
			base.click("OBJ_Department_SupplierAdmin", pageObjects.OBJ_Department_SupplierAdmin);
		}		
		//base.captureEvidence(CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Department " +Department + " >>> " + e.getMessage());	
		}
	}
	
	@And("^User clicks on Next$")
	public void user_clicks_Next() throws Throwable {
		base.click("OBJ_Next_Button", pageObjects.OBJ_Next_Button);
		base.WaitForPageLoad(5);
	}
	
	@And("^User selects Organisation (.*)$")
	public void user_selects_Organisation(String Organisation) throws Throwable {	
		base.select("OBJ_Organisationlist_Dropdown", pageObjects.OBJ_Organisationlist_Dropdown, "100");
		base.WaitForPageLoad(5);
		try{
			if(Organisation.equalsIgnoreCase("ABSA")){
				base.click("OBJ_OrgSelection_SBSA", pageObjects.OBJ_OrgSelection_ABSA);
			}
			else if(Organisation.equalsIgnoreCase("SBSA")){
				base.click("OBJ_OrgSelection_SBSA", pageObjects.OBJ_OrgSelection_SBSA);
			}
			else if(Organisation.equalsIgnoreCase("ArnoldChatz")){
				base.click("OBJ_DealerSelection_ArnoldChatz", pageObjects.OBJ_DealerSelection_ArnoldChatz);
			}
			else if(Organisation.equalsIgnoreCase("AstonCars")){
				base.click("OBJ_DealerSelection_AstonCars", pageObjects.OBJ_DealerSelection_AstonCars);
			}
			else if(Organisation.equalsIgnoreCase("FORDSA")){
				base.click("OBJ_OrgSelection_FordSA", pageObjects.OBJ_OrgSelection_FordSA);
			}
			else if(Organisation.equalsIgnoreCase("HyundaiSA")){
				base.click("OBJ_OrgSelection_HyundaiSA", pageObjects.OBJ_OrgSelection_HyundaiSA);
			}
			else if(Organisation.equalsIgnoreCase("Suzuki")){
				base.click("OBJ_OrgSelection_SASA", pageObjects.OBJ_OrgSelection_SASA);
			}
			else if(Organisation.equalsIgnoreCase("TiffanyCars")){
				base.click("OBJ_DealerSelection_TiffanyCars", pageObjects.OBJ_DealerSelection_TiffanyCars);
			}
		base.WaitForPageLoad(5);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_OrgSelect_Button", pageObjects.OBJ_OrgSelect_Button);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Organisation " +Organisation + " >>> " + e.getMessage());	
		}
	}
	
	@And("^User captures Userdetails \"(.*)\" \"(.*)\" \"(.*)\" \"(.*)\"$")
	public void User_captures_credentials(String FirstName, String SurName, String Email, String Position) throws Throwable {	
		base.input("OBJ_FirstName_TEXTBOX", pageObjects.OBJ_FirstName_TEXTBOX, FirstName);
		base.input("OBJ_SurName_TEXTBOX", pageObjects.OBJ_SurName_TEXTBOX, SurName);
		base.input("OBJ_Email_TEXTBOX", pageObjects.OBJ_Email_TEXTBOX, Email);
		base.input("OBJ_Position_TEXTBOX", pageObjects.OBJ_Position_TEXTBOX, Position);
		base.click("OBJ_Language_Dropdown", pageObjects.OBJ_Language_Dropdown);
		base.click("OBJ_Language_EngZA", pageObjects.OBJ_Language_EngZA);
	}	
	
	@Then("^User clicks on Save$")
	public void user_clicks_Save() throws Throwable {
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_Save_Button", pageObjects.OBJ_Save_Button);
		base.WaitForPageLoad(5);			
	}
	
	@And("^User searches for SelectUser (.*)$")
	public void user_searches_SelectUser(String ViewUser) throws Throwable {	
		base.select("OBJ_Userslist_Dropdown", pageObjects.OBJ_Userslist_Dropdown, "50");
		base.WaitForPageLoad(5);
		try{
			if(ViewUser.equals("A145545")){
				base.click("OBJ_UserSelect_List", pageObjects.OBJ_UserSelect_List);
			}
			else if(ViewUser.equals("BE_Admin")){
				base.click("OBJ_UserSelect_BEAdmin", pageObjects.OBJ_UserSelect_BEAdmin);
			}
			else if(ViewUser.equals("A_Test")){
				base.click("OBJ_UserSelect_ATest", pageObjects.OBJ_UserSelect_ATest);
			}
			else if(ViewUser.equals("CarolNolo")){
				base.click("OBJ_UserSelect_CarolNolo", pageObjects.OBJ_UserSelect_CarolNolo);
			}
			else if(ViewUser.equals("CharneTerblance")){
				base.click("OBJ_UserSelect_CharneTerblance", pageObjects.OBJ_UserSelect_CharneTerblance);
			}
			//base.captureEvidence(CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to select the User " +ViewUser + " >>> " + e.getMessage());	
			}
	}
	
	@And("^User clicks on Enable$")
	public void user_clicks_Enable() throws Throwable {
		base.click("OBJ_EnableUser_Checkbox", pageObjects.OBJ_EnableUser_Checkbox);
		base.WaitForPageLoad(5);
		////base.captureEvidence(CurrentScenario);		
	}
	
	@And("^User clicks on ResetPassword$")
	public void user_clicks_ResetPassword() throws Throwable {
		base.click("OBJ_ResetPassword_Button", pageObjects.OBJ_ResetPassword_Button);
		base.WaitForPageLoad(5);
		////base.captureEvidence(CurrentScenario);		
	}
		
	@Then("^User clicks on Maintain (.*)$")
	public void user_clicks_maintain(String Maintain) throws Throwable {
		try{
			if(Maintain.equals("Delete")){
				base.click("OBJ_Delete_Button", pageObjects.OBJ_Delete_Button);
				base.checkAlert_Accept();
			}
			else if(Maintain.equals("Edit")){
				base.click("OBJ_Edit_Button", pageObjects.OBJ_Edit_Button);
			}
			else if(Maintain.equals("View")){
				base.click("OBJ_View_Button", pageObjects.OBJ_View_Button);
			}
			//base.captureEvidence(CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to click on Maintain Users " +Maintain + " >>> " + e.getMessage());	
			}
	}
}