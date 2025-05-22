package stepDefinitions;

import common.base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

//import com.gargoylesoftware.htmlunit.javascript.background.JavaScriptExecutor;
import org.testng.ITestListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.UserDefinedException;
import utility.testlistener;

import java.time.Duration;


@Listeners(testlistener.class)
public class SuppOrgsandLimits extends base {

	/////////////////////////////////////////////////////////////////////////Maintain Dealer details from Administration///////////////////////////////////////
@Given("^User navigates to Administration2a$")
	public void user_navigates_to_Administration1() throws Throwable {
	base.click("OBJ_Administration_Menu", WFSObjectsDefinition.OBJ_Administration_Menu);
	}

@When("^User clicks IdColumn\"([^\"]*)\"$")
public void user_clicks_IdColumn(String IdColumn) throws Throwable {
	base.select("OBJ_Dealerslist_Dropdown", WFSObjectsDefinition.OBJ_Dealerslist_Dropdown, "100");
			driver.get().findElement(By.id("apakTableGoNextButton")).click();
			base.WaitForPageLoad(5);
			try{
				if(IdColumn.equals("LUFOCARSTEST")){
					base.click("OBJ_IdColumn62", WFSObjectsDefinition.OBJ_IdColumn62);
					//driver.findElement(By.xpath("//span[text()='LUFOCARSTEST'])[1]")).click();
				}
				else if(IdColumn.equals("TiffanyCars")){
					base.click("OBJ_idColumn1_TiffanyCars", WFSObjectsDefinition.OBJ_idColumn1_TiffanyCars);
					//driver.findElement(By.id("mainForm:organisationTable:1:idColumn")).click();
				}
				else if(IdColumn.equals("Avura")){
					base.click("OBJ_idColumn5_Avura", WFSObjectsDefinition.OBJ_idColumn5_Avura);
					//driver.findElement(By.id("mainForm:organisationTable:5:idColumn")).click();
				}
				else if(IdColumn.equals("Kelston")){
					base.click("OBJ_idColumn4_Kelston", WFSObjectsDefinition.OBJ_idColumn4_Kelston);
					//driver.findElement(By.id("mainForm:organisationTable:4:idColumn")).click();
				}
			base.WaitForPageLoad(5);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to select the IdColumn " +IdColumn + " >>> " + e.getMessage());
			}		
				}	
@When("^User clicks Supplier\"([^\"]*)\"$")
public void user_clicks_Supplier(String Supplier) throws Throwable {
	base.select("OBJ_SupplierListDrop_down", WFSObjectsDefinition.OBJ_SupplierListDrop_down, "100");
			base.WaitForPageLoad(5);
			try{
				if(Supplier.equals("TATASATest")){
					base.click("OBJ_idColum33_Supplier", WFSObjectsDefinition.OBJ_idColum33_Supplier);
					
				}
				else if(Supplier.equals("RenaultSA")){
					base.click("OBJ_idColum0_Supplier", WFSObjectsDefinition.OBJ_idColum0_Supplier);
					
				}
				else if(Supplier.equals("TACSA")){
					base.click("OBJ_idColum1_Supplier", WFSObjectsDefinition.OBJ_idColum1_Supplier);
					
				}
				else if(Supplier.equals("HavalSA")){
					base.click("OBJ_idColum3_Supplier", WFSObjectsDefinition.OBJ_idColum3_Supplier);
					
				}
			base.WaitForPageLoad(5);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to select the Supplier " +Supplier + " >>> " + e.getMessage());
			}		
				}	
@When("^User clicks Edit$")
public void user_clicks_Edit() throws Throwable {
	base.click("OBJ_amendButton", WFSObjectsDefinition.OBJ_amendButton);
	//driver.findElement(By.xpath("//input[@id='mainForm:amendButton]")).click();
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^User captures details \"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_details(String VATNumber, String TradingAs) throws Throwable {
	base.input("OBJ_company_VATNumber", WFSObjectsDefinition.OBJ_company_VATNumber, VATNumber);
	base.WaitForPageLoad(5);
	//driver.findElement(By.id("mainForm:tradingName")).sendKeys(Keys.ENTER);
	base.input("OBJ_trading_Name", WFSObjectsDefinition.OBJ_trading_Name, TradingAs);
	//captureEvidence(BaseStepDefs.CurrentScenario);
	driver.get().findElement(By.id("mainForm:globalSupplierSave")).click();
	}

@When("^User clicks Save$")
public void user_clicks_Save() throws Throwable {
	driver.get().findElement(By.xpath("//input[@id='mainForm:globalDealerSave']")).click();
	//base.click("OBJ_globalDealingCompanySave", WFSObjectsDefinition.OBJ_globalDealingCompanySave);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);

}

}
