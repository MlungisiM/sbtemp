package stepDefinitions;

import pages.pageObjects;
import io.cucumber.java.en.Given;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import common.base;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utility.UserDefinedException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

public class ConfigPlatinumData extends base {

/////////////////////////////////////////////////////////////////////////Add Financial Plan from Administration///////////////////////////////////////

@Given("^User navigates to Administration1$")
	public void user_navigates_to_Administration1() throws Throwable {
	base.click("OBJ_Administration_Menu", pageObjects.OBJ_Administration_Menu);
	}
	
@When("^User clicks on Finance Plans$")
public void user_clicks_on_Finance_Plans() throws Throwable {
base.click("OBJ_finance_Plans_SubMenu", pageObjects.OBJ_finance_Plans_SubMenu);
}
@And("^User clicks on Create Button$")
public void FFuser_clicks_on_Create_Button() throws Throwable {
base.click("OBJ_Create_Button", pageObjects.OBJ_Create_Button);
}
@And("^User clicks on FinancePlanSelection (.*)$")
public void user_clicks_on_FinancePlanSelection(String FPS) throws Throwable {
	base.WaitForPageLoad(5);
	try {
		if (FPS.equals("NEW_WHOLESALE")) {
			base.click("OBJ_FPS_New", pageObjects.OBJ_FPS_New);
		} else if (FPS.equals("DEMO_WHOLESALE")) {
			base.click("OBJ_FPS_Demo", pageObjects.OBJ_FPS_Demo);
		} else if (FPS.equals("LIGHT_COMMERCIAL_WHOLESALE")) {
			base.click("OBJ_FPS_LCV", pageObjects.OBJ_FPS_LCV);
		} else if (FPS.equals("COURTESY_WHOLESALE")) {
			base.click("OBJ_FPS_Courtesy", pageObjects.OBJ_FPS_Courtesy);
		} else if (FPS.equals("USED_WHOLESALE")) {
			getWait().until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='USED_WHOLESALE']")));
			base.click("OBJ_FPS_Used", pageObjects.OBJ_FPS_Used);
		}
	} catch (Exception e) {
		throw new UserDefinedException("<<< Not able to select the Financial Plan Selection " + FPS + " >>> " + e.getMessage());
	}
}

	@And("^User clicks select")
	public void user_clicks_select() throws Throwable {
		base.WaitForPageLoad(5);
		base.click("OBJ_Select_Button", pageObjects.OBJ_Select_Button);
	}

@And("^User captures Reference$")
public void user_captures_Reference() throws Throwable {
	WaitForPageLoad(10);
base.input("OBJ_reference", pageObjects.OBJ_reference, generateRandomSupplier());

}
@When("^User captures description(.*)$") 
public void user_captures_description(String description) throws Throwable {		
base.input("OBJ_description", pageObjects.OBJ_description, description);
//base.captureEvidence(CurrentScenario);
}
@And("^User Select Supplier Group(.*)$")
public void user_select_Supplier_Group(String SupplierGroup) throws Throwable {	
	WebElement selectElement = driver.get().findElement(
	By.id("mainForm:supplierGroup"));
	Select selectObject = new Select(selectElement);
selectObject.selectByVisibleText("TATA_GROUP");
//base.select("OBJ_supplier_Group", pageObjects.OBJ_supplier_Group,SupplierGroup);
//base.captureEvidence(CurrentScenario);
}
@When("^User Select Asset TypeHCV$")
public void user_Select_Asset_TypeHCV() throws Throwable {
	WebElement selectElement = driver.get().findElement(
	By.id("mainForm:assetType"));
	Select selectObject = new Select(selectElement);
selectObject.selectByVisibleText("HCV");
//base.select("OBJ_PlanAvailabilityType", pageObjects.OBJ_PlanAvailabilityType,AssetType);
//base.captureEvidence(CurrentScenario);
}
@When("User Select Asset TypeLCV")
public void user_select_asset_type_lcv() throws Throwable {
	{
		WebElement selectElement = driver.get().findElement(
				By.id("mainForm:assetType"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("LCV");
//base.select("OBJ_PlanAvailabilityType", pageObjects.OBJ_PlanAvailabilityType,AssetType);
//base.captureEvidence(CurrentScenario);}
	}
}
@When("User Select Facility NEW")
public void user_selects_Facility_new() throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("NEW");
	//base.captureEvidence(CurrentScenario);
}
@When("^User Select FacilityDEMO$")
public void user_Select_FacilityDEMO() throws Throwable {
 	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("DEMO");
	//base.captureEvidence(CurrentScenario);
	
}
@When("^User Select FacilityLIGHT_COMMERCIAL$")
public void user_Select_FacilityLIGHT_COMMERCIAL() throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("LIGHT_COMMERCIAL");
	//base.captureEvidence(CurrentScenario);
	
}
@When("^User Select Facility COURTESY$")
public void user_Select_Facility_COURTESY() throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("COURTESY");
	//base.captureEvidence(CurrentScenario);
}
@When("^User Select FacilityUSED$")
public void user_Select_FacilityUSED() throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:facility"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("USED");
	//base.captureEvidence(CurrentScenario);
}
/*@And("^User Select Currency(.*)$")
public void user_select_Currency(String Currency) throws Throwable {	
base.select("OBJ_currency", pageObjects.OBJ_currency,Currency);
//base.captureEvidence(CurrentScenario);*/

@And("^User Select term Type(.*)$")
public void user_select_term_Type(String termType) throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:termType"));
			Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("Schedule");
//base.select("OBJ_termType", pageObjects.OBJ_termType,termType);
//base.captureEvidence(CurrentScenario);
}
@And("^User Select Availability To Dealers(.*)$")
public void user_select_Availability_To_Dealers(String termType) throws Throwable {
	WebElement selectElement = driver.get().findElement(
			By.id("mainForm:dealerPlanAvailabilityType"));
			Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("Restricted");
//base.select("OBJ_termType", pageObjects.OBJ_termType,termType);
//base.captureEvidence(CurrentScenario);
}
@And("^User Select Business Process Permissions(.*)$")
public void user_select_Business_Process_Permissions(String BusinessProcessPermissions) throws Throwable {
    try {
        if (BusinessProcessPermissions.equalsIgnoreCase("Revision 1: New & Demo Asset Permissions")) {
            base.select("businessProcessPermissions_dropdown", pageObjects.businessProcessPermissions_dropdown, "Revision 1: New & Demo Asset Permissions");
        } else if (BusinessProcessPermissions.equalsIgnoreCase("Revision 1: Used Asset Permissions")) {
            base.select("businessProcessPermissions_dropdown", pageObjects.businessProcessPermissions_dropdown, "Revision 1: Used Asset Permissions");
        }
    }
    catch (Exception e) {
        log.error(e.getMessage());

    }
}
@And("^User Select document Production(.*)$")
public void user_select_document_Production(String documentProduction) throws Throwable {
driver.get().findElement(By.id("mainForm:documentProduction")).sendKeys(documentProduction, Keys.ENTER);
//base.select("OBJ_documentProduction", pageObjects.OBJ_documentProduction,documentProduction);
}
@When("^User clicks on Add Invoice Button$")
public void user_clicks_on_Add_Invoice_Button() throws Throwable {
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:addInvoiceButton")).click();
				return true;
			});
