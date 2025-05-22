package stepDefinitions;

import common.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

//import com.gargoylesoftware.htmlunit.javascript.background.JavaScriptExecutor;
import org.testng.ITestListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.UserDefinedException;
import utility.testlistener;

import java.time.Duration;

@Listeners(testlistener.class)
public class ConfigPlatinumData extends base {

	/////////////////////////////////////////////////////////////////////////Add Financial Plan from Administration///////////////////////////////////////
@Given("^User navigates to Administration1$")
	public void user_navigates_to_Administration1() throws Throwable {
	base.click("OBJ_Administration_Menu", WFSObjectsDefinition.OBJ_Administration_Menu);
	}
	
@When("^User clicks on Finance Plans$")
public void user_clicks_on_Finance_Plans() throws Throwable {
base.click("OBJ_finance_Plans_SubMenu", WFSObjectsDefinition.OBJ_finance_Plans_SubMenu);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@And("^User clicks on Create Button$")
public void user_clicks_on_Create_Button() throws Throwable {
base.click("OBJ_Create_Button", WFSObjectsDefinition.OBJ_Create_Button);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@And("^User clicks on FinancePlanSelection (.*)$")
public void user_clicks_on_FinancePlanSelection(String FPS) throws Throwable {
	WebElement selectElement = driver.get().findElement(By
			.id("mainForm:selectionTable:pageSizeSelection"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("25");
	base.WaitForPageLoad(5);
	try{
		if(FPS.equals("NEW_WHOLESALE")){
			base.click("OBJ_FPS_New", WFSObjectsDefinition.OBJ_FPS_New);
		}
		else if(FPS.equals("DEMO_WHOLESALE")){
			base.click("OBJ_FPS_Demo", WFSObjectsDefinition.OBJ_FPS_Demo);
		}
		else if(FPS.equals("LIGHT_COMMERCIAL_WHOLESALE")){
			base.click("OBJ_FPS_LCV", WFSObjectsDefinition.OBJ_FPS_LCV);
		}
		else if(FPS.equals("COURTESY_WHOLESALE")){
			base.click("OBJ_FPS_Courtesy", WFSObjectsDefinition.OBJ_FPS_Courtesy);
		}
		
		else if(FPS.equals("USED_WHOLESALE")){
			base.click("OBJ_FPS_Used", WFSObjectsDefinition.OBJ_FPS_Used);
		}
	base.WaitForPageLoad(5);
	base.click("OBJ_Select_Button", WFSObjectsDefinition.OBJ_Select_Button);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
		throw new UserDefinedException("<<< Not able to select the Financial Plan Selection " +FPS + " >>> " + e.getMessage());	
	}
}
@And("^User captures Reference (.*)$") 
public void user_captures_Reference(String Reference) throws Throwable {		
base.input("OBJ_reference", WFSObjectsDefinition.OBJ_reference, Reference);
//base.captureEvidence(BaseStepDefs.CurrentScenario);

}
@When("^User captures description(.*)$") 
public void user_captures_description(String description) throws Throwable {		
base.input("OBJ_description", WFSObjectsDefinition.OBJ_description, description);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@And("^User Select Supplier Group(.*)$")
public void user_select_Supplier_Group(String SupplierGroup) throws Throwable {	
	WebElement selectElement = driver.get().findElement(
	By.id("mainForm:supplierGroup"));
	Select selectObject = new Select(selectElement);
selectObject.selectByVisibleText("TATA_GROUP");
//base.select("OBJ_supplier_Group", WFSObjectsDefinition.OBJ_supplier_Group,SupplierGroup);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User Select Asset TypeHCV$")
public void user_Select_Asset_TypeHCV() throws Throwable {
	WebElement selectElement = driver.get().findElement(
	By.id("mainForm:assetType"));
	Select selectObject = new Select(selectElement);
selectObject.selectByVisibleText("HCV");
//base.select("OBJ_PlanAvailabilityType", WFSObjectsDefinition.OBJ_PlanAvailabilityType,AssetType);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User selects AssetType<AssetType>$")
public void user_selects_AssetType_AssetType() throws Throwable {
	WebElement selectElement = driver.get().findElement(
	By.id("mainForm:assetType"));
	Select selectObject = new Select(selectElement);
selectObject.selectByVisibleText("LCV");
//base.select("OBJ_PlanAvailabilityType", WFSObjectsDefinition.OBJ_PlanAvailabilityType,AssetType);
//base.captureEvidence(BaseStepDefs.CurrentScenario);}
}

@When("^User selects Facility <Facility>$")
public void user_selects_Facility_Facility() throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("NEW");
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User Select FacilityDEMO$")
public void user_Select_FacilityDEMO() throws Throwable {
 	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("DEMO");
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
	
}
@When("^User Select FacilityLIGHT_COMMERCIAL$")
public void user_Select_FacilityLIGHT_COMMERCIAL() throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("LIGHT_COMMERCIAL");
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
	
}
@When("^User Select Facility COURTESY$")
public void user_Select_Facility_COURTESY() throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("COURTESY");
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User Select FacilityUSED$")
public void user_Select_FacilityUSED() throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("USED");
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
/*@And("^User Select Currency(.*)$")
public void user_select_Currency(String Currency) throws Throwable {	
base.select("OBJ_currency", WFSObjectsDefinition.OBJ_currency,Currency);
//base.captureEvidence(BaseStepDefs.CurrentScenario);*/

@And("^User Select term Type(.*)$")
public void user_select_term_Type(String termType) throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:termType"));
			Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("Schedule");
//base.select("OBJ_termType", WFSObjectsDefinition.OBJ_termType,termType);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@And("^User Select Availability To Dealers(.*)$")
public void user_select_Availability_To_Dealers(String termType) throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:dealerPlanAvailabilityType"));
			Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("Restricted");
//base.select("OBJ_termType", WFSObjectsDefinition.OBJ_termType,termType);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@And("^User Select Business Process Permissions(.*)$")
public void user_select_Business_Process_Permissions(String BusinessProcessPermissions) throws Throwable {
	driver.get().findElement(By.xpath("//select[@id='mainForm:businessProcessPermissions']")).sendKeys(BusinessProcessPermissions, Keys.ENTER);
	base.WaitForPageLoad(10);
	//base.select("OBJ_businessProcessPermissions", WFSObjectsDefinition.OBJ_businessProcessPermissions,BusinessProcessPermissions);
//base.captureEvidence(BaseStepDefs.CurrentScenario);

}
@And("^User Select document Production(.*)$")
public void user_select_document_Production(String documentProduction) throws Throwable {
driver.get().findElement(By.id("mainForm:documentProduction")).sendKeys(documentProduction, Keys.ENTER);
//base.select("OBJ_documentProduction", WFSObjectsDefinition.OBJ_documentProduction,documentProduction);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Add Invoice Button$")
public void user_clicks_on_Add_Invoice_Button() throws Throwable {
base.click("OBJ_addInvoiceButton", WFSObjectsDefinition.OBJ_addInvoiceButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks Select Invoice table$")
public void user_clicks_Select_Invoice_table() throws Throwable {
base.click("OBJ_invoiceTableplanItem", WFSObjectsDefinition.OBJ_invoiceTableplanItem);
base.click("OBJ_InvoiceeditButton", WFSObjectsDefinition.OBJ_InvoiceeditButton);
base.click("OBJ_applyButton", WFSObjectsDefinition.OBJ_applyButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Add Interest Item Button$")
public void user_clicks_on_Add_Interest_Item_Button() throws Throwable {
base.click("OBJ_addInterestItemButton", WFSObjectsDefinition.OBJ_addInterestItemButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Select Interest Table$")
public void user_clicks_on_Select_Interest_Table() throws Throwable {
base.click("OBJ_interestItemTableplanItem", WFSObjectsDefinition.OBJ_interestItemTableplanItem);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@And("^User Select chargingProfile(.*)$")
public void user_select_chargingProfile(String chargingProfile) throws Throwable {
base.click("OBJ_InteresteditButton", WFSObjectsDefinition.OBJ_InteresteditButton);
driver.get().findElement(By.id("mainForm:chargingProfile")).sendKeys(chargingProfile, Keys.ENTER);
base.click("OBJ_applyButton", WFSObjectsDefinition.OBJ_applyButton);
//base.select("OBJ_documentProduction", WFSObjectsDefinition.OBJ_documentProduction,documentProduction);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Add Main Item Button$")
public void user_clicks_on_Add_Main_Item_Button() throws Throwable {
base.click("OBJ_addMainItemButton", WFSObjectsDefinition.OBJ_addMainItemButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks Select Main Item Table$")
public void user_clicks_Select_Main_Item_Table() throws Throwable {
base.click("OBJ_mainItemTableplanItem", WFSObjectsDefinition.OBJ_mainItemTableplanItem);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks Select Main Item Table1$")
public void user_clicks_Select_Main_Item_Table1() throws Throwable {
base.click("OBJ_mainItemTableplanItem1", WFSObjectsDefinition.OBJ_mainItemTableplanItem1);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks Used Commercial$")
public void user_clicks_Used_Commercial() throws Throwable {
base.click("OBJ_mainItemTableplanItem1", WFSObjectsDefinition.OBJ_mainItemTableplanItem1);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User Selects ItemTableplans \"([^\"]*)\" \"([^\"]*)\" \"([^\"]*)\"\"([^\"]*)\"$")
public void user_Selects_ItemTableplans(String arg1, String arg2, String arg3, String arg4) throws Throwable {
base.click("OBJ_ItemTableplan_editButton", WFSObjectsDefinition.OBJ_ItemTableplan_editButton);
driver.get().findElement(By.id("mainForm:businessRules")).sendKeys(arg1, Keys.ENTER);
driver.get().findElement(By.id("mainForm:interestItemHolder")).sendKeys(arg2, Keys.ENTER);
driver.get().findElement(By.id("mainForm:scheduleProfile_collectionNett")).sendKeys(arg3, Keys.ENTER);
driver.get().findElement(By.id("mainForm:scheduleProfile_collectionTax")).sendKeys(arg4, Keys.ENTER);
base.click("OBJ_applyButton", WFSObjectsDefinition.OBJ_applyButton);
//base.select("OBJ_documentProduction", WFSObjectsDefinition.OBJ_documentProduction,documentProduction);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Add Document Setting$")
public void user_clicks_on_Add_Document_Setting() throws Throwable {
base.click("OBJ_addDocumentSettingsButton", WFSObjectsDefinition.OBJ_addDocumentSettingsButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks Add Button$")
public void user_clicks_Add_Button() throws Throwable {
base.click("OBJ_addButton", WFSObjectsDefinition.OBJ_addButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Invoice$")
public void user_clicks_on_Invoice() throws Throwable {
base.click("OBJ_Invoice", WFSObjectsDefinition.OBJ_Invoice);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Apply Document changes$")
public void user_clicks_on_Apply_Document_changes() throws Throwable {
base.click("OBJ_applyDocumentChanges", WFSObjectsDefinition.OBJ_applyDocumentChanges);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks Apply$")
public void user_clicks_Apply() throws Throwable {
base.click("OBJ_applyButton", WFSObjectsDefinition.OBJ_applyButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on add Additional Item Button$")
public void user_clicks_on_add_Additional_Item_Button() throws Throwable {
base.click("OBJ_addAdditionalItemButton", WFSObjectsDefinition.OBJ_addAdditionalItemButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on additional Item Table$")
public void user_clicks_on_additional_Item_Table() throws Throwable {
base.click("OBJ_additionalItemTableplanItem", WFSObjectsDefinition.OBJ_additionalItemTableplanItem);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on innerItemTable1$")
public void user_clicks_on_innerItemTable1() throws Throwable {
base.click("OBJ_innerItemTable1", WFSObjectsDefinition.OBJ_innerItemTable1);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Commercial Service Fee$")
public void user_clicks_on_Commercial_Service_Fee() throws Throwable {
base.click("OBJ_innerItemTable2", WFSObjectsDefinition.OBJ_innerItemTable2);
base.click("OBJ_ItemTableplan_editButton", WFSObjectsDefinition.OBJ_ItemTableplan_editButton);
base.click("OBJ_applyButton", WFSObjectsDefinition.OBJ_applyButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on innerItemTable2$")
public void user_clicks_on_innerItemTable2() throws Throwable {
base.click("OBJ_innerItemTable2", WFSObjectsDefinition.OBJ_innerItemTable2);
base.click("OBJ_ItemTableplan_editButton", WFSObjectsDefinition.OBJ_ItemTableplan_editButton);
base.click("OBJ_applyButton", WFSObjectsDefinition.OBJ_applyButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);

}
@When("^User clicks on innerItemTable6$")
public void user_clicks_on_innerItemTable6() throws Throwable {
base.click("OBJ_innerItemTable6", WFSObjectsDefinition.OBJ_innerItemTable6);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Conversion_Fees$")
public void user_clicks_on_Conversion_Fees() throws Throwable {
base.click("OBJ_innerItemTable6", WFSObjectsDefinition.OBJ_innerItemTable6);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@Then("^User clicks on Update Button$")
public void user_clicks_on_Update_Button() throws Throwable {
base.click("OBJ_updateButton", WFSObjectsDefinition.OBJ_updateButton);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

///////////////////////////////////////////////////////Add Dealing Company Details from Administration///////////////////////////////////////
@Given("^User navigates to Administration2$")
public void user_navigates_to_Administration2() throws Throwable {
base.click("OBJ_Administration_Menu", WFSObjectsDefinition.OBJ_Administration_Menu);
}
@When("^User clicks on Dealing Companies SubMenu$")
public void user_clicks_on_Dealing_Companies_SubMenu() throws Throwable {
base.click("OBJ_Dealing_Companies_SubMenu", WFSObjectsDefinition.OBJ_Dealing_Companies_SubMenu);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User Captures Main Details \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_Main_Details(String ReferenceID, String VATNumber, String Branding, String InvoiceLanguage, String CompanyName, String TradinAs, String CompanyRegNo, String Region) throws Throwable {
    base.input("OBJ_Generalreference", WFSObjectsDefinition.OBJ_Generalreference, ReferenceID);
	base.input("OBJ_companyVATNumber", WFSObjectsDefinition.OBJ_companyVATNumber, VATNumber);
	driver.get().findElement(By.id("mainForm:branding")).sendKeys(Branding, Keys.ENTER);
	//base.input("OBJ_branding", WFSObjectsDefinition.OBJ_branding, Branding);
	//base.input("OBJ_invoiceLanguage", WFSObjectsDefinition.OBJ_invoiceLanguage, InvoiceLanguage);
	base.input("OBJ_companyName", WFSObjectsDefinition.OBJ_companyName,CompanyName);
	base.input("OBJ_tradingName", WFSObjectsDefinition.OBJ_tradingName, TradinAs);
	base.input("OBJ_companyRegistrationNumber", WFSObjectsDefinition.OBJ_companyRegistrationNumber, CompanyRegNo);
	driver.get().findElement(By.id("mainForm:region")).sendKeys(Region, Keys.ENTER);
	//base.input("OBJ_region", WFSObjectsDefinition.OBJ_region, Region);
}
@When("^User captures Contact Details1\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Contact_Details1(String ContactType1, String Reference1, String Title1, String FirstName1, String Surname1, String Position1, String Telephone1, String Mobile1, String Email1, String preferedMethodOfContact1) throws Throwable {
	    driver.get().findElement(By.id("mainForm:contactsFullSet:0:j_id_4i_hiddenlink")).click();
	    //driver.get().findElement(By.id("mainForm:contactsFullSet:0:j_id_4g_hiddenlink")).click();	    
	   	//WebElement selectElement = driver.get().findElement(By.xpath("//select[@id='mainForm:contactsFullSet:0:contactType']"));
 		//Select selectObject = new Select(selectElement);
	 	//selectObject.selectByVisibleText("Main");
	   	base.WaitForPageLoad(5);
	   	WebElement selectElement = driver.get().findElement(By
				.id("mainForm:contactsFullSet:0:reference"));
		try{
			if(ContactType1.equals("ALTERNATE")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("ALTERNATE");
			}
			else if(ContactType1.equals("Accounts")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Accounts");
			}
			else if(ContactType1.equals("Administration")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Administration");
			}
			else if(ContactType1.equals("GUARANTOR")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("GUARANTOR");;
			}
			else if(ContactType1.equals("Location")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Location");;
			}
			else if(ContactType1.equals("Main")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Main");;
			}
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the ContactType1 " +ContactType1 + " >>> " + e.getMessage());
		}		
	    //driver.get().findElement(By.id("mainForm:contactsFullSet:1:contactType")).sendKeys(ContactType, Keys.ENTER);
        //base.input("OBJ_contactType", WFSObjectsDefinition.OBJ_contactType, ContactType);
		base.input("OBJ_Contactreference", WFSObjectsDefinition.OBJ_Contactreference, Reference1);
		base.input("OBJ_title", WFSObjectsDefinition.OBJ_title, Title1);
		base.input("OBJ_firstName", WFSObjectsDefinition.OBJ_firstName, FirstName1);
		base.input("OBJ_surname", WFSObjectsDefinition.OBJ_surname,Surname1);
		base.input("OBJ_position", WFSObjectsDefinition.OBJ_position, Position1);
		base.input("OBJ_telephoneNo", WFSObjectsDefinition.OBJ_telephoneNo, Telephone1);
		base.input("OBJ_mobileNo", WFSObjectsDefinition.OBJ_mobileNo, Mobile1);
		base.input("OBJ_email", WFSObjectsDefinition.OBJ_email, Email1);
		base.WaitForPageLoad(5);
		WebElement ContactMethod = driver.get().findElement(By
				.id("mainForm:contactsFullSet:0:preferedMethodOfContact"));
		try{
			if(preferedMethodOfContact1.equals("Email")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Email");
			}
			else if(preferedMethodOfContact1.equals("Mobile")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Mobile");
			}
			else if(preferedMethodOfContact1.equals("Post")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Post");
			}
			else if(preferedMethodOfContact1.equals("Telephone")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Telephone");;
			}
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the preferedMethodOfContact1 " +preferedMethodOfContact1 + " >>> " + e.getMessage());
		}		
		//base.select("OBJ_preferedMethodOfContact", WFSObjectsDefinition.OBJ_preferedMethodOfContact, preferedMethodOfContact);
		base.WaitForPageLoad(12);
		}
@When("^User captures Contact Details\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Contact_Details(String ContactType, String Reference, String Title, String FirstName, String Surname, String Position, String Telephone, String Mobile, String Email, String preferedMethodOfContact) throws Throwable {
	    driver.get().findElement(By.id("mainForm:contactsFullSet:0:j_id_4a_hiddenlink")).click();
	    //WebElement selectElement = driver.get().findElement(By.xpath("//select[@id='mainForm:contactsFullSet:0:contactType']"));
 		//Select selectObject = new Select(selectElement);
	 	//selectObject.selectByVisibleText("Main");
	   	base.WaitForPageLoad(5);
	   	WebElement selectElement = driver.get().findElement(By
				.id("mainForm:contactsFullSet:0:reference"));
		try{
			if(ContactType.equals("ALTERNATE")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("ALTERNATE");
			}
			else if(ContactType.equals("Accounts")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Accounts");
			}
			else if(ContactType.equals("Administration")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Administration");
			}
			else if(ContactType.equals("GUARANTOR")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("GUARANTOR");;
			}
			else if(ContactType.equals("Location")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Location");;
			}
			else if(ContactType.equals("Main")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Main");;
			}
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the ContactType " +ContactType + " >>> " + e.getMessage());
		}		
	    //driver.get().findElement(By.id("mainForm:contactsFullSet:1:contactType")).sendKeys(ContactType, Keys.ENTER);
        //base.input("OBJ_contactType", WFSObjectsDefinition.OBJ_contactType, ContactType);
		base.input("OBJ_Contactreference", WFSObjectsDefinition.OBJ_Contactreference, Reference);
		base.input("OBJ_title", WFSObjectsDefinition.OBJ_title, Title);
		base.input("OBJ_firstName", WFSObjectsDefinition.OBJ_firstName, FirstName);
		base.input("OBJ_surname", WFSObjectsDefinition.OBJ_surname,Surname);
		base.input("OBJ_position", WFSObjectsDefinition.OBJ_position, Position);
		base.input("OBJ_telephoneNo", WFSObjectsDefinition.OBJ_telephoneNo, Telephone);
		base.input("OBJ_mobileNo", WFSObjectsDefinition.OBJ_mobileNo, Mobile);
		base.input("OBJ_email", WFSObjectsDefinition.OBJ_email, Email);
		base.WaitForPageLoad(5);
		WebElement ContactMethod = driver.get().findElement(By
				.id("mainForm:contactsFullSet:0:preferedMethodOfContact"));
		try{
			if(preferedMethodOfContact.equals("Email")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Email");
			}
			else if(preferedMethodOfContact.equals("Mobile")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Mobile");
			}
			else if(preferedMethodOfContact.equals("Post")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Post");
			}
			else if(preferedMethodOfContact.equals("Telephone")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Telephone");;
			}
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the preferedMethodOfContact " +preferedMethodOfContact + " >>> " + e.getMessage());
		}		
		//base.select("OBJ_preferedMethodOfContact", WFSObjectsDefinition.OBJ_preferedMethodOfContact, preferedMethodOfContact);
		base.WaitForPageLoad(12);
		}
@When("^User captures Location Details\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Location_Details(String LocationReference, String LocationName, String Street, String Locality, String Town, String Postcode, String Country) throws Throwable {
	base.input("OBJ_address_reference", WFSObjectsDefinition.OBJ_address_reference, LocationReference);
	base.input("OBJ_address_locationName", WFSObjectsDefinition.OBJ_address_locationName, LocationName);
	driver.get().findElement(By.id("mainForm:contactsFullSet:0:address_defaultLocation")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_address_addressLine1", WFSObjectsDefinition.OBJ_address_addressLine1, Street);
	base.input("OBJ_address_addressLine2", WFSObjectsDefinition.OBJ_address_addressLine2, Locality);
	base.input("OBJ_address_addressLine3", WFSObjectsDefinition.OBJ_address_addressLine3,Town);
	base.input("OBJ_address_postcode", WFSObjectsDefinition.OBJ_address_postcode, Postcode);
	base.input("OBJ_address_country", WFSObjectsDefinition.OBJ_address_country, Country);
	}
@When("^User clicks on Settings$")
public void user_clicks_on_Settings() throws Throwable {
base.click("OBJ_settingsTab_anchor", WFSObjectsDefinition.OBJ_settingsTab_anchor);
base.click("OBJ_settingsGeneralTab_anchor", WFSObjectsDefinition.OBJ_settingsGeneralTab_anchor);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Payment Methods$")
public void user_clicks_on_Payment_Methods() throws Throwable {
base.click("OBJ_paymentMethodTab_anchor", WFSObjectsDefinition.OBJ_paymentMethodTab_anchor);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Add Payment Method$")
public void user_clicks_on_Add_Payment_Method() throws Throwable {
 base.click("OBJ_addPaymentMethod", WFSObjectsDefinition.OBJ_addPaymentMethod);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User captures Payment Method \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Payment_Method(String methodReference, String debitCreditType, String interfaceType, String paymentMethodApprovalType, String paymentSplitter) throws Throwable {
	base.input("OBJ_methodReference", WFSObjectsDefinition.OBJ_methodReference, methodReference);
	base.select("OBJ_debitCreditType", WFSObjectsDefinition.OBJ_debitCreditType, debitCreditType);
	base.select("OBJ_interfaceType", WFSObjectsDefinition.OBJ_interfaceType, interfaceType);
	base.select("OBJ_paymentMethodApprovalType", WFSObjectsDefinition.OBJ_paymentMethodApprovalType, paymentMethodApprovalType);
	base.select("OBJ_paymentSplitter", WFSObjectsDefinition.OBJ_paymentSplitter, paymentSplitter);
	driver.get().findElement(By.id("mainForm:applyPaymentMethodChanges")).click();
	base.WaitForPageLoad(10);
}

@When("^User captures Payment Methods \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Payment_Methods(String arg1, String arg2, String arg3, String arg4, String arg5, String arg6, String arg7, String arg8) throws Throwable {
	base.select("OBJ_dealerDebitPaymentMethod", WFSObjectsDefinition.OBJ_dealerDebitPaymentMethod, arg1);
	base.WaitForPageLoad(10);
	base.select("OBJ_supplierDebitPaymentMethod", WFSObjectsDefinition.OBJ_supplierDebitPaymentMethod, arg2);
	base.WaitForPageLoad(10);
	base.select("OBJ_thirdPartyDebitPaymentMethod", WFSObjectsDefinition.OBJ_thirdPartyDebitPaymentMethod, arg3);
	base.WaitForPageLoad(10);
	base.select("customerDebitPaymentMethod", WFSObjectsDefinition.customerDebitPaymentMethod, arg4);
	base.WaitForPageLoad(10);
	base.select("OBJ_dealerCreditPaymentMethod", WFSObjectsDefinition.OBJ_dealerCreditPaymentMethod, arg5);
	base.WaitForPageLoad(10);
	base.select("OBJ_supplierCreditPaymentMethod", WFSObjectsDefinition.OBJ_supplierCreditPaymentMethod, arg6);
	base.WaitForPageLoad(10);
	base.select("OBJ_thirdPartyCreditPaymentMethod", WFSObjectsDefinition.OBJ_thirdPartyCreditPaymentMethod, arg7);
	base.WaitForPageLoad(10);
	base.select("OBJ_customerCreditPaymentMethod", WFSObjectsDefinition.OBJ_customerCreditPaymentMethod, arg8);
	base.WaitForPageLoad(10);
}
@When("^User clicks on Organisation Default Settings$")
public void user_clicks_on_Organisation_Default_Settings() throws Throwable {
	base.click("defaultPaymentMethodsSubTab_anchor", WFSObjectsDefinition.defaultPaymentMethodsSubTab_anchor);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Bank Account Tab$")
public void user_clicks_on_Bank_Account_Tab() throws Throwable {
	base.WaitForPageLoad(10);
	base.click("OBJ_BankAccount_Tab", WFSObjectsDefinition.OBJ_BankAccount_Tab);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User clicks on Add Bank Account$")
public void user_clicks_on_Add_Bank_Account() throws Throwable {
	base.click("OBJ_addBankAccount", WFSObjectsDefinition.OBJ_addBankAccount);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);

}
@When("^User captures Bank Account \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Bank_Account(String BankAccountType, String BankReference, String SortCode, String AccountNumber, String AccountTitle, String BankDescription, String BankName, String BranchName, String BankAddress, String BankTelephone) throws Throwable {
WebElement AccountType = driver.get().findElement(By
		.id("mainForm:bankAccountsSet:0:bankAccountType"));

	if(AccountType.equals("Normal")){
		Select selectObject = new Select(AccountType);
		selectObject.selectByVisibleText("Normal");
	}
	else if(AccountType.equals("External")){
		Select selectObject = new Select(AccountType);
		selectObject.selectByVisibleText("External");
}
	base.input("OBJ_Bank_reference", WFSObjectsDefinition.OBJ_Bank_reference, BankReference);
	base.input("OBJ_bankSortCode", WFSObjectsDefinition.OBJ_bankSortCode, SortCode);
	base.input("OBJ_accountNumber", WFSObjectsDefinition.OBJ_accountNumber, AccountNumber);
	base.input("OBJ_accountName", WFSObjectsDefinition.OBJ_accountName, AccountTitle);
	base.input("OBJ_bankdescription", WFSObjectsDefinition.OBJ_bankdescription,BankDescription);
	base.input("OBJ_bankName", WFSObjectsDefinition.OBJ_bankName, BankName);
	base.input("OBJ_bankBranchName", WFSObjectsDefinition.OBJ_bankBranchName, BranchName);
	base.input("OBJ_bankAddress", WFSObjectsDefinition.OBJ_bankAddress,BankAddress);
	base.input("OBJ_bankTelephone", WFSObjectsDefinition.OBJ_bankTelephone, BankTelephone);
}
	@Then("^User clicks on Save Button1$")
	public void user_clicks_on_Save_Button1() throws Throwable {
		//driver.get().findElement(By.id("mainForm:globalDealerSave")).click();
		base.click("OBJ_globalDealingCompanySave", WFSObjectsDefinition.OBJ_globalDealingCompanySave);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);

}

@Then("^User clicks on Save Button$")
public void user_clicks_on_Save_Button() throws Throwable {
	driver.get().findElement(By.id("mainForm:globalDealerSave")).click();
	//base.click("OBJ_globalDealingCompanySave", WFSObjectsDefinition.OBJ_globalDealingCompanySave);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Dealer SubMenu$")
public void user_clicks_on_Dealer_SubMenu() throws Throwable {
	base.click("OBJ_dealers_SubMenu", WFSObjectsDefinition.OBJ_dealers_SubMenu);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Additional Details$")
public void user_clicks_on_Additional_Details() throws Throwable {
	base.click("OBJ_additionalDetails_Tab", WFSObjectsDefinition.OBJ_additionalDetails_Tab);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User captures Additional Details \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Additional_Details(String CustomerSegment, String DealerClassification, String DealerType, String AuthorisedMainDealerContact, String BusinessUnit) throws Throwable {
	base.select("OBJ_Customer_Segment", WFSObjectsDefinition.OBJ_Customer_Segment, CustomerSegment);
	base.WaitForPageLoad(10);
	base.select("OBJ_Dealer_Classification", WFSObjectsDefinition.OBJ_Dealer_Classification, DealerClassification);
	base.WaitForPageLoad(10);
	base.select("OBJ_Dealer_Type", WFSObjectsDefinition.OBJ_Dealer_Type, DealerType);
	base.WaitForPageLoad(10);
	base.input("OBJ_Authorised_Main_Dealer_Contact", WFSObjectsDefinition.OBJ_Authorised_Main_Dealer_Contact,AuthorisedMainDealerContact);
	base.select("OBJ_Business_Unit", WFSObjectsDefinition.OBJ_Business_Unit, BusinessUnit);
	base.WaitForPageLoad(10);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);

}
@When("^User clicks on Supplier SubMenu$")
public void user_clicks_on_Supplier_SubMenu() throws Throwable {
	base.click("OBJ_Supplier_SubMenu", WFSObjectsDefinition.OBJ_Supplier_SubMenu);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
	
}
@When("^User captures Contact Details2\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Contact_Details2(String ContactType2, String Reference2, String Title2, String FirstName2, String Surname2, String Position2, String Telephone2, String Mobile2, String Email2, String preferedMethodOfContact2) throws Throwable {
	driver.get().findElement(By.xpath("//a[@id='mainForm:contactsFullSet:0:j_id_4g_hiddenlink']")).click();
	   	//WebElement selectElement = driver.get().findElement(By.xpath("//select[@id='mainForm:contactsFullSet:0:contactType']"));
 		//Select selectObject = new Select(selectElement);
	 	//selectObject.selectByVisibleText("Main");
	   	base.WaitForPageLoad(5);
	   	WebElement selectElement = driver.get().findElement(By
				.id("mainForm:contactsFullSet:0:reference"));
		try{
			if(ContactType2.equals("ALTERNATE")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("ALTERNATE");
			}
			else if(ContactType2.equals("Accounts")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Accounts");
			}
			else if(ContactType2.equals("Administration")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Administration");
			}
			else if(ContactType2.equals("GUARANTOR")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("GUARANTOR");;
			}
			else if(ContactType2.equals("Location")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Location");;
			}
			else if(ContactType2.equals("Main")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Main");;
			}
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the ContactType2 " +ContactType2 + " >>> " + e.getMessage());
		}		
	    //driver.get().findElement(By.id("mainForm:contactsFullSet:1:contactType")).sendKeys(ContactType, Keys.ENTER);
        //base.input("OBJ_contactType", WFSObjectsDefinition.OBJ_contactType, ContactType);
		base.input("OBJ_Contactreference", WFSObjectsDefinition.OBJ_Contactreference, Reference2);
		base.input("OBJ_title", WFSObjectsDefinition.OBJ_title, Title2);
		base.input("OBJ_firstName", WFSObjectsDefinition.OBJ_firstName, FirstName2);
		base.input("OBJ_surname", WFSObjectsDefinition.OBJ_surname,Surname2);
		base.input("OBJ_position", WFSObjectsDefinition.OBJ_position, Position2);
		base.input("OBJ_telephoneNo", WFSObjectsDefinition.OBJ_telephoneNo, Telephone2);
		base.input("OBJ_mobileNo", WFSObjectsDefinition.OBJ_mobileNo, Mobile2);
		base.input("OBJ_email", WFSObjectsDefinition.OBJ_email, Email2);
		base.WaitForPageLoad(5);
		WebElement ContactMethod = driver.get().findElement(By
				.id("mainForm:contactsFullSet:0:preferedMethodOfContact"));
		try{
			if(preferedMethodOfContact2.equals("Email")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Email");
			}
			else if(preferedMethodOfContact2.equals("Mobile")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Mobile");
			}
			else if(preferedMethodOfContact2.equals("Post")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Post");
			}
			else if(preferedMethodOfContact2.equals("Telephone")){
				Select selectObject = new Select(ContactMethod);
				selectObject.selectByVisibleText("Telephone");;
			}
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the preferedMethodOfContact2 " +preferedMethodOfContact2 + " >>> " + e.getMessage());
		}		
		//base.select("OBJ_preferedMethodOfContact", WFSObjectsDefinition.OBJ_preferedMethodOfContact, preferedMethodOfContact);
		base.WaitForPageLoad(12);
		}
@When("^User clicks on Add Organisation Reference$")
public void user_clicks_on_Add_Organisation_Reference() throws Throwable {
	base.click("OBJ_addOrganisation_Reference", WFSObjectsDefinition.OBJ_addOrganisation_Reference);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User captures Details \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Details(String OrgReference, String Type, String LinkedOrganisationReference, String Description) throws Throwable {
	base.input("OBJ_Org_reference", WFSObjectsDefinition.OBJ_Org_reference, OrgReference);
	base.select("OBJ_referenceType", WFSObjectsDefinition.OBJ_referenceType, Type);
	base.WaitForPageLoad(5);
	base.select("OBJ_referencingOrg", WFSObjectsDefinition.OBJ_referencingOrg, LinkedOrganisationReference);
	base.WaitForPageLoad(5);
	base.input("OBJ_Org_description", WFSObjectsDefinition.OBJ_Org_description, Description);
	
}
@When("^User captures Details1 \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Details1(String OrgReference1, String Type1, String LinkedOrganisationReference1, String Description1) throws Throwable {
		base.input("OBJ_Org_reference", WFSObjectsDefinition.OBJ_Org_reference, OrgReference1);
		base.select("OBJ_referenceType", WFSObjectsDefinition.OBJ_referenceType, Type1);
		base.WaitForPageLoad(5);
		base.select("OBJ_referencingOrg", WFSObjectsDefinition.OBJ_referencingOrg, LinkedOrganisationReference1);
		base.WaitForPageLoad(5);
		base.input("OBJ_Org_description", WFSObjectsDefinition.OBJ_Org_description, Description1);
}
@Then("^User clicks on Global Supplier Save  Button$")
public void user_clicks_on_global_supplier_save_Button() throws Throwable {
base.click("OBJ_globalSupplierSave", WFSObjectsDefinition.OBJ_globalSupplierSave);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
//////////////////////////////////////////////////////Credit Line////////////////////////////////////////
@When("^User Select organisationTable Column \"([^\"]*)\"$")
public void user_select_organisationTable_Column(String arg1) throws Throwable {
		base.select("OBJ_Dealerslist_Dropdown", WFSObjectsDefinition.OBJ_Dealerslist_Dropdown, "100");
		driver.get().findElement(By.id("apakTableGoNextButton")).click();
		driver.get().findElement(
				By.id("mainForm:organisationTable:63:idColumn"))
				.click();
		//driver.get().findElement(
				//By.id("mainForm:organisationTable:62:idColumn"))
				//.click();
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Edit Button$")
public void user_clicks_on_Edit_Button() throws Throwable {
	base.click("OBJ_amendButton", WFSObjectsDefinition.OBJ_amendButton);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on creditLimitTab$")
public void user_clicks_on_creditLimitTab() throws Throwable {
	base.click("OBJ_creditLimitTab", WFSObjectsDefinition.OBJ_creditLimitTab);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User clicks on Create Credit Limit$")
public void user_clicks_on_Create_Credit_Limit() throws Throwable {
	base.click("OBJ_creditLimit_Create_Button", WFSObjectsDefinition.OBJ_creditLimit_Create_Button);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User Captures Credit Details \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_Credit_Details(String Reference, String Name, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes, String Tags, String Suppliers) throws Throwable {
	base.input("OBJ_creditreference", WFSObjectsDefinition.OBJ_creditreference, Reference);
	base.input("OBJ_name", WFSObjectsDefinition.OBJ_name, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_creditcurrency", WFSObjectsDefinition.OBJ_creditcurrency, Currency);
	base.WaitForPageLoad(5);
	base.input("OBJ_creditlimit", WFSObjectsDefinition.OBJ_creditlimit, Limit);
	base.input("OBJ_startDate", WFSObjectsDefinition.OBJ_startDate, StartDate);
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_endDate", WFSObjectsDefinition.OBJ_endDate, EndDate);
	driver.get().findElement(By.className("ui-datepicker-month")).click();
	WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectYear= new Select(Year);
	selectYear.selectByVisibleText("2025");
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_reviewDate", WFSObjectsDefinition.OBJ_reviewDate, ReviewDate);
	WebElement reviewDateMonth = driver.get().findElement(By.className("ui-datepicker-month"));
	Select selectreviewDateMonth= new Select(reviewDateMonth);
	selectreviewDateMonth.selectByVisibleText("Jun");
	WebElement reviewDateYear =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectreviewDateYear= new Select(reviewDateYear);
	selectreviewDateYear.selectByVisibleText("2025");	
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='30']")).click();
	base.WaitForPageLoad(5);
	driver.get().findElement(By.id("NegativeCreditlineValueYesButton")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-DEMO")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-NEW")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-USED")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-HCV")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();	
	//base.input("OBJ_Facilities", WFSObjectsDefinition.OBJ_Facilities, Facilities);
	//base.input("OBJ_Org_reference", WFSObjectsDefinition.OBJ_Org_reference, AssetTypes);
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:tagsSortedSet-option-PRI")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();	
	driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-HavalSA")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-MahindraSA")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-TATASATest")).click();	
	driver.get().findElement(By.id("mainForm:applyRisk")).click();
	base.WaitForPageLoad(5);
	
}
@Then("^User clicks on Save Changes$")
public void user_clicks_on_Save_Changes() throws Throwable {
	base.click("OBJ_creditLimit_SaveLimit", WFSObjectsDefinition.OBJ_creditLimit_SaveLimit);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
/////////////////////////////////////Credit New Limit/////////////////////////////////////////////////////
@When("^User Captures New Limit \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_New_Limit(String Reference, String Name, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes, String Tags, String Suppliers) throws Throwable {
	base.input("OBJ_creditreference", WFSObjectsDefinition.OBJ_creditreference, Reference);
	base.input("OBJ_name", WFSObjectsDefinition.OBJ_name, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_creditcurrency", WFSObjectsDefinition.OBJ_creditcurrency, Currency);
	base.WaitForPageLoad(5);
	base.input("OBJ_creditlimit", WFSObjectsDefinition.OBJ_creditlimit, Limit);
	base.input("OBJ_startDate", WFSObjectsDefinition.OBJ_startDate, StartDate);
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_endDate", WFSObjectsDefinition.OBJ_endDate, EndDate);
	driver.get().findElement(By.className("ui-datepicker-month")).click();
	WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectYear= new Select(Year);
	selectYear.selectByVisibleText("2025");
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_reviewDate", WFSObjectsDefinition.OBJ_reviewDate, ReviewDate);
	WebElement reviewDateMonth = driver.get().findElement(By.className("ui-datepicker-month"));
	Select selectreviewDateMonth= new Select(reviewDateMonth);
	selectreviewDateMonth.selectByVisibleText("Jun");
	WebElement reviewDateYear =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectreviewDateYear= new Select(reviewDateYear);
	selectreviewDateYear.selectByVisibleText("2025");	
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='30']")).click();
	base.WaitForPageLoad(5);
	driver.get().findElement(By.id("NegativeCreditlineValueYesButton")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-NEW")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();	
	//base.input("OBJ_Facilities", WFSObjectsDefinition.OBJ_Facilities, Facilities);
	//base.input("OBJ_Org_reference", WFSObjectsDefinition.OBJ_Org_reference, AssetTypes);
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:tagsSortedSet-option-PRI")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();	
	driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-MahindraSA")).click();
	driver.get().findElement(By.id("mainForm:applyRisk")).click();
	base.WaitForPageLoad(5);
	
}
///////////////////////////////////////////////////Credit Demo Limit////////////////////////////////////////
@When("^User Captures Demo Limit \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_Demo_Limit(String Reference, String Name, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes, String Tags, String Suppliers) throws Throwable {
	base.input("OBJ_creditreference", WFSObjectsDefinition.OBJ_creditreference, Reference);
	base.input("OBJ_name", WFSObjectsDefinition.OBJ_name, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_creditcurrency", WFSObjectsDefinition.OBJ_creditcurrency, Currency);
	base.WaitForPageLoad(5);
	base.input("OBJ_creditlimit", WFSObjectsDefinition.OBJ_creditlimit, Limit);
	base.input("OBJ_startDate", WFSObjectsDefinition.OBJ_startDate, StartDate);
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_endDate", WFSObjectsDefinition.OBJ_endDate, EndDate);
	driver.get().findElement(By.className("ui-datepicker-month")).click();
	WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectYear= new Select(Year);
	selectYear.selectByVisibleText("2025");
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_reviewDate", WFSObjectsDefinition.OBJ_reviewDate, ReviewDate);
	WebElement reviewDateMonth = driver.get().findElement(By.className("ui-datepicker-month"));
	Select selectreviewDateMonth= new Select(reviewDateMonth);
	selectreviewDateMonth.selectByVisibleText("Jun");
	WebElement reviewDateYear =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectreviewDateYear= new Select(reviewDateYear);
	selectreviewDateYear.selectByVisibleText("2025");	
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='30']")).click();
	base.WaitForPageLoad(5);
	driver.get().findElement(By.id("NegativeCreditlineValueYesButton")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-DEMO")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();	
	//base.input("OBJ_Facilities", WFSObjectsDefinition.OBJ_Facilities, Facilities);
	//base.input("OBJ_Org_reference", WFSObjectsDefinition.OBJ_Org_reference, AssetTypes);
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:tagsSortedSet-option-PRI")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();	
	driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-HavalSA")).click();
	driver.get().findElement(By.id("mainForm:applyRisk")).click();
	base.WaitForPageLoad(5);
	
}
//////////////////////////////////////////////Credit Used Limit/////////////////////////////////////////////////
@When("^User Captures Used Limit \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_Used_Limit(String Reference, String Name, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes, String Tags) throws Throwable {
 	base.input("OBJ_creditreference", WFSObjectsDefinition.OBJ_creditreference, Reference);
	base.input("OBJ_name", WFSObjectsDefinition.OBJ_name, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_creditcurrency", WFSObjectsDefinition.OBJ_creditcurrency, Currency);
	base.WaitForPageLoad(5);
	base.input("OBJ_creditlimit", WFSObjectsDefinition.OBJ_creditlimit, Limit);
	base.input("OBJ_startDate", WFSObjectsDefinition.OBJ_startDate, StartDate);
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_endDate", WFSObjectsDefinition.OBJ_endDate, EndDate);
	driver.get().findElement(By.className("ui-datepicker-month")).click();
	WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectYear= new Select(Year);
	selectYear.selectByVisibleText("2025");
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_reviewDate", WFSObjectsDefinition.OBJ_reviewDate, ReviewDate);
	WebElement reviewDateMonth = driver.get().findElement(By.className("ui-datepicker-month"));
	Select selectreviewDateMonth= new Select(reviewDateMonth);
	selectreviewDateMonth.selectByVisibleText("Jun");
	WebElement reviewDateYear =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectreviewDateYear= new Select(reviewDateYear);
	selectreviewDateYear.selectByVisibleText("2025");	
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='30']")).click();
	base.WaitForPageLoad(5);
	driver.get().findElement(By.id("NegativeCreditlineValueYesButton")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-USED")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();	
	//base.input("OBJ_Facilities", WFSObjectsDefinition.OBJ_Facilities, Facilities);
	//base.input("OBJ_Org_reference", WFSObjectsDefinition.OBJ_Org_reference, AssetTypes);
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:tagsSortedSet-option-PRI")).click();
	driver.get().findElement(By.id("mainForm:assetDiv")).click();	
	driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
	driver.get().findElement(By.id("mainForm:applyRisk")).click();
	base.WaitForPageLoad(5);
	
}
///////////////////////////////////////////////Credit Line PlanLink/////////////////////////////////////
@When("^User clicks on Create Credit Line$")
public void user_clicks_on_Create_Credit_Line() throws Throwable {
	base.click("OBJ_creditLine_Create_Button", WFSObjectsDefinition.OBJ_creditLine_Create_Button);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User Captures Plan Link \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_Plan_Link(String Reference, String Name, String Type, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes, String Tags) throws Throwable {
	 	base.input("OBJ_creditreference", WFSObjectsDefinition.OBJ_creditreference, Reference);
		base.input("OBJ_name", WFSObjectsDefinition.OBJ_name, Name);
		base.WaitForPageLoad(5);
		base.select("OBJ_Type", WFSObjectsDefinition.OBJ_Type, Type);
		base.WaitForPageLoad(5);
		base.select("OBJ_creditcurrency", WFSObjectsDefinition.OBJ_creditcurrency, Currency);
		base.WaitForPageLoad(5);
		base.input("OBJ_creditlimit", WFSObjectsDefinition.OBJ_creditlimit, Limit);
		base.input("OBJ_startDate", WFSObjectsDefinition.OBJ_startDate, StartDate);
		driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
		base.WaitForPageLoad(5);
		base.input("OBJ_endDate", WFSObjectsDefinition.OBJ_endDate, EndDate);
		driver.get().findElement(By.className("ui-datepicker-month")).click();
		WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
		Select selectYear= new Select(Year);
		selectYear.selectByVisibleText("2025");
		driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
		base.WaitForPageLoad(5);
		base.input("OBJ_reviewDate", WFSObjectsDefinition.OBJ_reviewDate, ReviewDate);
		WebElement reviewDateMonth = driver.get().findElement(By.className("ui-datepicker-month"));
		Select selectreviewDateMonth= new Select(reviewDateMonth);
		selectreviewDateMonth.selectByVisibleText("Jun");
		WebElement reviewDateYear =  driver.get().findElement(By.className("ui-datepicker-year"));
		Select selectreviewDateYear= new Select(reviewDateYear);
		selectreviewDateYear.selectByVisibleText("2025");	
		driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='30']")).click();
		base.WaitForPageLoad(5);
		driver.get().findElement(By.id("NegativeCreditlineValueYesButton")).click();
		driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-DEMO")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-NEW")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-USED")).click();
		driver.get().findElement(By.id("mainForm:assetDiv")).click();
		driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-HCV")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
		driver.get().findElement(By.id("mainForm:assetDiv")).click();	
		//base.input("OBJ_Facilities", WFSObjectsDefinition.OBJ_Facilities, Facilities);
		//base.input("OBJ_Org_reference", WFSObjectsDefinition.OBJ_Org_reference, AssetTypes);
		driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
		driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-HavalSA")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-MahindraSA")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-TATASATest")).click();
		driver.get().findElement(By.id("mainForm:applyRisk")).click();
		base.WaitForPageLoad(5);
}
@When("^User clicks on Groups SubMenu$")
public void user_clicks_on_Groups_SubMenu() throws Throwable {
	base.click("OBJ_groups", WFSObjectsDefinition.OBJ_groups);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User clicks on Create Group$")
public void user_clicks_on_Create_Group() throws Throwable {
	base.click("OBJ_createGroup", WFSObjectsDefinition.OBJ_createGroup);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User Captures Group Details \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_Group_Details(String Reference, String Name, String Type, String OrganisationType) throws Throwable {
	base.input("OBJ_creditreference", WFSObjectsDefinition.OBJ_creditreference, Reference);
	base.input("OBJ_descriptiveName", WFSObjectsDefinition.OBJ_descriptiveName, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_type", WFSObjectsDefinition.OBJ_type, Type);
	base.WaitForPageLoad(5);
	base.select("OBJ_organisationType", WFSObjectsDefinition.OBJ_organisationType, OrganisationType);
}
@When("^User Captures Group Details \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_Group_Details(String Reference, String Name, String Type) throws Throwable {
	base.input("OBJ_creditreference", WFSObjectsDefinition.OBJ_creditreference, Reference);
	base.input("OBJ_descriptiveName", WFSObjectsDefinition.OBJ_descriptiveName, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_type", WFSObjectsDefinition.OBJ_type, Type);
	base.WaitForPageLoad(5);
}
@When("^User clicks on edit member$")
	public void user_clicks_on_edit_member() throws Throwable {
		base.click("OBJ_editMembers_Button", WFSObjectsDefinition.OBJ_editMembers_Button);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		
}
@When("^User select Pagesize Drop down$")
public void user_select_Pagesize_Drop_down() throws Throwable {
	WebElement selectElement = driver.get().findElement(By
			.id("mainForm:organisationSelectionTable:pageSizeSelection"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("100");
}
@When("^Clicks on Organisation IdColumn \"([^\"]*)\"$")
public void clicks_on_Organisation_IdColumn(String arg1) throws Throwable {
	driver.get().findElement(
			By.id("mainForm:organisationSelectionTable:30:idColumn"))
			.click();
		}
@When("^Clicks on Supplier IdColumn \"([^\"]*)\"$")
public void clicks_on_Supplier_IdColumn(String arg1) throws Throwable {
	driver.get().findElement(
			By.id("mainForm:organisationSelectionTable:27:idColumn"))
			.click();
}
@And("^User clicks on Accept$")
public void user_clicks_on_accept() throws Throwable {
base.click("OBJ_accept", WFSObjectsDefinition.OBJ_accept);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@Then("^User clicks on Save Changes Button\\.$")
public void user_clicks_on_Save_Changes_Button() throws Throwable {
base.click("OBJ_Save", WFSObjectsDefinition.OBJ_Save);
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User clicks on Create With Wizard Button$")
public void user_clicks_on_Create_With_Wizard_Button() throws Throwable {
	base.click("OBJ_createByWizard_Button", WFSObjectsDefinition.OBJ_createByWizard_Button);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User Captures Basic Details \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_Basic_Details(String Region, String Currencies, String CompanyReference, String CompanyName, String TradingAs, String CompanyRegNo, String VATNumber) throws Throwable {
	base.select("OBJ_REGION_0", WFSObjectsDefinition.OBJ_REGION_0, Region);
	JavascriptExecutor js = (JavascriptExecutor) driver;
	WebElement currencyDropdown = driver.get().findElement(By.xpath("//tbody/tr[2]/td[2]/span[1]/button[1]/span[1]"));
	js.executeScript("arguments[0].scrollIntoView(true);", currencyDropdown);
	currencyDropdown.click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:CURRENCIES_1-option-ZAR")).click();
	driver.get().findElement(By.id("main")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_COMPANY_REFERENCE_2", WFSObjectsDefinition.OBJ_COMPANY_REFERENCE_2, CompanyReference);
	base.WaitForPageLoad(5);
	base.input("OBJ_COMPANY_NAME_3", WFSObjectsDefinition.OBJ_COMPANY_NAME_3, CompanyName);
	base.WaitForPageLoad(5);
	base.input("OBJ_TRADING_AS_4", WFSObjectsDefinition.OBJ_TRADING_AS_4, TradingAs);
	base.WaitForPageLoad(5);
	base.input("OBJ_COMPANY_REG_NO_5", WFSObjectsDefinition.OBJ_COMPANY_REG_NO_5, CompanyRegNo);
	base.WaitForPageLoad(5);
	base.input("OBJ_VAT_NUMBER_6", WFSObjectsDefinition.OBJ_VAT_NUMBER_6, VATNumber);
	base.WaitForPageLoad(5);
	driver.get().findElement(By.id("mainForm:button-0")).click();
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User captures Contact Data\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Contact_Data(String Title, String FirstName, String Surname, String Position, String Telephone, String Mobile, String Email, String Street, String Locality, String Town, String County, String PostCode, String Country) throws Throwable {
	base.input("OBJ_TITLE_0_0", WFSObjectsDefinition.OBJ_TITLE_0_0, Title);
	base.input("OBJ_FIRST_NAME_1_0", WFSObjectsDefinition.OBJ_FIRST_NAME_1_0, FirstName);
	base.input("OBJ_SURNAME_2_0", WFSObjectsDefinition.OBJ_SURNAME_2_0, Surname);
	base.input("OBJ_POSITION_3_0", WFSObjectsDefinition.OBJ_POSITION_3_0,Position);
	base.input("OBJ_TELEPHONE_4_0", WFSObjectsDefinition.OBJ_TELEPHONE_4_0, Telephone);
	base.input("OBJ_MOBILE_5_0", WFSObjectsDefinition.OBJ_MOBILE_5_0, Mobile);
	base.input("OBJ_EMAIL_7_0", WFSObjectsDefinition.OBJ_EMAIL_7_0, Email);
	base.input("OBJ_STREET_8_0", WFSObjectsDefinition.OBJ_STREET_8_0, Street);
	base.input("OBJ_LOCALITY_9_0", WFSObjectsDefinition.OBJ_LOCALITY_9_0, Locality);
	base.input("OBJ_TOWN_10_0", WFSObjectsDefinition.OBJ_TOWN_10_0, Town);
	base.input("OBJ_COUNTY_11_0", WFSObjectsDefinition.OBJ_COUNTY_11_0, County);
	base.input("OBJ_POST_CODE_12_0", WFSObjectsDefinition.OBJ_POST_CODE_12_0,PostCode);
	base.input("OBJ_COUNTRY_13_0", WFSObjectsDefinition.OBJ_COUNTRY_13_0, Country);
	base.WaitForPageLoad(5);
	driver.get().findElement(By.id("mainForm:button-2")).click();
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^User captures Bank Data \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Bank_Data(String SortCode, String AccountNumber, String BankName, String AccountReference, String AccountName, String ProcessingReference, String ProcessingReferenceType) throws Throwable {
	base.input("OBJ_SORT_CODE_0_0", WFSObjectsDefinition.OBJ_SORT_CODE_0_0, SortCode);
	base.input("OBJ_ACCOUNT_NUMBER_1_0", WFSObjectsDefinition.OBJ_ACCOUNT_NUMBER_1_0, AccountNumber);
	base.input("OBJ_BANK_NAME_2_0", WFSObjectsDefinition.OBJ_BANK_NAME_2_0, BankName);
	base.input("OBJ_ACCOUNT_REFERENCE_3_0", WFSObjectsDefinition.OBJ_ACCOUNT_REFERENCE_3_0,AccountReference);
	base.input("OBJ_ACCOUNT_NAME_4_0", WFSObjectsDefinition.OBJ_ACCOUNT_NAME_4_0, AccountName);
	base.input("OBJ_PROCESSING_REFERENCE_5_0", WFSObjectsDefinition.OBJ_PROCESSING_REFERENCE_5_0, ProcessingReference);
	base.input("OBJ_PROCESSING_REFERENCE_TYPE_6_0", WFSObjectsDefinition.OBJ_PROCESSING_REFERENCE_TYPE_6_0, ProcessingReferenceType);
	base.WaitForPageLoad(5);
	base.click("OBJ_Skip_button", WFSObjectsDefinition.OBJ_Skip_button);
	driver.get().findElement(By.id("mainForm:button-1")).click();
	driver.get().findElement(By.id("mainForm:button-2")).click(); 
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@Then("^User clicks confirms on Apply Button$")
public void user_clicks_confirms_on_Apply_Button() throws Throwable {
base.WaitForPageLoad(5);
driver.get().findElement(By.id("mainForm:button-1")).click();
base.click("OBJ_button_1_Next", WFSObjectsDefinition.OBJ_button_1_Next);
//driver.get().findElement(By.xpath("//input[@id='mainForm:button-1']")).click();
//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
////////////////////////////////////////////////////Maintain Credit Top Limit//////////////////////////////////////////
@When("^User clicks on Credit Limit	Top Overview$")
public void user_clicks_on_Credit_Limit_top_Overview() throws Throwable {
base.click("OBJ_creditlimit_Top_Overview", WFSObjectsDefinition.OBJ_creditlimit_Top_Overview);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);

}

@When("^User Captures New Top Limit\"([^\"]*)\"$")
public void user_Captures_New_Top_Limit(String Limit) throws Throwable {
base.input("OBJ_creditlimit", WFSObjectsDefinition.OBJ_creditlimit, Limit);
driver.get().findElement(By.id("NegativeCreditlineValueYesButton")).click();
base.WaitForPageLoad(5);
}
@When("^User clicks on Credit Line Edit Button$")
public void user_clicks_on_credit_line_Edit_Button() throws Throwable {
	base.click("OBJ_creditLine_Edit_Button", WFSObjectsDefinition.OBJ_creditLine_Edit_Button);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

}
