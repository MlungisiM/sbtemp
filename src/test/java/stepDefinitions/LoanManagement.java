package stepDefinitions;

import pages.pageObjects;
import io.cucumber.java.en.Given;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import common.base;
import org.testng.annotations.Listeners;
import utility.ScenarioContext;
import utility.UserDefinedException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.testlistener;

import java.time.Duration;

@Listeners(testlistener.class)
public class LoanManagement extends base{
	
    private WebDriver driver;
	public LoanManagement() {
		this.driver = base.getDriver();
	}
    //////////////////////////////////////////////////Creation of Loan from Loan Management///////////////////////////////////////////////////
	@Given("^User navigated to LoanManagementMenu$")
	public void user_navigated_to_LoanManagementMenu() throws Throwable {
		try {
			
			getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.xpath("//*[@id=\"topnav\"]/li[2]/a"))));
			base.click("OBJ_LoanManagement_Menu", pageObjects.OBJ_LoanManagement_Menu);
			log.info("User navigated to LoanManagementMenu");
		}
		catch (Exception e) {
			e.printStackTrace();
			e.getMessage();
			log.error("Error occurred while navigating to LoanManagementMenu");
		}
	}

	@When("^User clicks on CreateLoan$")
	public void user_clicks_on_CreateLoan() throws Throwable {
		try {
			getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("create_loan"))));
			base.click("OBJ_CreateLoan_SubMenu", pageObjects.OBJ_CreateLoan_SubMenu);
		}
		catch (Exception e) {
			e.printStackTrace();
			e.getMessage();
			log.error("Error occurred while clicking on CreateLoan");
		}
	}

	//Creation of Loan for Demo, New & Used Cars:
	@And("User selects the dealer link {string}")
	public void user_selects_the_dealer_link(String Dealer) throws Throwable {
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
			else if (Dealer.equals("BMW")) {
				base.click("BMWDealerGroup", pageObjects.BMWDealerGroup);
			}
			base.click("SelectOrganisation_button", pageObjects.SelectOrganisation_button);
		} catch (Exception e) {
			throw new UserDefinedException("<<< Not able to select the Dealer " + Dealer + " >>> " + e.getMessage());
		}
	}

	@When("selects supplier {string}")
	public void selects_IdColumn1(String supplier) throws Throwable {
		WaitForPageLoad(60);
		try{
			if(supplier.equals("HavalSA")){
				base.click("OBJ_RefHavalSA", pageObjects.OBJ_RefHavalSA);
			}
			else if(supplier.equals("MahindraSA")){
				//getWait().until(ExpectedConditions.elementToBeClickable(By.id(pageObjects.MahindraSA_supplier)));
				base.click("MahindraSA_supplier", pageObjects.MahindraSA_supplier);
			}
			else if(supplier.equals("TACSA")){
				base.click("OBJ_TACSA", pageObjects.OBJ_TACSA);
			}
			else if(supplier.equals("RenaultSA")){
				base.click("OBJ_RenaultSA", pageObjects.OBJ_RenaultSA);
			}
			else if(supplier.equals("KelstonQ")){
				base.click("KelstonQ_Dealer", pageObjects.KelstonQ_Dealer);
			}
			else if(supplier.equals("Kelston")){
				base.click("Kelston_dealer", pageObjects.Kelston_dealer);
			}
			base.click("SelectOrganisation_button", pageObjects.SelectOrganisation_button);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Supplier " + supplier + " >>> " + e.getMessage());
		}
	}
	@When("^User clicks on No Supplier$")
	public void user_clicks_on_No_Supplier() throws Throwable {
		try {
			Thread.sleep(5000);
			base.click("OBJ_No_Supplier", pageObjects.OBJ_No_Supplier);
		}
		catch (Exception e) {
			e.printStackTrace();
			e.getMessage();
			log.error("Error occurred while clicking on No_Supplier");
		}
	}
	@And("^User selects the FinancePlan (.*)$")
	public void user_selects_the_FinancePlan(String FP) throws Throwable {

		try{
			base.select("OBJ_FinancePlanList_Dropdown", pageObjects.OBJ_FinancePlanList_Dropdown, "100");
			WaitForPageLoad(30);

			if(FP.equals("HavalNewP")){
				base.click("OBJ_HavalNewP", pageObjects.OBJ_HavalNewP);
				//base.click("OBJ_HavalNewPlan", pageObjects.OBJ_HavalNewPlan);
			}
			else if(FP.equals("MahindraDemoP")){
				int attempt=0;

				try
				{
					base.click("OBJ_MahindraDemoP", pageObjects.OBJ_MahindraDemoP);
				}
				catch (Exception e) {
					e.printStackTrace();
					e.getMessage();
					log.error("Error occurred while clicking on MahindraDemoP");
				}
			}
			else if(FP.equals("MahindraNewP")){
				base.click("MahindraNewPlan_FP", pageObjects.MahindraNewPlan_FP);
			}
			else if(FP.equals("HavalDemoP")){
				base.click("OBJ_HavalDemoP", pageObjects.OBJ_HavalDemoP);
				//base.click("OBJ_HavalDemoPlan", Pages.pageObjects.OBJ_HavalDemoPlan);
			}
			else if(FP.equals("UsedP")){
				int attempt=0;

				while (getDriver().findElement(By.id("mainForm:selectionTable:0:reference")).isDisplayed() && attempt<5) {
					try {
						base.click("OBJ_UsedP", pageObjects.OBJ_UsedP);
						break;
					}
					catch (Exception e) {
						e.printStackTrace();
						e.getMessage();
						log.error("Error occurred while clicking on Mahindra DemoP");
					}
					attempt++;
				}
			}
			else if(FP.equals(" ")){
				System.out.print("FinancePlan selection skipped");
			}
			WaitForPageLoad(30);
			base.click("OBJ_Select_Button", pageObjects.OBJ_Select_Button);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the FinancePlan " +FP + " >>> " + e.getMessage());
		}

	}

	@And("^User captures LoanDetails (.*)$")
	public void user_captures_LoanDetails(String InvoiceNumber) throws Throwable {
		try {
			getWait().until(ExpectedConditions.elementToBeClickable(By.id("mainForm:agreementInvoices:0:invoiceNumber")));
			base.click("OBJ_InvoiceNumber_TEXTBOX", pageObjects.OBJ_InvoiceNumber_TEXTBOX);
			base.input("OBJ_InvoiceNumber_TEXTBOX", pageObjects.OBJ_InvoiceNumber_TEXTBOX, InvoiceNumber);
			base.click("newpassenger_hyperlink", pageObjects.newpassenger_hyperlink);


			while(getDriver().findElement(By.xpath("//button[normalize-space()='Done']")).isDisplayed())
			{
				base.click("newpassenger_hyperlink", pageObjects.newpassenger_hyperlink);
				break;
			}
		}
		catch (Exception e){
			e.printStackTrace();
			e.getMessage();
			log.error("<<< Not able to capture LoanDetails " + InvoiceNumber + " >>> " + e.getMessage());
		}


	}

	@And("^User captures ItemDetails \"(.*)\" \"(.*)\" \"(.*)\"$")
	public void user_captures_ItemDetails(String Make, String Model, String Derivative) throws Throwable {
		try {
			base.click("make_textbox", pageObjects.make_textbox);
			base.input("make_textbox", pageObjects.make_textbox, Make);

			base.click("model_textbox", pageObjects.model_textbox);
			base.input("model_textbox", pageObjects.model_textbox, Model);

			base.click("OBJ_Derivative_TEXTBOX", pageObjects.derivative_textbox);
			base.input("OBJ_Derivative_TEXTBOX", pageObjects.derivative_textbox, Derivative);

		}
		catch (Exception e){
			e.printStackTrace();
			e.getMessage();
			log.error("<<< Not able to capture ItemDetails " + e.getMessage());

		}
	}

	@And("^User captures used car loan ItemDetails \"(.*)\" \"(.*)\" \"(.*)\" \"(.*)\"$")
	public void user_captures_Used_Car_Loan__ItemDetails(String Make, String Model, String Derivative, String ModelYear) throws Throwable {
		try {
			base.click("make_textbox", pageObjects.make_textbox);
			base.input("make_textbox", pageObjects.make_textbox, Make);

			base.click("model_textbox", pageObjects.model_textbox);
			base.input("model_textbox", pageObjects.model_textbox, Model);

			base.click("OBJ_Derivative_TEXTBOX", pageObjects.derivative_textbox);
			base.input("OBJ_Derivative_TEXTBOX", pageObjects.derivative_textbox, Derivative);

			base.click("OBJ_ModelYear_TEXTBOX", pageObjects.OBJ_ModelYear_TEXTBOX);
			base.input("OBJ_ModelYear_TEXTBOX", pageObjects.OBJ_ModelYear_TEXTBOX, ModelYear);

		}
		catch (Exception e){
			e.printStackTrace();
			e.getMessage();
			log.error("<<< Not able to capture ItemDetails " + e.getMessage());

		}
	}

	@And("^User captures Descriptive Data")
	public void user_captures_DescriptiveData() throws Throwable {
		String savedVin = generateVin();
		getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("mainForm:data_vin"))));
		base.input("OBJ_Vin_TEXTBOX", pageObjects.OBJ_Vin_TEXTBOX, savedVin);
		ScenarioContext.set("NEWVIN", savedVin);

	}

	@And("^User captures FinancialDetails (.*)$")
	public void user_captures_FinancialDetails(String GrossCost) throws Throwable {
		getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("mainForm:grossCost"))));
		getDriver().findElement(By.id("mainForm:grossCost")).sendKeys(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE + GrossCost);
		WaitForPageLoad(30);
	}

	@And("^User captures AlertOverride (.*)$")
	public void user_captures_AlertOverride(String Narrative) throws Throwable {
		try {
			getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("mainForm:alerts:0:alert_override"))));
			base.click("OBJ_Override_CHECKBOX", pageObjects.OBJ_Override_CHECKBOX);
			Thread.sleep(5);
			base.input("OBJ_Narrative_TEXTBOX", pageObjects.OBJ_Narrative_TEXTBOX, Narrative);
		}
		catch (Exception e){
			e.printStackTrace();
			e.getMessage();
			log.error("<<< Not able to capture AlertOverride " + Narrative);
		}
	}

	@And("^User selects Overrridden on AlertStatus$")
	public void user_selects_Overrridden_on_AlertStatus() throws Throwable {
		getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("mainForm:alerts:0:alert_status"))));
		WebElement selectElement = getDriver().findElement(By
				.id("mainForm:alerts:0:alert_status"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("OVERRIDDEN");
	}

	@And("^User clicks on Accept Button$")
	public void user_clicks_on_Accept_Button() throws Throwable {
		getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("mainForm:update"))));
		base.click("OBJ_Accept_BUTTON", pageObjects.OBJ_Accept_BUTTON);
		Thread.sleep(2);
		try{
			base.click("OBJ_Accept_BUTTON", pageObjects.OBJ_Accept_BUTTON);
			Thread.sleep(2);
		}catch(Exception e){
			System.out.println("Failed to accept from try block");
		}
	}

	@And("^user clicks on accept button$")
	public void user_clicks_on_accept_button() throws Throwable {
		getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("mainForm:update"))));
		//base.click("OBJ_Accept_BUTTON", pageObjects.OBJ_Accept_BUTTON);
		getDriver().findElement(By.id("mainForm:update")).click();