//base.click("OBJ_addInvoiceButton", pageObjects.OBJ_addInvoiceButton);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks Select Invoice table$")
public void user_clicks_Select_Invoice_table() throws Throwable {
base.click("OBJ_invoiceTableplanItem", pageObjects.FinanceTermsSelect_button);
base.click("OBJ_InvoiceeditButton", pageObjects.OBJ_InvoiceeditButton);
base.click("OBJ_applyButton", pageObjects.OBJ_applyButton);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Add Interest Item Button$")
public void user_clicks_on_Add_Interest_Item_Button() throws Throwable {
base.click("OBJ_addInterestItemButton", pageObjects.OBJ_addInterestItemButton);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Select Interest Table$")
public void user_clicks_on_Select_Interest_Table() throws Throwable {
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:interestItemTableplanItem:0:innerItemTable:0:selectItem")).click();
				return true;
			});
//base.click("OBJ_interestItemTableplanItem", pageObjects.OBJ_interest//ItemTableplanItem);
//base.captureEvidence(CurrentScenario);
}
@And("^User Select chargingProfile(.*)$")
public void user_select_chargingProfile(String chargingProfile) throws Throwable {
base.click("OBJ_InteresteditButton", pageObjects.OBJ_InteresteditButton);
driver.get().findElement(By.id("mainForm:chargingProfile")).sendKeys(chargingProfile, Keys.ENTER);

	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:applyButton")).click();
				return true;
			});
//base.click("OBJ_applyButton", pageObjects.OBJ_applyButton);
//base.select("OBJ_documentProduction", pageObjects.OBJ_documentProduction,documentProduction);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Add Main Item Button$")
public void user_clicks_on_Add_Main_Item_Button() throws Throwable {
base.click("OBJ_addMainItemButton", pageObjects.OBJ_addMainItemButton);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks Select Main Item Table$")
public void user_clicks_Select_Main_Item_Table() throws Throwable {
base.click("OBJ_mainItemTableplanItem", pageObjects.OBJ_mainItemTableplanItem);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks Select Main Item Table1$")
public void user_clicks_Select_Main_Item_Table1() throws Throwable {
base.click("OBJ_mainItemTableplanItem1", pageObjects.OBJ_mainItemTableplanItem1);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks Used Commercial$")
public void user_clicks_Used_Commercial() throws Throwable {
	driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
base.click("OBJ_mainItemTableplanItem1", pageObjects.OBJ_mainItemTableplanItem1);
}
@When("^User Selects ItemTableplans \"([^\"]*)\" \"([^\"]*)\" \"([^\"]*)\"\"([^\"]*)\"$")
public void user_Selects_ItemTableplans(String arg1, String arg2, String arg3, String arg4) throws Throwable {
//base.click("OBJ_ItemTableplan_editButton", pageObjects.OBJ_ItemTableplan_editButton);
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:mainItemTableplanItem:0:editButton")).click();
				return true;
			});

	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:businessRules")).sendKeys(arg1, Keys.ENTER);
				return true;
			});

	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:interestItemHolder")).sendKeys(arg2, Keys.ENTER);
				return true;
			});

	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:scheduleProfile_collectionNett")).sendKeys(arg3, Keys.ENTER);
				return true;
			});

	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:scheduleProfile_collectionTax")).sendKeys(arg4, Keys.ENTER);
				return true;
			});

	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:applyButton")).click();
				return true;
			});
//base.click("OBJ_applyButton", pageObjects.OBJ_applyButton);
//base.select("OBJ_documentProduction", pageObjects.OBJ_documentProduction,documentProduction);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Add Document Setting$")
public void user_clicks_on_Add_Document_Setting() throws Throwable {
	int attempts=0;
while(!driver.get().findElement(By.id("mainForm:addDocumentSettingsButton")).isSelected() && attempts<5){
	try {
	base.click("OBJ_addDocumentSettingsButton", pageObjects.OBJ_addDocumentSettingsButton);
	break;
}
	catch(Exception e) {
	System.out.println("Error: "+e.getMessage());
		log.error("Error occured whilst clicking on Add Document Setting "+e.getMessage());
	}

}
attempts++;
}
@When("^User clicks Add Button$")
public void user_clicks_Add_Button() throws Throwable {
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:addButton")).click();
				return true;
			});
//base.click("OBJ_addButton", pageObjects.OBJ_addButton);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Invoice$")
public void user_clicks_on_FinanceTerms() throws Throwable {
	Thread.sleep(5000);

	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:addInvoiceButton")).click();
				return true;
			});
//base.click("OBJ_Invoice", pageObjects.OBJ_Invoice);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Apply Document changes$")
public void user_clicks_on_Apply_Document_changes() throws Throwable {
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:applyDocumentChanges")).click();
				return true;
			});
//base.click("OBJ_applyDocumentChanges", pageObjects.OBJ_applyDocumentChanges);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks Apply$")
public void user_clicks_Apply() throws Throwable {
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:applyButton")).click();
				return true;
			});
//base.click("OBJ_applyButton", pageObjects.OBJ_applyButton);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on add Additional Item Button$")
public void user_clicks_on_add_Additional_Item_Button() throws Throwable {
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:addAdditionalItemButton")).click();
				return true;
			});
	//base.click("OBJ_addAdditionalItemButton", pageObjects.OBJ_addAdditionalItemButton);
//base.captureEvidence(CurrentScenario);
}

	@When("^User selects Initial Document Fee Passenger Service Fee$")
	public void User_selects_Initial_Document_Fee_Passenger_Service_Fee() throws Throwable {
		new WebDriverWait(driver.get(), Duration.ofSeconds(30))
				.ignoring(StaleElementReferenceException.class)
				.until((WebDriver d) -> {
					d.findElement(By.id("mainForm:additionalItemTableplanItem:0:innerItemTable:3:selectItem")).click();
					return true;
				});

	}

	@When("^User selects Biker Service Fee$")
	public void User_selects_Biker_Service_Fee() throws Throwable {
		new WebDriverWait(driver.get(), Duration.ofSeconds(30))
				.ignoring(StaleElementReferenceException.class)
				.until((WebDriver d) -> {
					d.findElement(By.id("mainForm:additionalItemTableplanItem:1:innerItemTable:5:selectItem")).click();
					return true;
				});

	}

@When("^User clicks on additional Item Table$")
public void user_clicks_on_additional_Item_Table() throws Throwable {
base.click("OBJ_additionalItemTableplanItem", pageObjects.OBJ_additionalItemTableplanItem);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on innerItemTable1$")
public void user_clicks_on_innerItemTable1() throws Throwable {
base.click("OBJ_innerItemTable1", pageObjects.OBJ_innerItemTable1);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Commercial Service Fee$")
public void user_clicks_on_Commercial_Service_Fee() throws Throwable {
base.click("OBJ_innerItemTable2", pageObjects.OBJ_innerItemTable2);
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id(pageObjects.OBJ_ItemTableplan_editButton)).click();
				return true;
			});
//base.click("OBJ_ItemTableplan_editButton", pageObjects.OBJ_ItemTableplan_editButton);
base.click("OBJ_applyButton", pageObjects.OBJ_applyButton);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on innerItemTable2$")
public void user_clicks_on_innerItemTable2() throws Throwable {
base.click("OBJ_innerItemTable2", pageObjects.OBJ_innerItemTable2);
base.click("OBJ_ItemTableplan_editButton", pageObjects.OBJ_ItemTableplan_editButton);
base.click("OBJ_applyButton", pageObjects.OBJ_applyButton);
//base.captureEvidence(CurrentScenario);

}
@When("^User clicks on innerItemTable6$")
public void user_clicks_on_innerItemTable6() throws Throwable {
base.click("OBJ_innerItemTable6", pageObjects.OBJ_innerItemTable6);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Conversion_Fees$")
public void user_clicks_on_Conversion_Fees() throws Throwable {
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:additionalItemTableplanItem:1:innerItemTable:6:selectItem")).click();
				return true;
			});
	//base.click("OBJ_innerItemTable6", pageObjects.OBJ_innerItemTable6);
//base.captureEvidence(CurrentScenario);
}
@And("^User clicks on Update Button$")
public void user_clicks_on_Update_Button() throws Throwable {
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:updateButton")).click();
				return true;
			});
}

	@And("^User checks if the FP was saved successfully$")
	public void User_checks_if_the_FP_was_saved_successfully() throws Throwable {
		Thread.sleep(5000);
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:MessageText")).isDisplayed());
	}

