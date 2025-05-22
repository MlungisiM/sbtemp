package stepDefinitions;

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

import java.time.Duration;
//import com.thoughtworks.selenium.Wait;


@Listeners(testlistener.class)
public class PostSundry extends base {

	//////////////////////////////////////////////////Post Fees sundry credit to dealer directly///////////////////////////////////////////////////
	
	@Given("^User navigates to Payment Processing Menu$")
	public void user_navigates_to_Payment_Processing_Menu() throws Throwable {
		base.click("OBJ_Payment_Processing_Menu", WFSObjectsDefinition.OBJ_Payment_Processing_Menu);
	}

	@When("^User clicks on Sundry$")
	public void user_clicks_on_Sundry() throws Throwable {
		base.click("OBJ_Sundry_SubMenu", WFSObjectsDefinition.OBJ_Sundry_SubMenu);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@When("^selects  IdColumn \"([^\"]*)\"$")
	public void selects_IdColumn(String arg1) throws Throwable {
			base.select("OBJ_dealerTable_page", WFSObjectsDefinition.OBJ_dealerTable_page, "100");
			try{
				if(arg1.equals("Motolink")){
					driver.get().findElement(
							By.id("mainForm:dealerTable:6:idColumn"))
							.click();
				}
				else if(arg1.equals("HavalSA")){
					driver.get().findElement(
							By.id("mainForm:dealerTable:3:idColumn"))
							.click();
				}
				else if(arg1.equals("MadibengAuto")){
					driver.get().findElement(
							By.id("mainForm:dealerTable:8:idColumn"))
							.click();
				}
				else if(arg1.equals("MahindraSA")){
					driver.get().findElement(
							By.id("mainForm:dealerTable:2:idColumn"))
							.click();
				}
			base.WaitForPageLoad(5);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to select the arg1 " +arg1 + " >>> " + e.getMessage());
			}		
	}

@When("^User Clicks Select Organisation$")
public void user_Clicks_Select_Organisation() throws Throwable {
		driver.get().findElement(By.xpath("//input[@id='mainForm:selectOrganisation']")).click();
				 
		
	}	
	
	@When("^User captures Invoice Number in the TEXTBOX \"([^\"]*)\"$")
	public void user_captures_Invoice_Number_in_the_TEXTBOX(String arg1) throws Throwable {
		base.input("OBJ_InvoiceNumber", WFSObjectsDefinition.OBJ_InvoiceNumber, arg1);
		base.click("OBJ_Organisation", WFSObjectsDefinition.OBJ_Organisation);
		//driver.findElement(By.id("mainForm:organisation")).sendKeys(Keys.ENTER);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@And("^User selects To(.*)$")
	public void user_selects_To(String To) throws Throwable {
		driver.get().findElement(By.xpath("//select[@id='mainForm:organisationSelection']")).sendKeys(To, Keys.ENTER);
		//WebElement selectElement = driver.findElement(
				//By.xpath("//select[@id='mainForm:organisationSelection']"));
				//Select selectObject = new Select(selectElement);
		//selectObject.selectByVisibleText("BAIC");
		//base.select("OBJ_Organisation_Selection", WFSObjectsDefinition.OBJ_Organisation_Selection, To);
				base.WaitForPageLoad(10);
				//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@And("^User selects DebitCredit1 (.*)$")
	public void user_selects_DebitCredit1(String DebitCredit) throws Throwable {
		//base.select("OBJ_DebitCredit_Dropdown", WFSObjectsDefinition.OBJ_DebitCredit_Dropdown, DebitCredit);
		//base.WaitForPageLoad(10);
		base.select("OBJ_debitCredit", WFSObjectsDefinition.OBJ_debitCredit, DebitCredit);
		//base.select("OBJ_debitCreditSelection_Dropdown", WFSObjectsDefinition.OBJ_debitCreditSelection_Dropdown, "DebitCredit");
		//driver.findElement(
				//By.xpath("//select[@id='mainForm:debitCreditSelection']"))
				//.click();	
			base.WaitForPageLoad(10);
	}
	@And("^User selects Taxable (.*)$")
	public void user_selects_Taxable(String Taxable) throws Throwable {
		base.select("OBJ_taxSelection_Dropdown", WFSObjectsDefinition.OBJ_taxSelection_Dropdown, Taxable);
		base.WaitForPageLoad(10);
	}
	@And("^User selects Timing (.*)$")
	public void user_selects_Timing(String Timing) throws Throwable {
		driver.get().findElement(By.xpath("//select[@id='mainForm:timingSelection']")).sendKeys(Timing, Keys.ENTER);
		//base.select("OBJ_timingSelection_Dropdown", WFSObjectsDefinition.OBJ_timingSelection_Dropdown, Timing);
		base.WaitForPageLoad(10);
}
	@And("^User selects Item Category (.*)$")
	public void user_selects_Item_Category(String ItemCategory) throws Throwable {
		WebElement selectElement = driver.get().findElement(By
				.id("mainForm:itemCategorySelection"));
		try{
			if(ItemCategory.equals("Administration Fee")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Administration Fee");
			}
			else if(ItemCategory.equals("Interest")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Interest");
			}
			else if(ItemCategory.equals("Regular Fee 1")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Regular Fee 1");
			}
			else if(ItemCategory.equals("Sundry")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Sundry");;
			}
			else if(ItemCategory.equals("Initial Documentation Fee")){
				Select selectObject = new Select(selectElement);
				selectObject.selectByVisibleText("Initial Documentation Fee");;
			}
		base.WaitForPageLoad(5);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}catch (Exception e){
			throw new UserDefinedException("<<< Not able to select the ItemCategory " +ItemCategory + " >>> " + e.getMessage());
		}		
		
}

	@And("^User captures Cost (.*)$")
	public void user_captures_Cost(String Cost) throws Throwable {
		base.input("OBJ_costInput", WFSObjectsDefinition.OBJ_costInput, Cost);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		base.WaitForPageLoad(10);
	}
		@When("^Clicks Add Item$")
		public void clicks_Add_Item() throws Throwable {
			base.click("OBJ_addItemButton", WFSObjectsDefinition.OBJ_addItemButton);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
			base.WaitForPageLoad(10);
		
		
	
}
	@And("^User clicks on Apply$")
	public void user_clicks_on_Apply() throws Throwable {
		driver.get().findElement(
				By.xpath("//input[@id='mainForm:applyButton']"))
				.click();	
		//base.click("OBJ_Apply", WFSObjectsDefinition.OBJ_Apply);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		
}
//////////////////////////////////////////////////Sundry from Stock Search///////////////////////////////////////////////////
	@And("^capture Loan VIN Number(.*)$")
	public void capture_Loan_Vin_Number(String VINNumber) throws Throwable

	{   
		Thread.sleep(2L);
		base.input("OBJ_StockSearch_TEXTBOX", WFSObjectsDefinition.OBJ_StockSearch_TEXTBOX,VINNumber);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		WebElement textbox = driver.get().findElement(By
				.id("mainForm:globalSearchInput"));
		textbox.sendKeys(Keys.ENTER);
	}	
	@And("^User Clicks Loan VIN Number1$")
	public void user_clicks_loan_vin_number1()throws Throwable
	{
		driver.get().findElement(By.className("stockHeader")).click();
		
	}
	
	@And("^User Clicks Options1$")
	public void user_clicks_options1() throws Throwable	{
		driver.get().findElement(By.className("stockSearchMenuItem")).click();
		
	}

	@When("^User clicks Sundry Options$")
	public void user_clicks_Sundry_Options() throws Throwable {
		base.click("OBJ_Sundry_BUTTON", WFSObjectsDefinition.OBJ_Sundry_BUTTON);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@Then("^Clicks Submit For Review Button$")
	public void clicks_Submit_For_Review_Button() throws Throwable {
		base.click("OBJ_Submit_for_Review_Button", WFSObjectsDefinition.OBJ_Submit_for_Review_Button);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
		
}
