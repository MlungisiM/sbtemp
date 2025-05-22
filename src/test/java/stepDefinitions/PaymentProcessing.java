package stepDefinitions;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import common.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import org.testng.ITestListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.UserDefinedException;
import utility.testlistener;
//import com.thoughtworks.selenium.Wait;


@Listeners(testlistener.class)
public class PaymentProcessing extends base {


	//////////////////////////////////////////////////Make a Payment from Payment Processing///////////////////////////////////////////////////
	

	@Given("^User navigates to Payment Processing$")
	public void user_navigates_to_Payment_Processing() throws Throwable {
		base.click("OBJ_PaymentProcessing_MENU", WFSObjectsDefinition.OBJ_PaymentProcessing_MENU);
	}

	@When("^User clicks on Quick Receive Payment$")
	public void user_clicks_on_Quick_Receive_Payment() throws Throwable {
		base.click("OBJ_QuickReceivePayment_SubMenu", WFSObjectsDefinition.OBJ_QuickReceivePayment_SubMenu);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	
	@When("^User clicks on Quick Request Payment$")
	public void user_clicks_on_Quick_Request_Payment() throws Throwable {
		base.click("OBJ_QuickRequestPayment_SubMenu", WFSObjectsDefinition.OBJ_QuickRequestPayment_SubMenu);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}


	@And("^User selects PaymentOrgType (.*)$")
	public void user_selects_PaymentOrgType(String PaymentOrgType) throws Throwable {	
		Thread.sleep(2);
		base.select("OBJ_PaymentOrgType_Dropdown", WFSObjectsDefinition.OBJ_PaymentOrgType_Dropdown, PaymentOrgType);
		base.WaitForPageLoad(15);
		try{
			if(PaymentOrgType.equals("Dealer")){
				base.click("OBJ_OrgDealerSearch_BUTTON", WFSObjectsDefinition.OBJ_OrgDealerSearch_BUTTON);
			}
			else if(PaymentOrgType.equals("Supplier")){
				base.click("OBJ_OrgSupplierSearch_BUTTON", WFSObjectsDefinition.OBJ_OrgSupplierSearch_BUTTON);
			}
			base.WaitForPageLoad(17);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the PaymentOrgType " +PaymentOrgType + " >>> " + e.getMessage());	
		}
	}
	
	@And("^User captures Organisation (.*)$")
	public void user_captures_Organisation(String Organisation) throws Throwable {
		base.select("OBJ_Dealerslist_Dropdown", WFSObjectsDefinition.OBJ_Dealerslist_Dropdown, "100");
		base.WaitForPageLoad(5);
		try{
			if(Organisation.equals("HavalSA")){
				base.click("OBJ_SelectSupplier_HavalSA", WFSObjectsDefinition.OBJ_SelectSupplier_HavalSA);
			}
			else if(Organisation.equals("MahindraSA")){
				base.click("OBJ_SelectSupplier_MahindraSA", WFSObjectsDefinition.OBJ_SelectSupplier_MahindraSA);
			}
			else if(Organisation.equals("Motolink")){
				base.click("OBJ_idColumn0_Motolink", WFSObjectsDefinition.OBJ_idColumn0_Motolink);
			}
			else if(Organisation.equals("Kelston")){
				base.click("OBJ_idColumn4_Kelston", WFSObjectsDefinition.OBJ_idColumn4_Kelston);
			}
			else if(Organisation.equals("Avura")){
				base.click("OBJ_idColumn5_Avura", WFSObjectsDefinition.OBJ_idColumn5_Avura);
			}
			else if(Organisation.equals("TiffanyCars")){
				base.click("OBJ_idColumn1_TiffanyCars", WFSObjectsDefinition.OBJ_idColumn1_TiffanyCars);
			}
			base.click("OBJ_Select_BUTTON", WFSObjectsDefinition.OBJ_Select_BUTTON);
			base.WaitForPageLoad(5);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the Organisation " +Organisation + " >>> " + e.getMessage());	
		}
	}

	@And("^User selects DebitCredit (.*)$")
	public void user_selects_DebitCredit(String DebitCredit) throws Throwable {
		base.select("OBJ_DebitCredit_Dropdown", WFSObjectsDefinition.OBJ_DebitCredit_Dropdown, DebitCredit);
		base.WaitForPageLoad(10);
	}

	@And("^User captures CashPosting (.*)$")
	public void user_captures_CashPosting(String CashPosting) throws Throwable {
		driver.get().findElement(By.id("mainForm:postingAmount")).sendKeys(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE +CashPosting);
		try {
			base.click("OBJ_PostingReference_TEXTBOX", WFSObjectsDefinition.OBJ_PostingReference_TEXTBOX);
			System.out.println("Cash posted successfully through try block");
		}catch(Exception e) {
			System.out.println("Cash not posted successfully");
		}
		base.WaitForPageLoad(10);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@And("^User captures GlobalSearch \"([^\"]*)\"$")
	public void user_captures_GlobalSearch(String GlobalSearch) throws Throwable {
		driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement element = driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[10]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[1]/tbody[1]/tr[1]/td[1]"));
		element.click();
		driver.get().findElement(By.id("mainForm:cashPostingTransactionTable:globalSearch")).sendKeys(GlobalSearch,Keys.ENTER);
		Thread.sleep(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.click("OBJ_TransactionSelect_CHECKBOX1", WFSObjectsDefinition.OBJ_TransactionSelect_CHECKBOX1);
		Thread.sleep(5);
		base.click("OBJ_TransactionSelect_CHECKBOX2", WFSObjectsDefinition.OBJ_TransactionSelect_CHECKBOX2);
		Thread.sleep(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);

	}
	
	@And("^User Selects All Transaction$")
	public void user_Selects_All_Transaction() throws Throwable {
		base.click("OBJ_TransactionSelect_CHECKBOX1", WFSObjectsDefinition.OBJ_TransactionSelect_CHECKBOX1);
		Thread.sleep(3);
		base.click("OBJ_TransactionSelect_CHECKBOX2", WFSObjectsDefinition.OBJ_TransactionSelect_CHECKBOX2);
		Thread.sleep(3);
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}

	@Then("^User posts the Transaction$")
	public void user_posts_the_Transaction() throws Throwable {
		base.click("OBJ_AddRecvPymt_BUTTON", WFSObjectsDefinition.OBJ_AddRecvPymt_BUTTON);
		Thread.sleep(2);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.click("OBJ_PostRecvPymt_BUTTON", WFSObjectsDefinition.OBJ_PostRecvPymt_BUTTON);
		Thread.sleep(2);
		base.checkAlert_Accept();
		base.WaitForPageLoad(16);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}


///////////////////////////////////////////////////////////////Quick Write Off from Payment Processing///////////////////////////////
@When("^User clicks on Quick Write Off$")
public void user_clicks_on_Quick_Write_Off() throws Throwable {
	base.click("OBJ_QuickWriteOff_SubMenu", WFSObjectsDefinition.OBJ_QuickWriteOff_SubMenu);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User selects PaymentCategory <PaymentCategory >$")
public void user_selects_PaymentCategory_PaymentCategory() throws Throwable {
   	WebElement selectElement = driver.get().findElement(By.id("mainForm:paymentCategory"));
	 		Select selectObject = new Select(selectElement);
		 	selectObject.selectByIndex(0);
		 		}
@When("^User selects PaymentCategory Irrecoverable$")
public void user_selects_PaymentCategory_Irrecoverable() throws Throwable {
	WebElement selectElement = driver.get().findElement(By.id("mainForm:paymentCategory"));
	 		Select selectObject = new Select(selectElement);
		 	selectObject.selectByIndex(1);
}
@When("^User selects PaymentCategory Other$")
public void user_selects_PaymentCategory_Other() throws Throwable {
	WebElement selectElement = driver.get().findElement(By.id("mainForm:paymentCategory"));
	 		Select selectObject = new Select(selectElement);
		 		selectObject.selectByIndex(2);
}

	@When("^User captures WriteOffAmount (\\d+)$")
	public void user_captures_WriteOffAmount(String WriteOffAmount) throws Throwable {
		base.input("OBJ_WriteOffAmount_TEXTBOX", WFSObjectsDefinition.OBJ_WriteOffAmount_TEXTBOX, WriteOffAmount);

		try {
			base.click("OBJ_PostingReference_TEXTBOX", WFSObjectsDefinition.OBJ_PostingReference_TEXTBOX);
			System.out.println("Cash posted successfully through try block");
		} catch (Exception e) {
			System.out.println("Cash not posted successfully");

		}
		base.WaitForPageLoad(10);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);}

	}

	@When("^User clicks enter on effective date$")
	public void user_clicks_enter_on_effective_date() throws Throwable {
	  driver.get().findElement(By.id("mainForm:effectiveDate")).sendKeys(Keys.ENTER);
	//base.click("OBJ_Done_BUTTON", WFSObjectsDefinition.OBJ_Done_BUTTON);
	Thread.sleep(5);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
///////////////////////////////////////////////////////////////Write Off Payment///////////////////////////////////////////////
@When("^User clicks on Write Off Payment$")
public void user_clicks_on_Write_Off_Payment() throws Throwable {
	base.click("OBJ_WriteOffPayment", WFSObjectsDefinition.OBJ_WriteOffPayment);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@And("^User captures WriteOffInterest (.*)$")
public void user_captures_WriteOffInterest(String WriteOffInterest) throws Throwable {
	driver.get().findElement(By.id("mainForm:postingAmount")).sendKeys(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE +WriteOffInterest);
	try {
		base.click("OBJ_PostingReference_TEXTBOX", WFSObjectsDefinition.OBJ_PostingReference_TEXTBOX);
		
		System.out.println("Cash posted successfully through try block");
	}catch(Exception e) {
		System.out.println("Cash not posted successfully");
	}
	base.WaitForPageLoad(10);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@And("^User captures GlobalSearch1 \"([^\"]*)\"$")
public void user_captures_GlobalSearch1(String GlobalSearch1) throws Throwable {
	driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	WebElement element = driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[10]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[1]/tbody[1]/tr[1]/td[1]"));
	element.click();
	driver.get().findElement(By.id("mainForm:cashPostingTransactionTable:globalSearch")).sendKeys(GlobalSearch1,Keys.ENTER);
	Thread.sleep(5);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
	base.click("OBJ_TransactionSelect_CHECKBOX1", WFSObjectsDefinition.OBJ_TransactionSelect_CHECKBOX1);
	Thread.sleep(5);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
}