//		Thread.sleep(2);
//		try{
//			base.click("OBJ_Accept_BUTTON", pageObjects.OBJ_Accept_BUTTON);
//			Thread.sleep(2);
//		}catch(Exception e){
//			System.out.println("Failed to accept from try block");
//		}
	}

	@Then("^User Confirms the Loan$")
	public void user_Confirms_the_Loan() throws Throwable {
		base.click("OBJ_ConfirmLoan_BUTTON", pageObjects.OBJ_ConfirmLoan_BUTTON);
		base.click("OBJ_AcceptForFunding_BUTTON", pageObjects.OBJ_AcceptForFunding_BUTTON);
		base.click("OBJ_TransactionDetails_TAB", pageObjects.OBJ_TransactionDetails_TAB);
	}

	@Then("^user confirms the loan$")
	public void user_confirms_the_loan() throws Throwable {
		getWait().until(ExpectedConditions.elementToBeClickable(By.id("mainForm:confirmLoan")));
		base.click("OBJ_ConfirmLoan_BUTTON", pageObjects.OBJ_ConfirmLoan_BUTTON);
		base.click("OBJ_AcceptForFunding_BUTTON", pageObjects.OBJ_AcceptForFunding_BUTTON);
		base.click("OBJ_TransactionDetails_TAB", pageObjects.OBJ_TransactionDetails_TAB);
	}
	//__________________________________________________Supplier Payout_________________________________________________________________________________________________