///////////////////////////////////////////////////////Add Dealing Company Details from Administration///////////////////////////////////////
@Given("^User navigates to Administration2$")
public void user_navigates_to_Administration2() throws Throwable {
base.click("OBJ_Administration_Menu", pageObjects.OBJ_Administration_Menu);
}
@When("^User clicks on Dealing Companies SubMenu$")
public void user_clicks_on_Dealing_Companies_SubMenu() throws Throwable {
base.click("OBJ_Dealing_Companies_SubMenu", pageObjects.OBJ_Dealing_Companies_SubMenu);
}

@When("User Captures Main Details {string}{string}{string}{string}{string}{string}{string}")
public void user_Captures_Main_Details(String VATNumber, String Branding, String InvoiceLanguage, String CompanyName, String TradinAs, String CompanyRegNo, String Region) throws Throwable {
    base.input("OBJ_Generalreference", pageObjects.OBJ_Generalreference, generateRandomSupplier());
	base.input("OBJ_companyVATNumber", pageObjects.OBJ_companyVATNumber, VATNumber);
	driver.get().findElement(By.id("mainForm:branding")).sendKeys(Branding, Keys.ENTER);
	//base.input("OBJ_branding", pageObjects.OBJ_branding, Branding);
	//base.input("OBJ_invoiceLanguage", pageObjects.OBJ_invoiceLanguage, InvoiceLanguage);
	base.input("OBJ_companyName", pageObjects.OBJ_companyName,CompanyName);
	base.input("OBJ_tradingName", pageObjects.OBJ_tradingName, TradinAs);
	base.input("OBJ_companyRegistrationNumber", pageObjects.OBJ_companyRegistrationNumber, CompanyRegNo);
	driver.get().findElement(By.id("mainForm:region")).sendKeys(Region, Keys.ENTER);
	//base.input("OBJ_region", pageObjects.OBJ_region, Region);
}
@When("^User captures Contact Details1\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Contact_Details1(String ContactType1, String Title1, String FirstName1, String Surname1, String Position1, String Telephone1, String Mobile1, String Email1, String preferedMethodOfContact1) throws Throwable {

	   	base.WaitForPageLoad(5);

		try{
			driver.get().findElement(By.id("mainForm:contactsFullSet:0:j_id_4j_hiddenlink")).click();
			driver.get().findElement(By.xpath("//*[@id=\"mainForm:contactsFullSet:0:contactType\"]")).click();
			Select objSelect =new Select(driver.get().findElement(By.id("mainForm:contactsFullSet:0:contactType")));

			if(ContactType1.equals("ALTERNATE")){

				objSelect.selectByVisibleText("ALTERNATE");
			}
			else if(ContactType1.equals("Accounts")){

				objSelect.selectByVisibleText("Accounts");
			}
			else if(ContactType1.equals("Administration")){

				objSelect.selectByVisibleText("Administration");
			}
			else if(ContactType1.equals("GUARANTOR")){

				objSelect.selectByVisibleText("GUARANTOR");
			}
			else if(ContactType1.equals("Location")){

				objSelect.selectByVisibleText("Location");
			}
			else if(ContactType1.equals("Main")){

				objSelect.selectByVisibleText("Main");
			}
		base.WaitForPageLoad(5);

		}catch (Exception e){

			System.out.println(e.getMessage());
			log.error(e.getMessage());
		}		
		base.click("SupplierContact_PlusIcon", pageObjects.SupplierContact_PlusIcon);
		base.input("OBJ_Contactreference", pageObjects.OBJ_Contactreference, generateRegNumber());
		base.input("OBJ_title", pageObjects.OBJ_title, Title1);
		base.input("OBJ_firstName", pageObjects.OBJ_firstName, FirstName1);
		base.input("OBJ_surname", pageObjects.OBJ_surname,Surname1);
		base.input("OBJ_position", pageObjects.OBJ_position, Position1);
		base.input("OBJ_telephoneNo", pageObjects.OBJ_telephoneNo, Telephone1);
		base.input("OBJ_mobileNo", pageObjects.OBJ_mobileNo, Mobile1);
		base.input("OBJ_email", pageObjects.OBJ_email, Email1);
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
		//base.captureEvidence(CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the preferedMethodOfContact1 " +preferedMethodOfContact1 + " >>> " + e.getMessage());
		}		
		//base.select("OBJ_preferedMethodOfContact", pageObjects.OBJ_preferedMethodOfContact, preferedMethodOfContact);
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
		//base.captureEvidence(CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the ContactType " +ContactType + " >>> " + e.getMessage());
		}		
	    //driver.get().findElement(By.id("mainForm:contactsFullSet:1:contactType")).sendKeys(ContactType, Keys.ENTER);
        //base.input("OBJ_contactType", pageObjects.OBJ_contactType, ContactType);
		base.input("OBJ_Contactreference", pageObjects.OBJ_Contactreference, Reference);
		base.input("OBJ_title", pageObjects.OBJ_title, Title);
		base.input("OBJ_firstName", pageObjects.OBJ_firstName, FirstName);
		base.input("OBJ_surname", pageObjects.OBJ_surname,Surname);
		base.input("OBJ_position", pageObjects.OBJ_position, Position);
		base.input("OBJ_telephoneNo", pageObjects.OBJ_telephoneNo, Telephone);
		base.input("OBJ_mobileNo", pageObjects.OBJ_mobileNo, Mobile);
		base.input("OBJ_email", pageObjects.OBJ_email, Email);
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
		//base.captureEvidence(CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the preferedMethodOfContact " +preferedMethodOfContact + " >>> " + e.getMessage());
		}		
		//base.select("OBJ_preferedMethodOfContact", pageObjects.OBJ_preferedMethodOfContact, preferedMethodOfContact);
		base.WaitForPageLoad(12);
		}
