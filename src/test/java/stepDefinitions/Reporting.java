package stepDefinitions;

import java.time.Duration;

import common.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.ITestListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.testlistener;

@Listeners(testlistener.class)
public class Reporting extends base{

	//////////////////////////////////////////////////Pulling of Reports///////////////////////////////////////////////////
	@Given("^User navigated to ReportsMenu$")
	public void user_navigated_to_ReportsMenu() throws Throwable {
		base.click("OBJ_Reports_Menu", WFSObjectsDefinition.OBJ_Reports_Menu);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}

	@Then("^Clicks Reporting$")
	public void clicks_Reporting() throws Throwable {
		base.click("OBJ_Reporting_SubMenu",WFSObjectsDefinition.OBJ_Reporting_SubMenu);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@Given("^Clicks Excel on Loan Movement Summary Report$")
	public void clicks_Excel_on_Loan_Movement_Summary_Report() throws Throwable {
		base.click("OBJ_LMSReport", WFSObjectsDefinition.OBJ_LMSReport);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		WebDriverWait wait = new WebDriverWait(driver.get(),Duration.ofSeconds(17));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mainForm:stock_movement_report_group_global:LOAN_MOVEMENT_SUMMARY_REPORT:download_EXCEL")));
       System.out.println("Search Successful");
	}
	@Given("^Clicks Excel on Credit Utilisation Extract Report$")
    public void clicks_Excel_on_credit_utilisation_extract_Report() throws Throwable {
		base.click("OBJ_CUEReport", WFSObjectsDefinition.OBJ_CUEReport);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		WebDriverWait wait = new WebDriverWait(driver.get(),Duration.ofSeconds(12));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mainForm:credit_risk_report_group_global:CREDIT_UTILISATION_EXTRACT:download_EXCEL")));
       System.out.println("Search Successful");

   }
	@Given("^Clicks Excel on Delinquency and Ageing Report$")
	public void clicks_Excel_on_Delinquency_and_Ageing_Report() throws Throwable {
		base.click("OBJ_DAAReport", WFSObjectsDefinition.OBJ_DAAReport);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		WebDriverWait wait = new WebDriverWait(driver.get(),Duration.ofSeconds(14));
		    //Wait for picture of doctor
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mainForm:arrears_report_group_global:DELINQUENCY_AND_AGEING:download_EXCEL")));
		       System.out.println("Search Successful");
	}
	@Given("^Clicks PDF on Remittance Advice Report$")
	public void clicks_PDF_on_Remittance_Advice_Report() throws Throwable {
		base.click("OBJ_RAReport", WFSObjectsDefinition.OBJ_RAReport);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		WebDriverWait wait = new WebDriverWait(driver.get(),Duration.ofSeconds(15));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mainForm:cash_management_report_group_global:REMITTANCE_ADVICE:download_PDF")));
	       System.out.println("Search Successful");
	}
		@Given("^Clicks PDF on Remittance Advice Dealer Credit Only Report$")
		public void clicks_PDF_on_Remittance_Advice_Dealer_Credit_Only_Report() throws Throwable {
			base.click("OBJ_RADCReport", WFSObjectsDefinition.OBJ_RADCReport);
			//base.captureEvidence(BaseStepDefs.CurrentScenario);
			WebDriverWait wait = new WebDriverWait(driver.get(),Duration.ofSeconds(16));
		    //Wait for picture of doctor
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mainForm:cash_management_report_group_global:REMITTANCE_ADVICE_DEALER_CREDIT_ONLY:download_PDF")));
		       System.out.println("Search Successful");
		}
			@Given("^Clicks Excel on Daily Stock Movement Report$")
			public void clicks_Excel_on_Daily_Stock_Movement_Report() throws Throwable {
				base.click("OBJ_SMSReport", WFSObjectsDefinition.OBJ_SMSReport);
				//base.captureEvidence(BaseStepDefs.CurrentScenario);
				WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(17));
			    //Wait for picture of doctor
			    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mainForm:stock_movement_report_group_global:STOCK_MOVEMENT_SUMMARY:download_EXCEL")));
			       System.out.println("Search Successful");
	}
	@And("^Clicks generated$")
	public static void clicks_generated() throws Throwable {
		base.click("OBJ_generationStatus", WFSObjectsDefinition.OBJ_generationStatus);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		Thread.sleep(9009);
		
}
	@Then("^Clicks Download$")
	public static void clicks_Download() throws Throwable {
		Thread.sleep(4000);
		base.click("OBJ_download_buttonid", WFSObjectsDefinition.OBJ_download_buttonid);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);

}

}
	
	


	
	
	