//	@And("^User captures MMCode \"(.*)\" \"(.*)\" \"(.*)\" \"(.*)\"$")
//	public void user_captures_MMCode(String Make, String Model, String Variant, String Year) throws Throwable {
//		Thread.sleep(5000);
//		base.select("OBJ_Make_Dropdown", pageObjects.OBJ_Make_Dropdown, Make);
//		base.getWait()ForPageLoad(10);
//		base.select("OBJ_Model_Dropdown", pageObjects.OBJ_Model_Dropdown, Model);
//		base.getWait()ForPageLoad(10);
//		base.select("OBJ_Variant_Dropdown", pageObjects.OBJ_Variant_Dropdown, Variant);
//		base.getWait()ForPageLoad(10);
//		base.select("OBJ_Year_Dropdown", pageObjects.OBJ_Year_Dropdown, Year);
//		base.getWait()ForPageLoad(10);
//		base.click("OBJ_MMCodeSelect_HyperLink", pageObjects.OBJ_MMCodeSelect_HyperLink);
//		//base.captureEvidence(CurrentScenario);
//		base.click("OBJ_Populate_Button", pageObjects.OBJ_Populate_Button);
//	}
	@When("^User clicks skipButton$")
	public void user_clicks_skipButton() throws Throwable {
		getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("mainForm:skipButton"))));
		base.click("OBJ_skipButton", pageObjects.OBJ_skipButton);
		//base.captureEvidence(CurrentScenario);

	}

	@When("User captures Demo Descriptive Data {string}")
	public void user_captures_DemoDescriptiveData(String Kilometres) throws Throwable {
		String savedVin = generateVin();
		getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("mainForm:data_vin"))));
		base.input("OBJ_Vin_TEXTBOX", pageObjects.OBJ_Vin_TEXTBOX, savedVin);
		base.input("OBJ_RegistrationNumber_TEXTBOX", pageObjects.OBJ_RegistrationNumber_TEXTBOX, generateRegNumber());
		base.input("OBJ_Kilometres", pageObjects.OBJ_Kilometres, Kilometres);
		ScenarioContext.set("DEMOVIN", savedVin);
	}

	@When("User captures Used Descriptive Data {string} {string}")
	public void user_captures_Used_Descriptive_Data(String ModelYear, String Kilometres) throws Throwable {
		String savedVin = generateVin();
		getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("mainForm:data_vrm"))));
	    base.input("OBJ_Vin_TEXTBOX", pageObjects.OBJ_Vin_TEXTBOX, savedVin);
		base.input("OBJ_RegistrationNumber_TEXTBOX", pageObjects.OBJ_RegistrationNumber_TEXTBOX, generateRegNumber());
		base.input("OBJ_ModelYear_TEXTBOX", pageObjects.OBJ_ModelYear_TEXTBOX, ModelYear);
		base.input("OBJ_Kilometres", pageObjects.OBJ_Kilometres, Kilometres);
		ScenarioContext.set("USEDVIN", savedVin);
		}