@When("^User captures Location Details\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Location_Details(String LocationName, String Street, String Locality, String Town, String Postcode, String Country) throws Throwable {
	base.input("OBJ_address_reference", pageObjects.OBJ_address_reference, generateUsername());
	base.input("OBJ_address_locationName", pageObjects.OBJ_address_locationName, LocationName);
	driver.get().findElement(By.id("mainForm:contactsFullSet:0:address_defaultLocation")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_address_addressLine1", pageObjects.OBJ_address_addressLine1, Street);
	base.input("OBJ_address_addressLine2", pageObjects.OBJ_address_addressLine2, Locality);
	base.input("OBJ_address_addressLine3", pageObjects.OBJ_address_addressLine3,Town);
	base.input("OBJ_address_postcode", pageObjects.OBJ_address_postcode, Postcode);
	base.input("OBJ_address_country", pageObjects.OBJ_address_country, Country);
	}
@When("^User clicks on Settings$")
public void user_clicks_on_Settings() throws Throwable {
base.click("OBJ_settingsTab_anchor", pageObjects.OBJ_settingsTab_anchor);
base.click("OBJ_settingsGeneralTab_anchor", pageObjects.OBJ_settingsGeneralTab_anchor);

}
@When("^User clicks on Payment Methods$")
public void user_clicks_on_Payment_Methods() throws Throwable {
base.click("OBJ_paymentMethodTab_anchor", pageObjects.OBJ_paymentMethodTab_anchor);
//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Add Payment Method$")
public void user_clicks_on_Add_Payment_Method() throws Throwable {
 base.click("OBJ_addPaymentMethod", pageObjects.OBJ_addPaymentMethod);
//base.captureEvidence(CurrentScenario);
}
@When("^User captures Payment Method \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Payment_Method(String methodReference, String debitCreditType, String interfaceType, String paymentMethodApprovalType, String paymentSplitter) throws Throwable {
	base.input("OBJ_methodReference", pageObjects.OBJ_methodReference, methodReference);
	base.select("OBJ_debitCreditType", pageObjects.OBJ_debitCreditType, debitCreditType);
	base.select("OBJ_interfaceType", pageObjects.OBJ_interfaceType, interfaceType);
	base.select("OBJ_paymentMethodApprovalType", pageObjects.OBJ_paymentMethodApprovalType, paymentMethodApprovalType);
	base.select("OBJ_paymentSplitter", pageObjects.OBJ_paymentSplitter, paymentSplitter);
	driver.get().findElement(By.id("mainForm:applyPaymentMethodChanges")).click();
	base.WaitForPageLoad(10);
}

@When("^User captures Payment Methods \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Payment_Methods(String arg1, String arg2, String arg3, String arg4, String arg5, String arg6, String arg7, String arg8) throws Throwable {
	base.select("OBJ_dealerDebitPaymentMethod", pageObjects.OBJ_dealerDebitPaymentMethod, arg1);
	base.WaitForPageLoad(10);
	base.select("OBJ_supplierDebitPaymentMethod", pageObjects.OBJ_supplierDebitPaymentMethod, arg2);
	base.WaitForPageLoad(10);
	base.select("OBJ_thirdPartyDebitPaymentMethod", pageObjects.OBJ_thirdPartyDebitPaymentMethod, arg3);
	base.WaitForPageLoad(10);
	base.select("customerDebitPaymentMethod", pageObjects.customerDebitPaymentMethod, arg4);
	base.WaitForPageLoad(10);
	base.select("OBJ_dealerCreditPaymentMethod", pageObjects.OBJ_dealerCreditPaymentMethod, arg5);
	base.WaitForPageLoad(10);
	base.select("OBJ_supplierCreditPaymentMethod", pageObjects.OBJ_supplierCreditPaymentMethod, arg6);
	base.WaitForPageLoad(10);
	base.select("OBJ_thirdPartyCreditPaymentMethod", pageObjects.OBJ_thirdPartyCreditPaymentMethod, arg7);
	base.WaitForPageLoad(10);
	base.select("OBJ_customerCreditPaymentMethod", pageObjects.OBJ_customerCreditPaymentMethod, arg8);
	base.WaitForPageLoad(10);
}
@When("^User clicks on Organisation Default Settings$")
public void user_clicks_on_Organisation_Default_Settings() throws Throwable {
	base.click("defaultPaymentMethodsSubTab_anchor", pageObjects.defaultPaymentMethodsSubTab_anchor);
	//base.captureEvidence(CurrentScenario);
}
@When("^User clicks on Bank Account Tab$")
public void user_clicks_on_Bank_Account_Tab() throws Throwable {
	base.WaitForPageLoad(10);
	base.click("DealerBankAccount_tab", pageObjects.DealerBankAccount_tab);
}

@When("^User clicks on Add Bank Account$")
public void user_clicks_on_Add_Bank_Account() throws Throwable {
	base.click("OBJ_addBankAccount", pageObjects.OBJ_addBankAccount);

}

	@When("^User expands bank account 1$")
	public void user_expands_bank_account_1() throws Throwable {
		new WebDriverWait(driver.get(), Duration.ofSeconds(30))
				.ignoring(StaleElementReferenceException.class)
				.until((WebDriver d) -> {
					d.findElement(By.id("mainForm:contactsFullSet:0:j_id_4g_hiddenlink")).click();
					return true;
				});
		//base.click("SuppliersContact_PlusIcon", pageObjects.SuppliersContact_PlusIcon);
	}

@When("^User captures Bank Account \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Bank_Account(String BankAccountType, String SortCode, String AccountNumber, String AccountTitle, String BankDescription, String BankName, String BranchName, String BankAddress, String BankTelephone) throws Throwable {
	try {
		WebElement AccountType = driver.get().findElement(By
				.id("mainForm:bankAccountsSet:0:bankAccountType"));

		if (AccountType.equals("Normal")) {
			Select selectObject = new Select(AccountType);
			selectObject.selectByVisibleText("Normal");
		} else if (AccountType.equals("External")) {
			Select selectObject = new Select(AccountType);
			selectObject.selectByVisibleText("External");
		}
		base.input("OBJ_Bank_reference", pageObjects.OBJ_Bank_reference, generateRegNumber());
		base.input("OBJ_bankSortCode", pageObjects.OBJ_bankSortCode, SortCode);
		base.input("OBJ_accountNumber", pageObjects.OBJ_accountNumber, AccountNumber);
		base.input("OBJ_accountName", pageObjects.OBJ_accountName, AccountTitle);
		base.input("OBJ_bankdescription", pageObjects.OBJ_bankdescription, BankDescription);
		base.input("OBJ_bankName", pageObjects.OBJ_bankName, BankName);
		base.input("OBJ_bankBranchName", pageObjects.OBJ_bankBranchName, BranchName);
		base.input("OBJ_bankAddress", pageObjects.OBJ_bankAddress, BankAddress);
		base.input("OBJ_bankTelephone", pageObjects.OBJ_bankTelephone, BankTelephone);
	}
	catch (Exception e) {
		System.out.println(e.getMessage());
		log.error("an error occurred whilst entering banking information: "+e.getMessage());
	}
}
	@Then("^User clicks on Save Button1$")
	public void user_clicks_on_Save_Button1() throws Throwable {
		//driver.get().findElement(By.id("mainForm:globalDealerSave")).click();
		base.click("Global_DealerSave_Button", pageObjects.Global_DealerSave_Button);
		//base.captureEvidence(CurrentScenario);

}

@Then("^User clicks on Save Button$")
public void user_clicks_on_Save_Button() throws Throwable {
	base.click("Global_DealerSave_Button", pageObjects.Global_DealerSave_Button);
}
@When("User clicks on Dealer SubMenu")
public void user_clicks_on_Dealer_SubMenu() throws Throwable {
	base.click("OBJ_dealers_SubMenu", pageObjects.OBJ_dealers_SubMenu);
}
@When("^User clicks on Additional Details$")
public void user_clicks_on_Additional_Details() throws Throwable {
	base.click("OBJ_additionalDetails_Tab", pageObjects.OBJ_additionalDetails_Tab);

}

    @When("^User captures Additional Details \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
    public void user_captures_Additional_Details(String customerSegment,
                                                 String dealerClassification,
                                                 String dealerType,
                                                 String authorisedMainDealerContact,
                                                 String businessUnit) throws Exception {
        try {
            //WaitForPageLoad(120);

            base.select("OBJ_Customer_Segment", pageObjects.OBJ_Customer_Segment, customerSegment);
            log.info("Customer Segment selected");

            //WaitForPageLoad(120);

            // If you want to hard-select by index for Dealer Classification:
            Select objDealerClassification = new Select(getDriver().findElement(By.id("mainForm:userDefinedFields_Dealer_Classification")));
            objDealerClassification.selectByIndex(2);
            // Or use your framework method:
            // base.select("OBJ_Dealer_Classification", pageObjects.OBJ_Dealer_Classification, dealerClassification);
            log.info("Dealer Classification selected");

            Select objDealerType = new Select(getDriver().findElement(By.id("mainForm:userDefinedFields_Dealer_Type")));
            objDealerType.selectByIndex(2);
            //base.select("OBJ_Dealer_Type", pageObjects.OBJ_Dealer_Type, dealerType);
            log.info("Dealer Type selected");

            base.input("OBJ_Authorised_Main_Dealer_Contact", pageObjects.OBJ_Authorised_Main_Dealer_Contact, authorisedMainDealerContact);
            log.info("Authorised Main Dealer Contact entered");

            Select objBusinessUnit = new Select(getDriver().findElement(By.id("mainForm:userDefinedFields_Business_Unit")));
            objBusinessUnit.selectByIndex(1);
            //base.select("OBJ_Business_Unit", pageObjects.OBJ_Business_Unit, businessUnit);
            log.info("Business Unit selected");

        } catch (Exception e) {
            log.error("Something went wrong whilst entering additional details: " + e.getMessage(), e);
            throw e; // rethrow so your scenario fails visibly
        }
    }



    @When("^User clicks on Supplier SubMenu$")
public void user_clicks_on_Supplier_SubMenu() throws Throwable {
	base.click("OBJ_Supplier_SubMenu", pageObjects.OBJ_Supplier_SubMenu);
	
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
		//base.captureEvidence(CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the ContactType2 " +ContactType2 + " >>> " + e.getMessage());
		}		
	    //driver.get().findElement(By.id("mainForm:contactsFullSet:1:contactType")).sendKeys(ContactType, Keys.ENTER);
        //base.input("OBJ_contactType", pageObjects.OBJ_contactType, ContactType);
		base.input("OBJ_Contactreference", pageObjects.OBJ_Contactreference, Reference2);
		base.input("OBJ_title", pageObjects.OBJ_title, Title2);
		base.input("OBJ_firstName", pageObjects.OBJ_firstName, FirstName2);
		base.input("OBJ_surname", pageObjects.OBJ_surname,Surname2);
		base.input("OBJ_position", pageObjects.OBJ_position, Position2);
		base.input("OBJ_telephoneNo", pageObjects.OBJ_telephoneNo, Telephone2);
		base.input("OBJ_mobileNo", pageObjects.OBJ_mobileNo, Mobile2);
		base.input("OBJ_email", pageObjects.OBJ_email, Email2);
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
		//base.captureEvidence(CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the preferedMethodOfContact2 " +preferedMethodOfContact2 + " >>> " + e.getMessage());
		}		
		//base.select("OBJ_preferedMethodOfContact", pageObjects.OBJ_preferedMethodOfContact, preferedMethodOfContact);
		base.WaitForPageLoad(12);
		}
@When("^User clicks on Add Organisation Reference$")
public void user_clicks_on_Add_Organisation_Reference() throws Throwable {
	base.click("AddOrganisationReference_link", pageObjects.AddOrganisationReference_link);
}

@When("^User captures Details \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Details(String OrgReference, String Type, String LinkedOrganisationReference, String Description) throws Throwable {
	base.input("OBJ_Org_reference", pageObjects.OBJ_Org_reference, OrgReference);
	base.select("OBJ_referenceType", pageObjects.OBJ_referenceType, Type);
	base.WaitForPageLoad(5);
	base.select("OBJ_referencingOrg", pageObjects.OBJ_referencingOrg, LinkedOrganisationReference);
	base.WaitForPageLoad(5);
	base.input("OBJ_Org_description", pageObjects.OBJ_Org_description, Description);
	
}
@When("^User captures Details1 \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Details1(String Type1, String LinkedOrganisationReference1, String Description1) throws Throwable {
		base.input("OBJ_Org_reference", pageObjects.OBJ_Org_reference, generateRandomSupplier());
		base.select("OBJ_referenceType", pageObjects.OBJ_referenceType, Type1);
		base.WaitForPageLoad(5);
		base.select("OBJ_referencingOrg", pageObjects.OBJ_referencingOrg, LinkedOrganisationReference1);
		base.WaitForPageLoad(5);
		base.input("OBJ_Org_description", pageObjects.OBJ_Org_description, Description1);
}
@Then("^User clicks on Global Supplier Save  Button$")
public void user_clicks_on_global_supplier_save_Button() throws Throwable {
base.click("OBJ_globalSupplierSave", pageObjects.OBJ_globalSupplierSave);
//base.captureEvidence(CurrentScenario);
}
//////////////////////////////////////////////////////Credit Line////////////////////////////////////////

@And("User selects dealer link to edit {string}")
public void user_selects_dealer_link_to_edit(String Dealer) throws Throwable {
	Thread.sleep(5000);
	try {
		if (Dealer.equalsIgnoreCase("Motorlink")) {
			base.click("motorlink_link", pageObjects.motorlink_link);
		} else if (Dealer.equals("AfricaTruck")) {
			base.click("OBJ_DealerSelection_AfricaTruck", pageObjects.OBJ_DealerSelection_AfricaTruck);
		} else if (Dealer.equals("AstonCars")) {
			base.click("OBJ_DealerSelection_AstonCars", pageObjects.OBJ_DealerSelection_AstonCars);
		} else if (Dealer.equals("TiffanyCars")) {
			base.click("OBJ_DealerSelection_TiffanyCars", pageObjects.OBJ_DealerSelection_TiffanyCars);
		} else if (Dealer.equals("Kelston")) {
			base.click("Kelston_dealer", pageObjects.Kelston_dealer);
		}

	} catch (Exception e) {
		log.error("not able to select dealer link :"+e.getMessage());
		throw new UserDefinedException("<<< Not able to select the Dealer " + Dealer + " >>> " + e.getMessage());
    }

//@When("^User selects dealer link to edit \"([^\"]*)\"$")
//public void user_selects_dealer_link_to_edit(String arg1) throws Throwable {
//		base.select("OBJ_Dealerslist_Table", pageObjects.OBJ_Dealerslist_Dropdown, "100");
//		//driver.get().findElement(By.id("mainForm:organisationTable:3:apakTableMultiSelectCheckbox")).click();
//	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
//			.ignoring(StaleElementReferenceException.class)
//			.until((WebDriver d) -> {
//				d.findElement(By.cssSelector("span[id='mainForm:organisationTable:3:apakTableMultiSelectCheckbox'] i[class='fa fa-square-o']")).click();
//				return true;
//			});
//		driver.get().findElement(
//				By.id("mainForm:organisationTable:63:idColumn"))
//				.click();
		//driver.get().findElement(
				//By.id("mainForm:organisationTable:62:idColumn"))
				//.click();
		base.WaitForPageLoad(5);
		//base.captureEvidence(CurrentScenario);
}
@And("^User clicks on Edit Button$")
public void user_clicks_on_Edit_Button() throws Throwable {
	try {
		getWait().until(ExpectedConditions.elementToBeClickable(By.id("mainForm:amendButton")));
		base.click("OBJ_amendButton", pageObjects.OBJ_amendButton);
		log.info("Dealer selected successfully");
	}
	catch (Exception e) {
		log.error("not able to click edit button :"+e.getMessage());
		System.out.println(e.getMessage());
	}
}
@And("User clicks on credit line tab")
public void User_clicks_on_credit_line_tab() throws Throwable {
	driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	base.click("OBJ_credit_line_tab", pageObjects.OBJ_credit_line_tab);
}

@When("^User clicks on Create Credit Limit$")
public void user_clicks_on_Create_Credit_Limit() throws Throwable {
	base.click("OBJ_creditLimit_Create_Button", pageObjects.OBJ_creditLimit_Create_Button);
}
@When("User Captures Credit Details {string}{string}{string}{string}{string}{string}{string}{string}{string}{string}")
public void user_Captures_Credit_Details(String Name, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes, String Tags, String Suppliers) throws Throwable {
	base.input("OBJ_creditreference", pageObjects.OBJ_creditreference, generateRandomSupplier());
	base.input("OBJ_name", pageObjects.OBJ_name, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_creditcurrency", pageObjects.OBJ_creditcurrency, Currency);
	base.WaitForPageLoad(5);
	base.input("OBJ_creditlimit", pageObjects.OBJ_creditlimit, Limit);
	base.input("OBJ_startDate", pageObjects.OBJ_startDate, StartDate);
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_endDate", pageObjects.OBJ_endDate, EndDate);
	driver.get().findElement(By.className("ui-datepicker-month")).click();
	WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectYear= new Select(Year);
	selectYear.selectByVisibleText("2025");
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_reviewDate", pageObjects.OBJ_reviewDate, ReviewDate);
	WebElement reviewDateMonth = driver.get().findElement(By.className("ui-datepicker-month"));
	Select selectreviewDateMonth= new Select(reviewDateMonth);
	selectreviewDateMonth.selectByVisibleText("Jun");
	WebElement reviewDateYear =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectreviewDateYear= new Select(reviewDateYear);
	selectreviewDateYear.selectByVisibleText("2025");	
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='30']")).click();
	base.WaitForPageLoad(5);
	getDriver().findElement(By.id("NegativeCreditlineValueYesButton")).click();
    getDriver().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:facilities-option-DEMO")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:facilities-option-NEW")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:facilities-option-USED")).click();
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
    getDriver().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-HCV")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
    getDriver().findElement(By.xpath("//div[@data-for='mainForm:assetTypes']//span[@class='ui-icon ui-icon-circle-close']")).click();
	//base.input("OBJ_Facilities", pageObjects.OBJ_Facilities, Facilities);
	//base.input("OBJ_Org_reference", pageObjects.OBJ_Org_reference, AssetTypes);
    getDriver().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:tagsSortedSet-option-PRI")).click();
	getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
    getWait().until(ExpectedConditions.elementToBeClickable(By.id("mainForm:validForNonSupplierLoans")));
    getDriver().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
    getDriver().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:suppliers-option-HavalSA")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:suppliers-option-MahindraSA")).click();
    getDriver().findElement(By.id("ui-multiselect-mainForm:suppliers-option-QRJQIUIX")).click();
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
    //getDriver().findElement(By.id("mainForm:applyRisk")).click();
	base.WaitForPageLoad(5);
	
}
@Then("^User clicks on Credit Limit Save$")
public void user_clicks_on_Save_Changes() throws Throwable {
	base.click("OBJ_creditLimit_SaveLimit", pageObjects.OBJ_creditLimit_SaveLimit);
}
/////////////////////////////////////Credit New Limit/////////////////////////////////////////////////////

