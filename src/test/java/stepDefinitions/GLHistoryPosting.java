package stepDefinitions;

import common.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import org.testng.ITestListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.testlistener;

import java.time.Duration;

@Listeners(testlistener.class)
public class GLHistoryPosting extends base {
	String screenshotName = "";
	

	///////////////////////////////////////////////////Searching of Loan from StockSearch///////////////////////////////////////////////////
@Given("^Enter Loan VIN number(.*)$")
	public void enter_loan_vin_number(String VINNumber) throws Throwable {
	
	
		Thread.sleep(2L);
		//base.WaitForPageLoad(30);
		base.input("OBJ_StockSearch_TEXTBOX", WFSObjectsDefinition.OBJ_StockSearch_TEXTBOX, VINNumber);
		//base.captureEvidence(screenshotName);
		WebElement textbox = driver.get().findElement(By
				.id("mainForm:globalSearchInput"));
		textbox.sendKeys(Keys.ENTER);
	}
	
	/*@When("^User Clicks Search Button$")
	public void clicks_search_button() throws Throwable{
		Thread.sleep(1000);
		base.click("OBJ_Search_Button" ,WFSObjectsDefinition.OBJ_Search_Button);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);*/
	
	
	@And("^User Clicks Loan VIN Number$")
	public void user_clicks_loan_vin_number()throws Throwable
	{
		driver.get().findElement(By.className("stockHeader")).click();
		//base.click("OBJ_stockHeader", WFSObjectsDefinition.OBJ_stockHeader);
	}
	@When("^User Clicks Live status$")
	public void user_Clicks_Live_status() throws Throwable {
		{
		driver.get().findElement(By.xpath("//body/form[@id='mainForm']/div[1]/main[1]/div[2]/div[5]/div[2]/div[4]/div[1]/div[1]/div[1]/span[1]")).click();
		Thread.sleep(1000);}
}
	
	@And("^User Clicks Options$")
	public void user_clicks_options() throws Throwable
	{
		driver.get().findElement(By.className("stockSearchMenuItem")).click();
		//base.click("OBJ_Options_Link", WFSObjectsDefinition.OBJ_Options_Link);
	}
	
	@And("^User Clicks GL Options$")
	public void user_clicks_gl_options() throws Throwable
	{
		driver.get().findElement(By.id("mainForm:glHistoryButton")).click();
		//base.click("OBJ_GLHistory_Button",WFSObjectsDefinition.OBJ_GLHistory_Button);
	}
	
	@And("^User Selects Details$")
	public void user_selects_details() throws Throwable
	{
		driver.get().findElement(By.xpath("//body/form[@id='mainForm']/div[1]/main[1]/div[2]/div[4]/div[1]/div[1]/div[2]/div[1]/input[1]")).click();
		//base.click("OBJ_summaryDisplayDescNomRadio", WFSObjectsDefinition.OBJ_summaryDisplayDescNomRadio);
		//base.captureEvidence(screenshotName);
	}
	
