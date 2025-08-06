package stepDefinitions;

import pages.pageObjects;
import common.base;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utility.UserDefinedException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import java.time.Duration;

public class Administration extends base {

	WebDriverWait wait =new WebDriverWait(driver.get(), Duration.ofSeconds(30));

	////////////////////////////////////////////////////Approve from CoAuthorization///////////////////////////////////////////////////
	@Given("^User navigates to Administration$")
	public void  user_navigates_to_Administration() throws Throwable {
	base.click("OBJ_Administration_Menu", pageObjects.OBJ_Administration_Menu);
	}

	@When("^User clicks on Users$")
	public void user_clicks_on_Users() throws Throwable {
		base.click("OBJ_Users_SubMenu", pageObjects.OBJ_Users_SubMenu);

	}
	
	@And("^User clicks on CreateUser$")
	public void user_clicks_on_CreateUser() throws Throwable {
		new WebDriverWait(driver.get(), Duration.ofSeconds(30))
				.ignoring(StaleElementReferenceException.class)
				.until((WebDriver d) -> {
					d.findElement(By.id("mainForm:createUser")).click();
					return true;
				});
//		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:createUser"))));
//		try {
//			int attempts = 0;
//
//			while (driver.get().findElement(By.id("mainForm:createUser")).isDisplayed() && attempts < 5) {
//				base.click("OBJ_CreateUser_Button", pageObjects.OBJ_CreateUser_Button);
//				break;
//			}
//			attempts++;
//		} catch (StaleElementReferenceException e) {
//			e.printStackTrace();
//			e.getMessage();
//			log.error("error occured whilst clicking on create user: " + e.getMessage());
//			System.out.println("error occured whilst clicking on create user: " + e.getMessage());
//		}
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
		base.WaitForPageLoad(5);
		//base.select("OBJ_Organisationlist_Dropdown", pageObjects.OBJ_Organisationlist_Dropdown, "100");
		try{
			if(Organisation.equalsIgnoreCase("ABSA")){
				wait.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:dealerTable:1:idColumn")));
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
			else if(Organisation.equalsIgnoreCase("Kelston")){
				base.click("Kelston_dealer", pageObjects.Kelston_dealer);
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
		//base.click("OBJ_OrgSelect_Button", pageObjects.OBJ_OrgSelect_Button);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Organisation " +Organisation + " >>> " + e.getMessage());	
		}
	}
	
	@And("User captures Userdetails {string} {string} {string}")
	public void User_captures_credentials(String FirstName, String SurName, String Position) throws Throwable {
		base.clear("OBJ_FirstName_TEXTBOX", pageObjects.OBJ_FirstName_TEXTBOX);
		base.input("OBJ_FirstName_TEXTBOX", pageObjects.OBJ_FirstName_TEXTBOX, FirstName);
		base.clear("OBJ_SurName_TEXTBOX", pageObjects.OBJ_SurName_TEXTBOX);
		base.input("OBJ_SurName_TEXTBOX", pageObjects.OBJ_SurName_TEXTBOX, SurName);
		base.clear("OBJ_Email_TEXTBOX", pageObjects.OBJ_Email_TEXTBOX);
		base.input("OBJ_Email_TEXTBOX", pageObjects.OBJ_Email_TEXTBOX, generateRandomEmail());
		base.clear("OBJ_Position_TEXTBOX", pageObjects.OBJ_Position_TEXTBOX);
		base.input("OBJ_Position_TEXTBOX", pageObjects.OBJ_Position_TEXTBOX, Position);
		base.click("OBJ_Language_Dropdown", pageObjects.OBJ_Language_Dropdown);
		base.click("OBJ_Language_EngZA", pageObjects.OBJ_Language_EngZA);
	}

	@And("^user changes the first name")
	public void user_changes_the_first_name() throws Throwable {
		//base.click("OBJ_FirstName_TEXTBOX", pageObjects.OBJ_FirstName_TEXTBOX);
		base.clear("OBJ_FirstName_TEXTBOX", pageObjects.OBJ_FirstName_TEXTBOX);
		base.input("OBJ_FirstName_TEXTBOX", pageObjects.OBJ_FirstName_TEXTBOX, generateUsername());

	}

	@Then("^User clicks on Save$")
	public void user_clicks_Save() throws Throwable {
		base.click("OBJ_Save_Button", pageObjects.OBJ_Save_Button);
		base.WaitForPageLoad(5);
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:MessageText")).isDisplayed());

	}
	
	@And("^User searches for SelectUser (.*)$")
	public void user_searches_SelectUser(String SelectedUser) throws Throwable {
		//base.select("OBJ_Userslist_Dropdown", pageObjects.OBJ_Userslist_Dropdown, "100");
		base.WaitForPageLoad(5);
		try{
			if(SelectedUser.equalsIgnoreCase("Entry_10")){
				base.click("OBJ_UserSelect_Entry_10", pageObjects.OBJ_UserSelect_Entry_10);
			}
			else if(SelectedUser.equalsIgnoreCase("Esbe")){
				base.select("OBJ_Userslist_Dropdown", pageObjects.OBJ_Userslist_Dropdown, "100");
				base.click("OBJ_Users_EsbeMatthys", pageObjects.OBJ_Users_EsbeMatthysen);
			}
			else if(SelectedUser.equalsIgnoreCase("LastUser")){
				base.select("OBJ_Userslist_Dropdown", pageObjects.OBJ_Userslist_Dropdown, "100");
				base.click("OBJ_LastUser_Link", pageObjects.OBJ_LastUser_Link);
			}
			else if(SelectedUser.equalsIgnoreCase("a105579")){
				base.click("OBJ_UserSelect_Entry_10", pageObjects.OBJ_UserSelect_Entry_1);
			}
			else if(SelectedUser.equals("Aubrey")){
				//base.select("OBJ_Userslist_Dropdown", pageObjects.OBJ_Userslist_Dropdown, "100");
				base.click("OBJ_UserSelect_Entry_10", pageObjects.OBJ_UserSelect_Entry_10);
			}
			else if(SelectedUser.equals("BE_Admin")){
				base.click("OBJ_UserSelect_BEAdmin", pageObjects.OBJ_UserSelect_BEAdmin);
			}
			else if(SelectedUser.equals("A_Test")){
				base.click("OBJ_UserSelect_ATest", pageObjects.OBJ_UserSelect_ATest);
			}
			else if(SelectedUser.equals("CarolNolo")){
				base.click("OBJ_UserSelect_CarolNolo", pageObjects.OBJ_UserSelect_CarolNolo);
			}
			else if(SelectedUser.equals("CharneTerblance")){
				base.click("OBJ_UserSelect_CharneTerblance", pageObjects.OBJ_UserSelect_CharneTerblance);
			}
			//base.captureEvidence(CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to select the User " +SelectedUser+ " >>> " + e.getMessage());
			}
	}
	
	@And("^User clicks on Enable to enable$")
	public void user_clicks_Enable_to_enable() throws Throwable {
		Assert.assertTrue(!driver.get().findElement(By.id("mainForm:enabled")).isSelected());
		base.click("OBJ_EnableUser_Checkbox", pageObjects.OBJ_EnableUser_Checkbox);
		base.WaitForPageLoad(5);
	}
	@And("^User clicks on Enable to disable$")
	public void user_clicks_Enable_to_disable() throws Throwable {
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:enabled")).isSelected());
		base.click("OBJ_EnableUser_Checkbox", pageObjects.OBJ_EnableUser_Checkbox);
		base.WaitForPageLoad(5);
		Assert.assertTrue(!driver.get().findElement(By.id("mainForm:enabled")).isSelected());
	}
	@And("^User verifies that the checkbox is unchecked$")
	public void User_verifies_that_the_checkbox_is_unchecked() throws Throwable {
		base.WaitForPageLoad(5);
		Assert.assertTrue(!driver.get().findElement(By.id("mainForm:usersTable:13:lockedColumn")).isSelected());
	}

	@Then("^User verifies that the checkbox is checked$")
	public void User_verifies_that_the_checkbox_is_checked() throws Throwable {
		base.WaitForPageLoad(5);
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:usersTable:13:lockedColumn")).isSelected());
	}
	
	@And("^User clicks on ResetPassword$")
	public void user_clicks_ResetPassword() throws Throwable {
		base.click("OBJ_ResetPassword_Button", pageObjects.OBJ_ResetPassword_Button);
		base.WaitForPageLoad(5);
		////base.captureEvidence(CurrentScenario);		
	}
	@Then("^User verifies that the changes are saved$")
	public void User_verifies_that_the_changes_are_saved() throws Throwable {
		base.WaitForPageLoad(5);
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:MessageText")).isDisplayed());
	}
	@And("^user confirms user has been locked out$")
	public void user_confirms_user_has_been_locked_out() throws Throwable {
		base.WaitForPageLoad(5);
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:loginMessages")).isDisplayed());
	}
		
	@And("^User clicks on Maintain (.*)$")
	public void user_clicks_maintain(String Maintain) throws Throwable {
		try{
			if(Maintain.equalsIgnoreCase("Delete")){
				base.click("OBJ_Delete_Button", pageObjects.OBJ_Delete_Button);
				base.checkAlert_Accept();
			}
			else if(Maintain.equalsIgnoreCase("Edit")){
				wait.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:editUser")));
				base.click("OBJ_Edit_Button", pageObjects.OBJ_Edit_Button);
			}
			else if(Maintain.equalsIgnoreCase("View")){
				base.click("OBJ_View_Button", pageObjects.OBJ_View_Button);
				base.WaitForPageLoad(5);
				Assert.assertTrue(driver.get().findElement(By.xpath("//h3[normalize-space()='Audit History']")).isDisplayed());
			}
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to click on Maintain Users " +Maintain + " >>> " + e.getMessage());	
			}
	}
}

