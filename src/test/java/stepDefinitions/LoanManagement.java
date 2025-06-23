package stepDefinitions;

import Pages.pageObjects;
import io.cucumber.java.en.Given;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import common.base;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utility.UserDefinedException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.testlistener;

import java.time.Duration;

@Listeners(testlistener.class)
public class LoanManagement extends base{

	WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(10));
	pageObjects _pageObjects = new pageObjects();
	private ThreadLocal<WebDriver> dri;

	//////////////////////////////////////////////////Creation of Loan from Loan Management///////////////////////////////////////////////////
	@Test(description = "Create Loan for new car")
	@Given("^User navigated to LoanManagementMenu$")
	public void user_navigated_to_LoanManagementMenu() throws Throwable {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.xpath("//*[@id=\"topnav\"]/li[2]/a"))));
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
			wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("create_loan"))));
			base.click("OBJ_CreateLoan_SubMenu", pageObjects.OBJ_CreateLoan_SubMenu);
		}
		catch (Exception e) {
			e.printStackTrace();
			e.getMessage();
			log.error("Error occurred while clicking on CreateLoan");
		}
	}
	
	//Creation of Loan for Demo, New & Used Cars:

	@And("^User selects the DealerLink (.*)$")
	public void user_selects_the_DealerLink(String Dealer) throws Throwable {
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
				} else if (Dealer.equalsIgnoreCase("Kelston")) {
					base.click("OBJ_Kelston", pageObjects.OBJ_Kelston);
				}
				wait.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:selectOrganisationButton")));
				base.click("OBJ_Select_HyperLink", pageObjects.OBJ_Select_HyperLink);
			} catch (Exception e) {
				throw new UserDefinedException("<<< Not able to select the Dealer " + Dealer + " >>> " + e.getMessage());
			}
		}

	@And("^Userr selects the DealerLink (.*)$")
	public void userr_selects_the_DealerLink(String Dealer) throws Throwable {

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
			} else if (Dealer.equalsIgnoreCase("Kelston")) {
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"mainForm:discardUnsavedChanges\"]")));
				base.click("OBJ_DiscardChanges_Link", pageObjects.OBJ_DiscardChanges_Link);
				wait.until(ExpectedConditions.elementToBeClickable(By.id(pageObjects.OBJ_Kelston)));
				base.click("OBJ_Kelston", pageObjects.OBJ_Kelston);
			}
			wait.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:selectOrganisationButton")));
			base.click("OBJ_Select_HyperLink", pageObjects.OBJ_Select_HyperLink);
		} catch (Exception e) {
			throw new UserDefinedException("<<< Not able to select the Dealer " + Dealer + " >>> " + e.getMessage());
		}
	}

	@When("^selects  IdColumn1 \"([^\"]*)\"$")
	public void selects_IdColumn1(String arg1) throws Throwable {
		Thread.sleep(5000);
			try{
				if(arg1.equals("HavalSA")){
					base.click("OBJ_RefHavalSA", pageObjects.OBJ_RefHavalSA);

				}
				else if(arg1.equals("MahindraSA")){
					base.click("OBJ_RefMahindraSA", pageObjects.OBJ_RefMahindraSA);
				}
				else if(arg1.equals("TACSA")){
					base.click("OBJ_TACSA", pageObjects.OBJ_TACSA);

				}
				else if(arg1.equals("RenaultSA")){
					base.click("OBJ_RenaultSA", pageObjects.OBJ_RenaultSA);
				}
				base.WaitForPageLoad(5);
				wait.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:selectOrganisationButton")));
				base.click("OBJ_Select_HyperLink", pageObjects.OBJ_Select_HyperLink);
				}catch (Exception e){
				throw new UserDefinedException("<<< Not able to select the Supplier " +arg1 + " >>> " + e.getMessage());	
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
			wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:selectionTable:pageSizeSelection"))));
			base.select("OBJ_FinancePlanList_Dropdown", pageObjects.OBJ_FinancePlanList_Dropdown, "50");
			base.WaitForPageLoad(6);

			if(FP.equals("HavalNewP")){
				base.click("OBJ_HavalNewP", pageObjects.OBJ_HavalNewP);
				//base.click("OBJ_HavalNewPlan", pageObjects.OBJ_HavalNewPlan);
			}
			else if(FP.equals("MahindraDemoP")){
				int attempt=0;

					try
					{
						base.click("OBJ_DiscardChanges_Link", pageObjects.OBJ_DiscardChanges_Link);
						wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"mainForm:discardUnsavedChanges\"]")));
						base.click("OBJ_MahindraDemoP", Pages.pageObjects.OBJ_MahindraDemoP);
				}
					catch (Exception e) {
					e.printStackTrace();
					e.getMessage();
					log.error("Error occurred while clicking on MahindraDemoP");
					}
				}

			else if(FP.equals("MahindraNewP")){
				wait.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:selectionTable:4:reference")));
				base.click("OBJ_MahindraNewPlan", Pages.pageObjects.OBJ_MahindraNewPlan);
			}
			else if(FP.equals("HavalDemoP")){
				base.click("OBJ_HavalDemoP", Pages.pageObjects.OBJ_HavalDemoP);
				//base.click("OBJ_HavalDemoPlan", Pages.pageObjects.OBJ_HavalDemoPlan);
			}
			else if(FP.equals("UsedP")){
				int attempt=0;

				while (driver.get().findElement(By.id("mainForm:selectionTable:31:reference")).isDisplayed() && attempt<5) {
					try {
						base.click("OBJ_UsedP", Pages.pageObjects.OBJ_UsedP);
						break;
				}
					catch (Exception e) {
						e.printStackTrace();
						e.getMessage();
						log.error("Error occurred while clicking on MahindraDemoP");
					}
					attempt++;
				}


				//base.click("OBJ_Used_Plan", Pages.pageObjects.OBJ_Used_Plan);
			}
			else if(FP.equals(" ")){
				System.out.print("FinancePlan selection skipped");
			}
			base.WaitForPageLoad(10);
			base.click("OBJ_Select_Button", Pages.pageObjects.OBJ_Select_Button);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the FinancePlan " +FP + " >>> " + e.getMessage());
		}
			
	}

	@And("^User captures LoanDetails (.*)$")
	public void user_captures_LoanDetails(String InvoiceNumber) throws Throwable {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:agreementInvoices:0:invoiceNumber")));
			base.click("OBJ_InvoiceNumber_TEXTBOX", Pages.pageObjects.OBJ_InvoiceNumber_TEXTBOX);
			base.input("OBJ_InvoiceNumber_TEXTBOX", Pages.pageObjects.OBJ_InvoiceNumber_TEXTBOX, InvoiceNumber);
			base.click("newpassenger_hyperlink", Pages.pageObjects.newpassenger_hyperlink);


			while(driver.get().findElement(By.xpath("//button[normalize-space()='Done']")).isDisplayed())
			{
				base.click("newpassenger_hyperlink", Pages.pageObjects.newpassenger_hyperlink);
				break;
			}

//			base.click("newpassenger_hyperlink", Pages.pageObjects.newpassenger_hyperlink);
//			driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//			base.click("newpassenger_hyperlink", pageObjects.newpassenger_hyperlink);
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
			//wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Pages.pageObjects.make_textbox)));
			base.click("make_textbox", Pages.pageObjects.make_textbox);
			base.input("make_textbox", Pages.pageObjects.make_textbox, Make);

			base.click("model_textbox", Pages.pageObjects.model_textbox);
			base.input("model_textbox", Pages.pageObjects.model_textbox, Model);

			base.click("OBJ_Derivative_TEXTBOX", Pages.pageObjects.derivative_textbox);
			base.input("OBJ_Derivative_TEXTBOX", Pages.pageObjects.derivative_textbox, Derivative);

		}
		catch (Exception e){
			e.printStackTrace();
			e.getMessage();
			log.error("<<< Not able to capture ItemDetails " + e.getMessage());

		}
	}

	@And("^User captures DescriptiveData")
	public void user_captures_DescriptiveData() throws Throwable {
		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:data_vin"))));
		base.input("OBJ_Vin_TEXTBOX", Pages.pageObjects.OBJ_Vin_TEXTBOX, generateVin());
	}

	@And("^User captures FinancialDetails (.*)$")
	public void user_captures_FinancialDetails(String GrossCost) throws Throwable {
		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:grossCost"))));
		driver.get().findElement(By.id("mainForm:grossCost")).sendKeys(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE + GrossCost);
		base.WaitForPageLoad(10);
		//base.captureEvidence(CurrentScenario);
	}
	
	@And("^User captures AlertOverride (.*)$")
	public void user_captures_AlertOverride(String Narrative) throws Throwable {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:alerts:0:alert_override"))));
			base.click("OBJ_Override_CHECKBOX", Pages.pageObjects.OBJ_Override_CHECKBOX);
			Thread.sleep(5);
			base.input("OBJ_Narrative_TEXTBOX", Pages.pageObjects.OBJ_Narrative_TEXTBOX, Narrative);
			//base.captureEvidence(CurrentScenario);
		}
		catch (Exception e){
			e.printStackTrace();
			e.getMessage();
			log.error("<<< Not able to capture AlertOverride " + Narrative);
		}
	}

	@And("^User selects Overrridden on AlertStatus$")
	public void user_selects_Overrridden_on_AlertStatus() throws Throwable {
		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:alerts:0:alert_status"))));
		WebElement selectElement = driver.get().findElement(By
				.id("mainForm:alerts:0:alert_status"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("OVERRIDDEN");
	}

	@And("^User clicks on Accept Button$")
	public void user_clicks_on_Accept_Button() throws Throwable {
		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:update"))));
		base.click("OBJ_Accept_BUTTON", Pages.pageObjects.OBJ_Accept_BUTTON);
		Thread.sleep(2);
		try{
			base.click("OBJ_Accept_BUTTON", Pages.pageObjects.OBJ_Accept_BUTTON);
			Thread.sleep(2);
			System.out.println("Accepted from Try block");
		}catch(Exception e){
			System.out.println("Failed to accept from try block");
		}
	}

	@Then("^User Confirms the Loan$")
	public void user_Confirms_the_Loan() throws Throwable {
		//wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:confirmLoan"))));
		base.click("OBJ_ConfirmLoan_BUTTON", Pages.pageObjects.OBJ_ConfirmLoan_BUTTON);
		base.click("OBJ_AcceptForFunding_BUTTON", Pages.pageObjects.OBJ_AcceptForFunding_BUTTON);
		Thread.sleep(5);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", Pages.pageObjects.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(CurrentScenario);
		Thread.sleep(5);
	}
	//__________________________________________________Supplier Payout_________________________________________________________________________________________________
//	@And("^User captures MMCode \"(.*)\" \"(.*)\" \"(.*)\" \"(.*)\"$")
//	public void user_captures_MMCode(String Make, String Model, String Variant, String Year) throws Throwable {
//		Thread.sleep(5000);
//		base.select("OBJ_Make_Dropdown", pageObjects.OBJ_Make_Dropdown, Make);
//		base.WaitForPageLoad(10);
//		base.select("OBJ_Model_Dropdown", pageObjects.OBJ_Model_Dropdown, Model);
//		base.WaitForPageLoad(10);
//		base.select("OBJ_Variant_Dropdown", pageObjects.OBJ_Variant_Dropdown, Variant);
//		base.WaitForPageLoad(10);
//		base.select("OBJ_Year_Dropdown", pageObjects.OBJ_Year_Dropdown, Year);
//		base.WaitForPageLoad(10);
//		base.click("OBJ_MMCodeSelect_HyperLink", pageObjects.OBJ_MMCodeSelect_HyperLink);
//		//base.captureEvidence(CurrentScenario);
//		base.click("OBJ_Populate_Button", pageObjects.OBJ_Populate_Button);
//	}
//	@When("^User clicks skipButton$")
//	public void user_clicks_skipButton() throws Throwable {
//		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:skipButton"))));
//		base.click("OBJ_skipButton", pageObjects.OBJ_skipButton);
//		//base.captureEvidence(CurrentScenario);
//
//	}
//
//
//
//
	@When("^User captures DemoDescriptiveData \"([^\"]*)\"$")
	public void user_captures_DemoDescriptiveData(String Kilometres) throws Throwable {
		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:data_vin"))));
	   	base.input("OBJ_Vin_TEXTBOX", Pages.pageObjects.OBJ_Vin_TEXTBOX, getSaltString());
		base.input("OBJ_RegistrationNumber_TEXTBOX", Pages.pageObjects.OBJ_RegistrationNumber_TEXTBOX, generateRegNumber());
		base.input("OBJ_Kilometres", Pages.pageObjects.OBJ_Kilometres, Kilometres);
		//base.captureEvidence(CurrentScenario);
	}
//
//
//	@When("^User captures UsedDescriptiveData \"([^\"]*)\" \"([^\"]*)\" \"([^\"]*)\"\"([^\"]*)\"$")
//	public void user_captures_UsedDescriptiveData(String Vin, String RegistrationNumber, String ModelYear, String Kilometres) throws Throwable {
//		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:data_vrm"))));
//	    base.input("OBJ_Vin_TEXTBOX", pageObjects.OBJ_Vin_TEXTBOX, Vin);
//		base.input("OBJ_RegistrationNumber_TEXTBOX", pageObjects.OBJ_RegistrationNumber_TEXTBOX, RegistrationNumber);
//		base.input("OBJ_ModelYear_TEXTBOX", pageObjects.OBJ_ModelYear_TEXTBOX, ModelYear);
//		base.input("OBJ_Kilometres", pageObjects.OBJ_Kilometres, Kilometres);
//		//base.captureEvidence(CurrentScenario);
//		}
//
//
//
//
//	@And("^User captures TitleReference (.*)$") //For Only Used_Commercial cars
//	public void user_captures_TitleReference(String TitleReference) throws Throwable {
//		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:title_reference"))));
//		base.input("OBJ_TitleReference_TEXTBOX", pageObjects.OBJ_TitleReference_TEXTBOX, TitleReference);
//		//base.captureEvidence(CurrentScenario);
//	}




	
//////////////////////////////////////////////////Stock Lists from Loan Management///////////////////////////////////////////////////
		
	@When("^User clicks on StockList$")
	public void user_clicks_on_StockList() throws Throwable {
		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("stock_list"))));
		base.click("OBJ_StockList_SubMenu", Pages.pageObjects.OBJ_StockList_SubMenu);
		//base.captureEvidence(CurrentScenario);
	}
		@And("^User searches Identification (.*)$")
	public void User_searches_Identification(String arg) throws Throwable {	
	driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[3]/tbody[1]/tr[1]/td[3]/i[1]")).click();
	WebElement element = driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[13]/tbody[1]/tr[1]/td[1]"));
	element.click();
	//driver.get().findElement(By.xpath("/html[1]/body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[13]/tbody[1]/tr[1]/td[2]/input[1]")).click();
    //WebDriverWait wait = new WebDriverWait(driver.get(),15); 
    //WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.id("stockSearch_identificationFilter_Input")));
	//element.click();
		//base.actions.moveToElement(driver.get().findElement(By.id("stockSearch_identificationFilter_Input"))).click().sendKeys(arg, Keys.ENTER).build().perform();
	base.click("OBJ_identification_Input", Pages.pageObjects.OBJ_identification_Input);
		//base.WaitForPageLoad(2);
		driver.get().findElement(By.xpath("/html[1]/body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[13]/tbody[1]/tr[1]/td[2]/input[1]")).sendKeys(arg, Keys.ENTER);
		//wait.until(ExpectedConditions.elementToBeClickable(By.id("Pages.pageObjects.OBJ_apakTableClear_Button")));
		base.click("OBJ_apakTableClear_Button", Pages.pageObjects.OBJ_apakTableClear_Button);
		//Thread.sleep(30);
		base.click("OBJ_identificationFilter_Input", Pages.pageObjects.OBJ_identificationFilter_Input);
		//driver.get().findElement(By.xpath("//input[@id='stockSearch_identificationFilter_Input']")).sendKeys(arg,Keys.ENTER);		
		////base.captureEvidence(CurrentScenario);
		//Thread.sleep(1000);
		//base.actions.moveToElement(driver.get().findElement(By.xpath("//html/body/form/div/div[6]/div[9]/table/thead/tr[2]/td/table/tbody/tr/td[1]/table[9]/tbody/tr/td[1]"))).click().sendKeys(arg, Keys.ENTER).build().perform();
		//base.WaitForPageLoad(10);
		//base.captureEvidence(CurrentScenario);
	}

	@And("^User selects the StockItem$")
	public void User_selects_StockItem() throws Throwable {		
		base.click("OBJ_StockSelect_LIST", Pages.pageObjects.OBJ_StockSelect_LIST);
		Thread.sleep(2);
		base.click("OBJ_ViewAgreement_BUTTON", Pages.pageObjects.OBJ_ViewAgreement_BUTTON);
		Thread.sleep(2);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", Pages.pageObjects.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(CurrentScenario);
		Thread.sleep(2);	
	}
	
	@Then("^User clicks on Settle$")
	public void User_clicks_Settle() throws Throwable {		
		base.click("OBJ_Settle_BUTTON", Pages.pageObjects.OBJ_Settle_BUTTON);
		Thread.sleep(5);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_Settle_BUTTON", Pages.pageObjects.OBJ_Settle_BUTTON);
		Thread.sleep(5);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", Pages.pageObjects.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(CurrentScenario);
		Thread.sleep(2);
	}
	
	@And("^User clicks on ReceivePayment$")
	public void User_clicks_ReceivePayment() throws Throwable {		
		base.click("OBJ_ReceivePayment_BUTTON", Pages.pageObjects.OBJ_ReceivePayment_BUTTON);
		Thread.sleep(5);
		////base.captureEvidence(CurrentScenario);		
	}
	@When("^User selects alert status$")
	public void user_selects_alert_status() throws Throwable {
	 WebElement selectElement = driver.get().findElement(By
			.id("mainForm:alerts:0:alert_status"));
	Select selectObject = new Select(selectElement);
	selectObject.selectByVisibleText("OVERRIDDEN");
}
	
	@Then("^User clicks on ReverseSettle$")
	public void User_clicks_ReverseSettle() throws Throwable {		
		base.click("OBJ_ReverseSettle_BUTTON", Pages.pageObjects.OBJ_ReverseSettle_BUTTON);
		Thread.sleep(5);
		////base.captureEvidence(CurrentScenario);				
	}
	@Then("^User clicks on Reverse$")
	public void User_clicks_Reverse() throws Throwable {		
		base.click("OBJ_Reverse_BUTTON", Pages.pageObjects.OBJ_Reverse_BUTTON);
		Thread.sleep(5);
		//base.captureEvidence(CurrentScenario);
}
	
	@And("^User captures Alerts \"(.*)\" \"(.*)\"$")
	public void user_captures_Alerts(String Narrative, String ApproverComments) throws Throwable {	
		base.input("OBJ_Narrative_TEXTBOX", Pages.pageObjects.OBJ_Narrative_TEXTBOX, Narrative);
		base.input("OBJ_ApproverComments_TEXTBOX", Pages.pageObjects.OBJ_ApproverComments_TEXTBOX, ApproverComments);
		//base.captureEvidence(CurrentScenario);
	}
	@When("^User clicks on DeconsignAgreement$")
	public void user_clicks_on_DeconsignAgreement() throws Throwable {
		base.click("OBJ_deconsignAgreement_BUTTON", Pages.pageObjects.OBJ_deconsignAgreement_BUTTON);
		//base.captureEvidence(CurrentScenario);
	}
	
	@Then("^User clicks on Deconsign$")
	public void User_clicks_Deconsign() throws Throwable {		
		base.click("OBJ_Deconsign_BUTTON", Pages.pageObjects.OBJ_Deconsign_BUTTON);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_Deconsign_BUTTON", Pages.pageObjects.OBJ_Deconsign_BUTTON);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", Pages.pageObjects.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(CurrentScenario);
	}
	@When("^User clicks on RescindAgreement$")
	public void user_clicks_on_RescindAgreement() throws Throwable {
		base.click("OBJ_rescindAgreement_BUTTON", Pages.pageObjects.OBJ_rescindAgreement_BUTTON);
		//base.captureEvidence(CurrentScenario);
	}

	@And("^User clicks on Rescind$")
	public void User_clicks_Rescind() throws Throwable {		
		base.click("OBJ_Rescind_BUTTON", Pages.pageObjects.OBJ_Rescind_BUTTON);
		//base.captureEvidence(CurrentScenario);
	}	
	@And("^User clicks on SubmitReview$")
	public void User_clicks_SubmitReview() throws Throwable {		
		base.click("OBJ_SubmitReview_BUTTON", Pages.pageObjects.OBJ_SubmitReview_BUTTON);
		//base.captureEvidence(CurrentScenario);
		base.click("OBJ_TransactionDetails_TAB", Pages.pageObjects.OBJ_TransactionDetails_TAB);
		//base.captureEvidence(CurrentScenario);
		Thread.sleep(2);
	}

@When("^User clicks on Rescindsubmit$")
public void user_clicks_on_Rescindsubmit() throws Throwable {
	base.click("OBJ_Rescind_Button", Pages.pageObjects.OBJ_Rescind_Button);
	//base.captureEvidence(CurrentScenario);
}

@AfterClass
public void quit() throws Throwable {
		closeBrowser();
	}
}