package stepDefinitions;


import pages.pageObjects;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import common.base;
import utility.UserDefinedException;
import io.cucumber.java.en.When;

public class SuppOrgsandLimits extends base {

/////////////////////////////////////////////////////////////////////////Maintain Dealer details from Administration///////////////////////////////////////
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
					base.click("Kelston_dealer", pageObjects.Kelston_dealer);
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
	base.input("OBJ_trading_Name", pageObjects.OBJ_trading_Name, TradingAs);
	}

@Then("^User clicks dealer save$")
public void user_clicks_dealer_save() throws Throwable {
	try {
		base.click("Global_DealerSave_Button", pageObjects.Global_DealerSave_Button);
		log.info("Dealer save button clicked");
	}
	catch (Exception e){
		System.out.println("unable to click dealer save:" +e.getMessage());
		log.error("unable to click dealer save:" +e.getMessage());
	}
}

	@Then("^User clicks supplier save$")
	public void user_clicks_supplier_save() throws Throwable {
        try {
            base.click("OBJ_globalSupplierSave", pageObjects.OBJ_globalSupplierSave);
			log.info("Supplier save button clicked");
        } catch (Exception e) {
			System.out.println("unable to click dealer save:" +e.getMessage());
			log.error("unable to click dealer save:" +e.getMessage());
        }
    }

}
