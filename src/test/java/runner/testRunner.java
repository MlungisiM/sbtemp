package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.*;
import utility.testlistener;


@CucumberOptions(
		features = "src/test/resources/c3_MaintainUsersDealer/",
		glue = "stepDefinitions",
		monochrome = true,
		plugin = {"pretty","html:target/cucumber-reports.html"})

@Listeners({testlistener.class})
public class testRunner extends AbstractTestNGCucumberTests{
	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {
		return super.scenarios();
	}
}
	/*
	Path for Login & Logout Regression pack - src/test/resources/a_Loginandout/
	Path for Loan Creation Regression pack - src/test/resources/b_LoanCreation/
	Path for Loan Settlement Regression pack - src/test/resources/b1_SettleLoan/
	Path for Reverse Settled Loan Regression pack - src/test/resources/b2_ReverseSettle/
	Path for Deconsign & Rescind Loan Regression pack - src/test/resources/b3_DeconsignRescindLoan/
	Path for DealerFee Payment for Dealer Fee Payment Regression pack - src/test/resources/b4_DealerFeePayment/
	Path for Sold & Unsettled Loan Regression pack - src/test/resources/b5_SoldandUnsettled/
	Path for Loan Plan Transfer Regression pack - src/test/resources/b6_PlanTransfer/
	Path for Loan Term Management Regression pack - src/test/resources/b7_TermManagement/
	Path for Loan Creation Regression pack - src/test/resources/c_CreateUsersBE/
	Path for Loan Creation Regression pack - src/test/resources/c1_MaintainUsersBE/
	Path for Loan Creation Regression pack - src/test/resources/c2_CreateUsersDealer/
	Path for Loan Creation Regression pack - src/test/resources/c3_MaintainUsersDealer/
	Path for Loan Creation Regression pack - src/test/resources/c4_ConfigPlatinumData_Business_Enablement/
	Path for Loan Creation Regression pack - src/test/resources/c5_Supp_Orgs_and_Limits/
	Path for Loan Creation Regression pack - src/test/resources/DA1_PostBatch500/
	Path for Loan Creation Regression pack - src/test/resources/DA2_PostBatchViaDealerPortal/
	Path for Loan Creation Regression pack - src/test/resources/DA5_CreditApproval/
	Path for Loan Creation Regression pack - src/test/resources/DA7_Reporting/
	Path for Loan Creation Regression pack - src/test/resources/DA9_Attachments/	
	Path for Loan Creation Regression pack - src/test/resources/SystemAdmin/
	Path for Loan Creation Regression pack - src/test/resources/GeneralLedgerPosting/
	Path for Sundry Creation Regression pack - src/test/resources/Sundry/
	Path for Sundry Creation Regression pack - src/test/resources/WriteOffPayment/	
	*/