@And("User Captures New Limit {string}{string}{string}{string}{string}{string}{string}{string}{string}{string}")
public void user_captures_new_limit(String Name, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetType, String Tags, String Suppliers) throws Exception {
	base.input("OBJ_creditreference", pageObjects.OBJ_creditreference, generateRegNumber());
	base.input("OBJ_name", pageObjects.OBJ_name, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_creditcurrency", pageObjects.OBJ_creditcurrency, Currency);
	base.WaitForPageLoad(5);
	base.input("OBJ_creditlimit", pageObjects.OBJ_creditlimit, Limit);
	base.input("OBJ_startDate", pageObjects.OBJ_startDate, StartDate);
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_endDate", pageObjects.OBJ_endDate, EndDate);
	driver.get().findElement(By.className("ui-datepicker-month")).click();
	WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectYear= new Select(Year);
	selectYear.selectByVisibleText("2025");
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_reviewDate", pageObjects.OBJ_reviewDate, ReviewDate);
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
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
    getDriver().findElement(By.xpath("//div[@data-for='mainForm:assetTypes']//span[@class='ui-icon ui-icon-circle-close']")).click();
	//base.input("OBJ_Facilities", pageObjects.OBJ_Facilities, Facilities);
	//base.input("OBJ_Org_reference", pageObjects.OBJ_Org_reference, AssetTypes);
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:tagsSortedSet-option-PRI")).click();
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
    getWait().until(ExpectedConditions.elementToBeClickable(By.id("mainForm:validForNonSupplierLoans")));
	driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-MahindraSA")).click();
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
	//driver.get().findElement(By.id("mainForm:applyRisk")).click();
	base.WaitForPageLoad(5);
}

//@When("User Captures New Limit {string}{string}{string}{string}{string}{string}{string}{string}{string}{string}")
//public void user_captures_new_limit(String Name, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes, String Tags, String Suppliers) throws Throwable {
//	base.input("OBJ_creditreference", pageObjects.OBJ_creditreference, generateRegNumber());
//	base.input("OBJ_name", pageObjects.OBJ_name, Name);
//	base.WaitForPageLoad(5);
//	base.select("OBJ_creditcurrency", pageObjects.OBJ_creditcurrency, Currency);
//	base.WaitForPageLoad(5);
//	base.input("OBJ_creditlimit", pageObjects.OBJ_creditlimit, Limit);
//	base.input("OBJ_startDate", pageObjects.OBJ_startDate, StartDate);
//	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
//	base.WaitForPageLoad(5);
//	base.input("OBJ_endDate", pageObjects.OBJ_endDate, EndDate);
//	driver.get().findElement(By.className("ui-datepicker-month")).click();
//	WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
//	Select selectYear= new Select(Year);
//	selectYear.selectByVisibleText("2025");
//	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
//	base.WaitForPageLoad(5);
//	base.input("OBJ_reviewDate", pageObjects.OBJ_reviewDate, ReviewDate);
//	WebElement reviewDateMonth = driver.get().findElement(By.className("ui-datepicker-month"));
//	Select selectreviewDateMonth= new Select(reviewDateMonth);
//	selectreviewDateMonth.selectByVisibleText("Jun");
//	WebElement reviewDateYear =  driver.get().findElement(By.className("ui-datepicker-year"));
//	Select selectreviewDateYear= new Select(reviewDateYear);
//	selectreviewDateYear.selectByVisibleText("2025");
//	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='30']")).click();
//	base.WaitForPageLoad(5);
//	driver.get().findElement(By.id("NegativeCreditlineValueYesButton")).click();
//	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
//	driver.get().findElement(By.id("ui-multiselect-mainForm:facilities-option-NEW")).click();
//	driver.get().findElement(By.id("mainForm:assetDiv")).click();
//	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
//	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
//	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
//	driver.get().findElement(By.id("mainForm:assetDiv")).click();
//	//base.input("OBJ_Facilities", pageObjects.OBJ_Facilities, Facilities);
//	//base.input("OBJ_Org_reference", pageObjects.OBJ_Org_reference, AssetTypes);
//	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]")).click();
//	driver.get().findElement(By.id("ui-multiselect-mainForm:tagsSortedSet-option-PRI")).click();
//	driver.get().findElement(By.id("mainForm:assetDiv")).click();
//	driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
//	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
//	driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-MahindraSA")).click();
//	driver.get().findElement(By.id("mainForm:applyRisk")).click();
//	base.WaitForPageLoad(5);
//
//}
///////////////////////////////////////////////////Credit Demo Limit////////////////////////////////////////
@When("User Captures Demo Limit {string}{string}{string}{string}{string}{string}{string}{string}{string}{string}")
public void user_Captures_Demo_Limit(String Name, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes, String Tags, String Suppliers) throws Throwable {
	base.input("OBJ_creditreference", pageObjects.OBJ_creditreference, generateRegNumber());
	base.input("OBJ_name", pageObjects.OBJ_name, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_creditcurrency", pageObjects.OBJ_creditcurrency, Currency);
	base.WaitForPageLoad(5);
	base.input("OBJ_creditlimit", pageObjects.OBJ_creditlimit, Limit);
	base.input("OBJ_startDate", pageObjects.OBJ_startDate, StartDate);
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_endDate", pageObjects.OBJ_endDate, EndDate);
	driver.get().findElement(By.className("ui-datepicker-month")).click();
	WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectYear= new Select(Year);
	selectYear.selectByVisibleText("2025");
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_reviewDate", pageObjects.OBJ_reviewDate, ReviewDate);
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
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
    getDriver().findElement(By.xpath("//div[@data-for='mainForm:assetTypes']//span[@class='ui-icon ui-icon-circle-close']")).click();
	//base.input("OBJ_Facilities", pageObjects.OBJ_Facilities, Facilities);
	//base.input("OBJ_Org_reference", pageObjects.OBJ_Org_reference, AssetTypes);
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:tagsSortedSet-option-PRI")).click();
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
    getWait().until(ExpectedConditions.elementToBeClickable(By.id("mainForm:validForNonSupplierLoans")));
	driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-HavalSA")).click();
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
	//driver.get().findElement(By.id("mainForm:applyRisk")).click();
	base.WaitForPageLoad(5);
	
}
//////////////////////////////////////////////Credit Used Limit/////////////////////////////////////////////////
@When("^User Captures Used Limit \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_Captures_Used_Limit(String Name, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes, String Tags) throws Throwable {
 	base.input("OBJ_creditreference", pageObjects.OBJ_creditreference, generateRandomSupplier());
	base.input("OBJ_name", pageObjects.OBJ_name, Name);
	base.WaitForPageLoad(5);
	base.select("OBJ_creditcurrency", pageObjects.OBJ_creditcurrency, Currency);
	base.WaitForPageLoad(5);
	base.input("OBJ_creditlimit", pageObjects.OBJ_creditlimit, Limit);
	base.input("OBJ_startDate", pageObjects.OBJ_startDate, StartDate);
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_endDate", pageObjects.OBJ_endDate, EndDate);
	driver.get().findElement(By.className("ui-datepicker-month")).click();
	WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
	Select selectYear= new Select(Year);
	selectYear.selectByVisibleText("2025");
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
	base.WaitForPageLoad(5);
	base.input("OBJ_reviewDate", pageObjects.OBJ_reviewDate, ReviewDate);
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
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
    getDriver().findElement(By.xpath("//div[@data-for='mainForm:assetTypes']//span[@class='ui-icon ui-icon-circle-close']")).click();
	//base.input("OBJ_Facilities", pageObjects.OBJ_Facilities, Facilities);
	//base.input("OBJ_Org_reference", pageObjects.OBJ_Org_reference, AssetTypes);
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]")).click();
	driver.get().findElement(By.id("ui-multiselect-mainForm:tagsSortedSet-option-PRI")).click();
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
    getWait().until(ExpectedConditions.elementToBeClickable(By.id("mainForm:validForNonSupplierLoans")));
	driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
	//driver.get().findElement(By.id("mainForm:applyRisk")).click();
	base.WaitForPageLoad(5);
	
}
///////////////////////////////////////////////Credit Line PlanLink/////////////////////////////////////
@When("^User clicks on Create Credit Line$")
public void user_clicks_on_Create_Credit_Line() throws Throwable {
	base.click("OBJ_creditLine_Create_Button", pageObjects.OBJ_creditLine_Create_Button);
	//base.captureEvidence(CurrentScenario);
}
@When("User Captures Plan Link {string}{string}{string}{string}{string}{string}{string}{string}{string}")
public void user_Captures_Plan_Link(String Name, String Type, String Currency, String Limit, String StartDate, String EndDate, String ReviewDate, String Facilities, String AssetTypes) throws Throwable {
	 	base.input("OBJ_creditreference", pageObjects.OBJ_creditreference, generateRegNumber());
		base.input("OBJ_name", pageObjects.OBJ_name, generateUsername());
		base.WaitForPageLoad(5);

		WebElement selectElement = driver.get().findElement(By.id("mainForm:currency"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("ZAR");

		base.select("OBJ_Type", pageObjects.OBJ_Type, Type);
		base.WaitForPageLoad(5);
		base.select("OBJ_creditcurrency", pageObjects.OBJ_creditcurrency, Currency);
		base.WaitForPageLoad(5);
		base.input("OBJ_creditlimit", pageObjects.OBJ_creditlimit, Limit);
		base.input("OBJ_startDate", pageObjects.OBJ_startDate, StartDate);
		driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='12']")).click();
		base.WaitForPageLoad(5);
		base.input("OBJ_endDate", pageObjects.OBJ_endDate, EndDate);
		driver.get().findElement(By.className("ui-datepicker-month")).click();
		WebElement Year =  driver.get().findElement(By.className("ui-datepicker-year"));
		Select selectYear= new Select(Year);
		selectYear.selectByVisibleText("2025");
		driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='31']")).click();
		base.WaitForPageLoad(5);
		base.input("OBJ_reviewDate", pageObjects.OBJ_reviewDate, ReviewDate);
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
        getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
		driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-Car")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-HCV")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:assetTypes-option-LCV")).click();
        getDriver().findElement(By.xpath("//div[@data-for='mainForm:assetTypes']//span[@class='ui-icon ui-icon-circle-close']")).click();
        getWait().until(ExpectedConditions.elementToBeClickable(By.id("mainForm:validForNonSupplierLoans")));
		driver.get().findElement(By.id("mainForm:validForNonSupplierLoans")).click();
		driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]")).click();
		getWait().until(ExpectedConditions.elementToBeClickable(By.id("ui-multiselect-mainForm:suppliers-option-HavalSA")));
        driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-HavalSA")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-MahindraSA")).click();
		driver.get().findElement(By.id("ui-multiselect-mainForm:suppliers-option-QRJQIUIX")).click();
    getDriver().findElement(By.xpath("//div[@class='ui-multiselect-menu ui-widget ui-widget-content ui-corner-all hover']//span[@class='ui-icon ui-icon-circle-close']")).click();
		//driver.get().findElement(By.id("mainForm:applyRisk")).click();
		base.WaitForPageLoad(5);
}
@When("^User clicks on Groups SubMenu$")
public void user_clicks_on_Groups_SubMenu() throws Throwable {
	base.click("OBJ_groups", pageObjects.OBJ_groups);
	//base.captureEvidence(CurrentScenario);
}

