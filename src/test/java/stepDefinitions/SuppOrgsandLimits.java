package stepDefinitions;


import Pages.pageObjects;
import io.cucumber.java.en.Given;
import org.openqa.selenium.By;
import common.base;
import utility.UserDefinedException;
import io.cucumber.java.en.When;

import static stepDefinitions.BaseStepDefs.CurrentScenario;

public class SuppOrgsandLimits extends base {

/////////////////////////////////////////////////////////////////////////Maintain Dealer details from Administration///////////////////////////////////////	
@Given("^User navigates to Administration2a$")
	public void user_navigates_to_Administration1() throws Throwable {
	base.click("OBJ_Administration_Menu", pageObjects.OBJ_Administration_Menu);
	}

@When("^User clicks IdColumn\"([^\"]*)\"$")
public void user_clicks_IdColumn(String IdColumn) throws Throwable {
	base.select("OBJ_Dealerslist_Table", pageObjects.OBJ_Dealerslist_Dropdown, "100");
			driver.get().findElement(By.id("apakTableGoNextButton")).click();
			base.WaitForPageLoad(5);
			try{
				if(IdColumn.equals("LUFOCARSTEST")){
					base.click("OBJ_IdColumn62", pageObjects.OBJ_IdColumn62);
					//driver.get().findElement(By.xpath("//span[text()='LUFOCARSTEST'])[1]")).click();
				}
				else if(IdColumn.equals("TiffanyCars")){
					base.click("OBJ_idColumn1_TiffanyCars", pageObjects.OBJ_idColumn1_TiffanyCars);
					//driver.get().findElement(By.id("mainForm:organisationTable:1:idColumn")).click();
				}
				else if(IdColumn.equals("Avura")){
					base.click("OBJ_idColumn5_Avura", pageObjects.OBJ_idColumn5_Avura);
					//driver.get().findElement(By.id("mainForm:organisationTable:5:idColumn")).click();
				}
				else if(IdColumn.equals("Kelston")){
					base.click("OBJ_idColumn4_Kelston", pageObjects.OBJ_idColumn4_Kelston);
					//driver.get().findElement(By.id("mainForm:organisationTable:4:idColumn")).click();
				}
			base.WaitForPageLoad(5);
			//base.captureEvidence(CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to select the IdColumn " +IdColumn + " >>> " + e.getMessage());
			}		
				}	
@When("^User clicks Supplier\"([^\"]*)\"$")
public void user_clicks_Supplier(String Supplier) throws Throwable {
	base.select("OBJ_SupplierListDrop_down", pageObjects.OBJ_SupplierListDrop_down, "100");
			base.WaitForPageLoad(5);
			try{
				if(Supplier.equals("TATASATest")){
					base.click("OBJ_idColum33_Supplier", pageObjects.OBJ_idColum33_Supplier);
					
				}
				else if(Supplier.equals("RenaultSA")){
					base.click("OBJ_idColum0_Supplier", pageObjects.OBJ_idColum0_Supplier);
					
				}
				else if(Supplier.equals("TACSA")){
					base.click("OBJ_idColum1_Supplier", pageObjects.OBJ_idColum1_Supplier);
					
				}
				else if(Supplier.equals("HavalSA")){
					base.click("OBJ_idColum3_Supplier", pageObjects.OBJ_idColum3_Supplier);
					
				}
			base.WaitForPageLoad(5);
			//base.captureEvidence(CurrentScenario);
			}catch (Exception e){
				throw new UserDefinedException("<<< Not able to select the Supplier " +Supplier + " >>> " + e.getMessage());
			}		
				}	
@When("^User clicks Edit$")
public void user_clicks_Edit() throws Throwable {
	base.click("OBJ_amendButton", pageObjects.OBJ_amendButton);
	//driver.get().findElement(By.xpath("//input[@id='mainForm:amendButton]")).click();
	//base.captureEvidence(CurrentScenario);
}
@When("^User captures details \"([^\"]*)\"\"([^\"]*)\"$")
public void user_captures_details(String VATNumber, String TradingAs) throws Throwable {
	base.input("OBJ_company_VATNumber", pageObjects.OBJ_company_VATNumber, VATNumber);
	base.WaitForPageLoad(5);
	//driver.get().findElement(By.id("mainForm:tradingName")).sendKeys(Keys.ENTER);
	base.input("OBJ_trading_Name", pageObjects.OBJ_trading_Name, TradingAs);
	captureEvidence(CurrentScenario);
	driver.get().findElement(By.id("mainForm:globalSupplierSave")).click();
	}

@When("^User clicks Save$")
public void user_clicks_Save() throws Throwable {
	driver.get().findElement(By.xpath("//input[@id='mainForm:globalDealerSave']")).click();
	//base.click("OBJ_globalDealingCompanySave", pageObjects.OBJ_globalDealingCompanySave);
	//base.captureEvidence(CurrentScenario);

}

}