	@Then("^User Clicks Search button for posting Mapping Details$")
	public void user_Clicks_Search_button_for_posting_Mapping_Details() throws Throwable {
	   	driver.get().findElement(By.id("mainForm:trialBalanceSearchButtonLink")).click();
	   	//base.captureEvidence(screenshotName);
		//base.click("Confirm search",WFSObjectsDefinition.OBJ_trialBalanceSearchButtonLink);
	}
///////////////////////////////////////////////////Apply SAU on Loan from StockSearch///////////////////////////////////////////////////
	   	@When("^User Clicks Apply SAU Options$")
	   	public void user_Clicks_Apply_SAU_Options() throws Throwable {
	   	driver.get().findElement(By.id("mainForm:sauAgreementButton")).click();
		//base.captureEvidence(screenshotName, getDriver());
	   	}
///////////////////////////////////////////////////Reverse SAU on Loan from StockSearch///////////////////////////////////////////////////
	   	@When("^User Clicks Reverse SAU Options$")
	   	public void user_Clicks_Reverse_SAU_Options() throws Throwable {
	   		base.click("OBJ_Reverse_SAU_Options" ,WFSObjectsDefinition.OBJ_Reverse_SAU_Options);
			//base.captureEvidence();
	   	}
	   	@Then("^User Clicks on Reverse Button$")
	   	public void user_Clicks_on_Reverse_Button() throws Throwable {
	   		base.click("OBJ_Reverse_Button" ,WFSObjectsDefinition.OBJ_Reverse_Button);
		   	//base.captureEvidence(screenshotName, base.ge);

	}
	   	@When("^User Clicks Reverse SAU Button$")
	   	public void user_Clicks_ReverseSAU_Button() throws Throwable {
	   	driver.get().findElement(By.id("mainForm:reverseSauAgreementButton")).click();
	  		//base.click("OBJ_ReverseSAU_Button" ,WFSObjectsDefinition.OBJ_ReverseSAU_Button);
		   	//base.captureEvidence(BaseStepDefs.CurrentScenario);

}
///////////////////////////////////////////////////Plan Transfer on Loan from StockSearch///////////////////////////////////////////////////
	   	@When("^User Clicks Plan Transfer Option$")
	   	public void user_Clicks_Plan_Transfer_Option() throws Throwable {
	   		driver.get().findElement(By.id("mainForm:transferAgreementButton")).click();
			//base.click("OBJ_GLHistory_Button",WFSObjectsDefinition.OBJ_GLHistory_Button);
		 	//base.captureEvidence(BaseStepDefs.CurrentScenario);
		 	
	   	}
	   	
	   	@When("^User Clicks on Demo Asset$")
	   	public void user_Clicks_on_Demo_Asset() throws Throwable {
	   		//driver.findElement(By.id("mainForm:selectionTable:0:reference")).click();
	   		driver.get().findElement(By.id("mainForm:selectionTable:1:reference")).click();
	   		driver.get().findElement(By.id("mainForm:selectButton")).click();
	   		driver.get().findElement(By.id("mainForm:items:0:itemLink")).click();
			//base.click("OBJ_DemoAsset",WFSObjectsDefinition.OBJ_DemoAsset);
		 	//base.captureEvidence(BaseStepDefs.CurrentScenario);
	   	}
	   	@When("^User Clicks on Used Asset$")
	   	public void user_Clicks_on_Used_Asset() throws Throwable {
	   		driver.get().findElement(By.id("mainForm:selectionTable:0:j_id_3b")).click();
	   		driver.get().findElement(By.id("mainForm:selectButton")).click();
	   		driver.get().findElement(By.id("mainForm:items:0:itemLink")).click();
	   		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	   	
}
	   	@When("^User captures DemoDescriptiveData\"([^\"]*)\" \"([^\"]*)\"$")
		public void user_captures_DemoDescriptiveData(String RegistrationNumber, String Kilometres) throws Throwable {
		   	base.input("OBJ_RegistrationNumber_TEXTBOX", WFSObjectsDefinition.OBJ_RegistrationNumber_TEXTBOX, RegistrationNumber);
			base.input("OBJ_Kilometres", WFSObjectsDefinition.OBJ_Kilometres, Kilometres);
			driver.get().findElement(By.id("mainForm:update")).click();
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
		}
	   	@When("^User captures UsedDescriptiveData\"([^\"]*)\"$")
		public void user_captures_UsedDescriptiveData(String ModelYear) throws Throwable {
		    base.input("OBJ_ModelYear_TEXTBOX", WFSObjectsDefinition.OBJ_ModelYear_TEXTBOX, ModelYear);
		   	//base.captureEvidence(BaseStepDefs.CurrentScenario);
		   	Thread.sleep(1000);
}

	   	@When("^User captures ItemDetails\"([^\"]*)\"$")
	   	public void user_captures_ItemDetails(String Derivative) throws Throwable {
	   	base.input("OBJ_Derivative_TEXTBOX", WFSObjectsDefinition.OBJ_Derivative_TEXTBOX, Derivative);
	   	 driver.get().findElement(By.id("mainForm:update")).click();
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

	   	@Then("^User clicks on Transfer Button$")
	   	public void user_clicks_on_Transfer_Button() throws Throwable {
	   	driver.get().findElement(By.id("mainForm:transferButton")).click();
	   	//base.click("OBJ_transfer_Button", WFSObjectsDefinition.OBJ_transfer_Button);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
}