//
//	@And("^User captures TitleReference (.*)$") //For Only Used_Commercial cars
//	public void user_captures_TitleReference(String TitleReference) throws Throwable {
//		getWait().until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:title_reference"))));
//		base.input("OBJ_TitleReference_TEXTBOX", pageObjects.OBJ_TitleReference_TEXTBOX, TitleReference);
//		//base.captureEvidence(CurrentScenario);
//	}





	//////////////////////////////////////////////////Stock Lists from Loan Management///////////////////////////////////////////////////

	@When("^User clicks on StockList$")
	public void user_clicks_on_StockList() throws Throwable {
		getWait().until(ExpectedConditions.elementToBeClickable(getDriver().findElement(By.id("stock_list"))));
		base.click("OBJ_StockList_SubMenu", pageObjects.OBJ_StockList_SubMenu);
	}
	@And("^User searches Identification (.*)$")
	public void User_searches_Identification(String arg) throws Throwable {
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		getDriver().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[3]/tbody[1]/tr[1]/td[3]/i[1]")).click();
		WebElement element = getDriver().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[13]/tbody[1]/tr[1]/td[1]"));
		element.click();
		base.click("OBJ_identification_Input", pageObjects.OBJ_identification_Input);
		getDriver().findElement(By.xpath("/html[1]/body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[13]/tbody[1]/tr[1]/td[2]/input[1]")).sendKeys(arg, Keys.ENTER);
		base.click("OBJ_apakTableClear_Button", pageObjects.OBJ_apakTableClear_Button);
		base.click("OBJ_IdentificationFilter_TEXTBOX", pageObjects.OBJ_IdentificationFilter_TEXTBOX);

	}

	@And("^User selects the StockItem$")
	public void User_selects_StockItem() throws Throwable {
		base.click("OBJ_StockSelect_LIST", pageObjects.OBJ_StockSelect_LIST);
		Thread.sleep(2);
		base.click("OBJ_ViewAgreement_BUTTON", pageObjects.OBJ_ViewAgreement_BUTTON);
		Thread.sleep(2);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", pageObjects.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(CurrentScenario);
		Thread.sleep(2);
	}

	@Then("^User clicks on Settle$")
	public void User_clicks_Settle() throws Throwable {
		base.click("OBJ_Settle_BUTTON", pageObjects.OBJ_Settle_BUTTON);
		Thread.sleep(5);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_Settle_BUTTON", pageObjects.OBJ_Settle_BUTTON);
		Thread.sleep(5);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", pageObjects.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(CurrentScenario);
		Thread.sleep(2);
	}

	@And("^User clicks on ReceivePayment$")
	public void User_clicks_ReceivePayment() throws Throwable {
		base.click("OBJ_ReceivePayment_BUTTON", pageObjects.OBJ_ReceivePayment_BUTTON);
		Thread.sleep(5);
		////base.captureEvidence(CurrentScenario);
	}
	@When("^User selects alert status$")
	public void user_selects_alert_status() throws Throwable {
		WebElement selectElement = getDriver().findElement(By
				.id("mainForm:alerts:0:alert_status"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("OVERRIDDEN");
	}

	@Then("^User clicks on ReverseSettle$")
	public void User_clicks_ReverseSettle() throws Throwable {
		base.click("OBJ_ReverseSettle_BUTTON", pageObjects.OBJ_ReverseSettle_BUTTON);
		Thread.sleep(5);
		////base.captureEvidence(CurrentScenario);
	}
	@Then("^User clicks on Reverse$")
	public void User_clicks_Reverse() throws Throwable {
		base.click("OBJ_Reverse_BUTTON", pageObjects.OBJ_Reverse_BUTTON);
		Thread.sleep(5);
		//base.captureEvidence(CurrentScenario);
	}

	@And("^User captures Alerts \"(.*)\" \"(.*)\"$")
	public void user_captures_Alerts(String Narrative, String ApproverComments) throws Throwable {
		base.input("OBJ_Narrative_TEXTBOX", pageObjects.OBJ_Narrative_TEXTBOX, Narrative);
		base.input("OBJ_ApproverComments_TEXTBOX", pageObjects.OBJ_ApproverComments_TEXTBOX, ApproverComments);
		//base.captureEvidence(CurrentScenario);
	}
	@When("^User clicks on DeconsignAgreement$")
	public void user_clicks_on_DeconsignAgreement() throws Throwable {
		base.click("OBJ_deconsignAgreement_BUTTON", pageObjects.OBJ_deconsignAgreement_BUTTON);
		//base.captureEvidence(CurrentScenario);
	}

	@Then("^User clicks on Deconsign$")
	public void User_clicks_Deconsign() throws Throwable {
		base.click("OBJ_Deconsign_BUTTON", pageObjects.OBJ_Deconsign_BUTTON);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_Deconsign_BUTTON", pageObjects.OBJ_Deconsign_BUTTON);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", pageObjects.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(CurrentScenario);
	}
	@When("^User clicks on RescindAgreement$")
	public void user_clicks_on_RescindAgreement() throws Throwable {
		base.click("OBJ_rescindAgreement_BUTTON", pageObjects.OBJ_rescindAgreement_BUTTON);
		//base.captureEvidence(CurrentScenario);
	}

	@And("^User clicks on Rescind$")
	public void User_clicks_Rescind() throws Throwable {
		base.click("OBJ_Rescind_BUTTON", pageObjects.OBJ_Rescind_BUTTON);
		//base.captureEvidence(CurrentScenario);
	}
	@And("^User clicks on SubmitReview$")
	public void User_clicks_SubmitReview() throws Throwable {
		base.click("OBJ_Submit_for_Review_Button", pageObjects.OBJ_Submit_for_Review_Button);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", pageObjects.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(CurrentScenario);
		Thread.sleep(2);
	}

	@When("^User clicks on Rescindsubmit$")
	public void user_clicks_on_Rescindsubmit() throws Throwable {
		base.click("OBJ_Rescind_Button", pageObjects.OBJ_Rescind_Button);
		//base.captureEvidence(CurrentScenario);
	}


}