@When("^User clicks on Create Group$")
public void user_clicks_on_Create_Group() throws Throwable {
	base.click("OBJ_createGroup", pageObjects.OBJ_createGroup);
}

@When("User Captures Group Details {string}{string}{string}")
public void user_Captures_Group_Details(String Name, String Type, String OrganisationType) throws Throwable {
	base.input("OBJ_creditreference", pageObjects.OBJ_creditreference, generateRandomSupplier());
	base.input("OBJ_descriptiveName", pageObjects.OBJ_descriptiveName, generateUsername());
	base.WaitForPageLoad(5);
	base.select("GroupType_dropdown", pageObjects.GroupType_dropdown, Type);
}

@When("^User clicks on edit member$")
	public void user_clicks_on_edit_member() throws Throwable {

		base.click("OBJ_editMembers_Button", pageObjects.OBJ_editMembers_Button);

		
}
@When("^User select Pagesize Drop down$")
public void user_select_Pagesize_Drop_down() throws Throwable {
	WebElement selectElement = driver.get().findElement(By
			.id("mainForm:organisationSelectionTable:pageSizeSelection"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("100");
}

	@When("^User select Pagesize Drop down on Finance Profile Selection$")
	public void user_select_Pagesize_Drop_down_on_Finance_Profile_Selection() throws Throwable {
		WaitForPageLoad(10);
		WebElement selectElement = driver.get().findElement(By
				.id("mainForm:selectionTable:pageSizeSelection"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("100");
	}

@When("^Clicks on Organisation IdColumn \"([^\"]*)\"$")
public void clicks_on_Organisation_IdColumn(String arg1) throws Throwable {
	driver.get().findElement(
			By.id("mainForm:organisationSelectionTable:30:idColumn"))
			.click();
		}
@When("^Clicks on Supplier \"([^\"]*)\"$")
public void clicks_on_Supplier_IdColumn(String arg1) throws Throwable {
	driver.get().findElement(
			By.id("mainForm:organisationSelectionTable:27:idColumn"))
			.click();
}
@And("^User clicks on Accept$")
public void user_clicks_on_accept() throws Throwable {
	new WebDriverWait(driver.get(), Duration.ofSeconds(30))
			.ignoring(StaleElementReferenceException.class)
			.until((WebDriver d) -> {
				d.findElement(By.id("mainForm:acceptButton")).click();
				return true;
			});
//base.click("OBJ_accept", pageObjects.OBJ_accept);
}
@Then("^User clicks on Save Changes Button\\.$")
public void user_clicks_on_Save_Changes_Button() throws Throwable {
base.click("OBJ_Save", pageObjects.GroupUpdateSave_button);
}
@When("^User clicks on Create With Wizard Button$")
public void user_clicks_on_Create_With_Wizard_Button() throws Throwable {
	base.click("OBJ_createByWizard_Button", pageObjects.OBJ_createByWizard_Button);
	//base.captureEvidence(CurrentScenario);
}

@When("User Captures Basic Details {string}{string}{string}")
public void user_Captures_Basic_Details(String Region, String CompanyName, String TradingAs) throws Throwable {

	base.input("OBJ_COMPANY_REFERENCE_2", pageObjects.DealerCompanyReference_textbox, generateRandomSupplier());
	base.input("OBJ_COMPANY_NAME_3", pageObjects.DealerCompanyName_textbox, CompanyName);
	base.input("OBJ_TRADING_AS_4", pageObjects.OBJ_trading_Name, TradingAs);
	base.input("OBJ_COMPANY_REG_NO_5", pageObjects.DealerCompanyReg_textbox, generateRegNumber());
	base.input("OBJ_VAT_NUMBER_6", pageObjects.DealerCompanyVAT, generateRegNumber());
}

    @When("User captures contact data for dealing company {string}{string}{string}{string}{string}{string}{string}{string}{string}{string}{string}{string}{string}")
    public void user_captures_Contact_Data_For_Dealing_Company(String Title, String FirstName, String Surname, String Position, String Telephone, String Mobile, String Email, String Street, String Locality, String Town, String County, String PostCode, String Country) throws Throwable {
	WaitForPageLoad(60);
    base.click("DealerContactForDealingCompany_PlusIcon", pageObjects.DealerContactForDealingCompany_PlusIcon);
	base.input("OBJ_TITLE_0_0", pageObjects.DealerContactHonorific_textbox, Title);
	base.input("OBJ_FIRST_NAME_1_0", pageObjects.DealerContactFirstName_textbox, FirstName);
	base.input("OBJ_SURNAME_2_0", pageObjects.DealerContactSurname_textbox, Surname);
	base.input("OBJ_POSITION_3_0", pageObjects.DealerContactPosition,Position);
	base.input("OBJ_TELEPHONE_4_0", pageObjects.DealerContactPhoneNumber_textbox, Telephone);
	base.input("OBJ_MOBILE_5_0", pageObjects.DealerContactMobileNumber_textbox, Mobile);
	base.input("OBJ_EMAIL_7_0", pageObjects.DealerContactEmail_textbox, Email);
	base.input("OBJ_STREET_8_0", pageObjects.DealerContactStreet_textbox, Street);
	base.input("OBJ_LOCALITY_9_0", pageObjects.DealerContactLocality_textbox, Locality);
	base.input("OBJ_TOWN_10_0", pageObjects.DealerContactTown_textbox, Town);
	base.input("OBJ_COUNTY_11_0", pageObjects.DealerContactCounty_textbox, County);
	base.input("OBJ_POST_CODE_12_0", pageObjects.DealerContactPostCode_textbox,PostCode);
	base.input("OBJ_COUNTRY_13_0", pageObjects.DealerContactCountry_textbox, Country);
    base.input("OBJ_address_reference", pageObjects.OBJ_address_reference, generateRegNumber());
	base.WaitForPageLoad(5);
}

    @When("User captures contact data {string}{string}{string}{string}{string}{string}{string}{string}{string}{string}{string}{string}{string}")
    public void user_captures_Contact_Data(String Title, String FirstName, String Surname, String Position, String Telephone, String Mobile, String Email, String Street, String Locality, String Town, String County, String PostCode, String Country) throws Throwable {
        WaitForPageLoad(60);
        base.click("DealerContact_PlusIcon", pageObjects.DealerContact_PlusIcon);
        base.input("OBJ_TITLE_0_0", pageObjects.DealerContactHonorific_textbox, Title);
        base.input("OBJ_FIRST_NAME_1_0", pageObjects.DealerContactFirstName_textbox, FirstName);
        base.input("OBJ_SURNAME_2_0", pageObjects.DealerContactSurname_textbox, Surname);
        base.input("OBJ_POSITION_3_0", pageObjects.DealerContactPosition,Position);
        base.input("OBJ_TELEPHONE_4_0", pageObjects.DealerContactPhoneNumber_textbox, Telephone);
        base.input("OBJ_MOBILE_5_0", pageObjects.DealerContactMobileNumber_textbox, Mobile);
        base.input("OBJ_EMAIL_7_0", pageObjects.DealerContactEmail_textbox, Email);
        base.input("OBJ_STREET_8_0", pageObjects.DealerContactStreet_textbox, Street);
        base.input("OBJ_LOCALITY_9_0", pageObjects.DealerContactLocality_textbox, Locality);
        base.input("OBJ_TOWN_10_0", pageObjects.DealerContactTown_textbox, Town);
        base.input("OBJ_COUNTY_11_0", pageObjects.DealerContactCounty_textbox, County);
        base.input("OBJ_POST_CODE_12_0", pageObjects.DealerContactPostCode_textbox,PostCode);
        base.input("OBJ_COUNTRY_13_0", pageObjects.DealerContactCountry_textbox, Country);
        base.input("OBJ_address_reference", pageObjects.OBJ_address_reference, generateRegNumber());
        base.WaitForPageLoad(5);
    }

@When("^User captures Bank Data \"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_Bank_Data(String SortCode, String AccountNumber, String BankName, String AccountReference, String AccountName, String ProcessingReference, String ProcessingReferenceType) throws Throwable {
	base.input("BankSortCode_textbox", pageObjects.BankSortCode_textbox, SortCode);
	base.input("BankAccountNumber_textbox", pageObjects.BankAccountNumber_textbox, AccountNumber);
	base.input("BankName_textbox", pageObjects.BankName_textbox, BankName);
	base.input("BankAccountReference_textbox", pageObjects.BankAccountReference_textbox,AccountReference);
	base.input("BankAccountName_textbox", pageObjects.BankAccountName_textbox, AccountName);
	base.WaitForPageLoad(5);
}
@Then("^User clicks confirms on Apply Button$")
public void user_clicks_confirms_on_Apply_Button() throws Throwable {
base.WaitForPageLoad(5);
driver.get().findElement(By.id("mainForm:button-1")).click();
base.click("OBJ_button_1_Next", pageObjects.OBJ_button_1_Next);
//driver.get().findElement(By.xpath("//input[@id='mainForm:button-1']")).click();
}
////////////////////////////////////////////////////Maintain Credit Top Limit//////////////////////////////////////////
@When("^User clicks on Credit Limit	Top Overview$")
public void user_clicks_on_Credit_Limit_top_Overview() throws Throwable {
base.click("OBJ_creditlimit_Top_Overview", pageObjects.OBJ_creditlimit_Top_Overview);

}

@When("^User Captures New Top Limit\"([^\"]*)\"$")
public void user_Captures_New_Top_Limit(String Limit) throws Throwable {
base.input("OBJ_creditlimit", pageObjects.OBJ_creditlimit, Limit);
driver.get().findElement(By.id("NegativeCreditlineValueYesButton")).click();
base.WaitForPageLoad(5);
}
@When("^User clicks on Credit Line Edit Button$")
public void user_clicks_on_credit_line_Edit_Button() throws Throwable {
	base.click("OBJ_creditLine_Edit_Button", pageObjects.OBJ_creditLine_Edit_Button);
	}

	//@After
	public static void quit()
	{
		base.closeBrowser();
	}
}
