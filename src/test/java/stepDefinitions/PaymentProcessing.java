package stepDefinitions;


import java.time.Duration;

import pages.pageObjects;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import common.base;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utility.ScenarioContext;
import utility.testlistener;
import utility.UserDefinedException;

@Listeners(testlistener.class)
public class PaymentProcessing extends base {

    /// ///////////////////////////////////////////////Make a Payment from Payment Processing///////////////////////////////////////////////////

    @Test(description = "Create loan for Demo car")
    @Given("^User navigates to Payment Processing$")
    public void user_navigates_to_Payment_Processing() throws Throwable {
        base.click("OBJ_PaymentProcessing_MENU", pageObjects.OBJ_PaymentProcessing_MENU);
    }

    @When("^User clicks on Quick Receive Payment$")
    public void user_clicks_on_Quick_Receive_Payment() throws Throwable {
        base.click("OBJ_QuickReceivePayment_SubMenu", pageObjects.OBJ_QuickReceivePayment_SubMenu);
        //base.captureEvidence(CurrentScenario);
    }

    @When("^User clicks on Quick Request Payment$")
    public void user_clicks_on_Quick_Request_Payment() throws Throwable {
        base.click("OBJ_QuickRequestPayment_SubMenu", pageObjects.OBJ_QuickRequestPayment_SubMenu);
        //base.captureEvidence(CurrentScenario);
    }


    @And("^User selects PaymentOrgType (.*)$")
    public void user_selects_PaymentOrgType(String PaymentOrgType) throws Throwable {
        getWait().until(ExpectedConditions.elementToBeClickable(By.id("mainForm:postingPaymentOrgType")));
        base.select("OBJ_PaymentOrgType_Dropdown", pageObjects.OBJ_PaymentOrgType_Dropdown, PaymentOrgType);
        base.WaitForPageLoad(15);
        try {
            if (PaymentOrgType.equals("Dealer")) {
                base.click("OBJ_OrgDealerSearch_BUTTON", pageObjects.OBJ_OrgDealerSearch_BUTTON);
            } else if (PaymentOrgType.equals("Supplier")) {
                base.click("OBJ_OrgSupplierSearch_BUTTON", pageObjects.OBJ_OrgSupplierSearch_BUTTON);
            }
            base.WaitForPageLoad(17);
        } catch (Exception e) {
            throw new UserDefinedException("<<< Not able to select the PaymentOrgType " + PaymentOrgType + " >>> " + e.getMessage());
        }
    }

    @And("^User captures Organisation (.*)$")
    public void user_captures_Organisation(String Organisation) throws Throwable {
        base.select("OBJ_Dealerslist_Table", pageObjects.OBJ_Dealerslist_Dropdown, "100");
        base.WaitForPageLoad(5);
        try {
            if (Organisation.equals("HavalSA")) {
                base.click("OBJ_SelectSupplier_HavalSA", pageObjects.OBJ_SelectSupplier_HavalSA);
            } else if (Organisation.equals("MahindraSA")) {
                base.click("OBJ_SelectSupplier_MahindraSA", pageObjects.OBJ_SelectSupplier_MahindraSA);
            } else if (Organisation.equals("Motolink")) {
                base.click("OBJ_idColumn0_Motolink", pageObjects.OBJ_idColumn0_Motolink);
            } else if (Organisation.equals("Kelston")) {
                base.click("Kelston_dealer", pageObjects.Kelston_dealer);
            } else if (Organisation.equals("Avura")) {
                base.click("OBJ_idColumn5_Avura", pageObjects.OBJ_idColumn5_Avura);
            } else if (Organisation.equals("TiffanyCars")) {
                base.click("OBJ_idColumn1_TiffanyCars", pageObjects.OBJ_idColumn1_TiffanyCars);
            }
            base.click("OBJ_Select_BUTTON", pageObjects.OBJ_Select_BUTTON);
            base.WaitForPageLoad(5);
            //base.captureEvidence(CurrentScenario);
        } catch (Exception e) {
            throw new UserDefinedException("<<< Not able to select the Organisation " + Organisation + " >>> " + e.getMessage());
        }
    }

    @And("^User selects DebitCredit (.*)$")
    public void user_selects_DebitCredit(String DebitCredit) throws Throwable {
        base.select("OBJ_DebitCredit_Dropdown", pageObjects.OBJ_DebitCredit_Dropdown, DebitCredit);
        base.WaitForPageLoad(60);
    }

    @And("^User captures CashPosting (.*)$")
    public void user_captures_CashPosting(String CashPosting) throws Throwable {
        try {
            base.input("CashPosting_textbox", pageObjects.CashPosting_textbox, CashPosting);
            log.info("Cash posted successfully");
            System.out.println("Cash posted successfully");
        } catch (Exception e) {
            log.error("Cash posting failed: " + e.getMessage());
            System.out.println("Cash not posted successfully");
        }
        base.WaitForPageLoad(30);
    }

    @And("User captures New Asset GlobalSearch")
    public void userCapturesNewAssetGlobalSearch() throws Exception {
        log.info("Starting GlobalSearch for New Asset VIN");

        // Click the "Utilised" label
        base.click("Utilised_label", pageObjects.Utilised_label);
        log.info("Clicked 'Utilised' label");

        // Retrieve VIN from scenario context
        String newVin = (String) ScenarioContext.get("NewVin");
        if (newVin == null || newVin.isEmpty()) {
            throw new RuntimeException("New Asset VIN was not found in Scenario Context");
        }
        log.info("Retrieved VIN from Scenario Context: {}", newVin);

        // Perform Global Search
        try {
            base.click("AvailableTransactionsGlobalSearch_label", pageObjects.AvailableTransactionsGlobalSearch_label);
            base.click("AvailableTransactionsGlobalSearchbox_textbox", pageObjects.AvailableTransactionsGlobalSearchbox_textbox);
            base.input("AvailableTransactionsGlobalSearchbox_textbox", pageObjects.AvailableTransactionsGlobalSearchbox_textbox, newVin + Keys.ENTER);
            log.info("Executed Global Search for VIN: {}", newVin);
        } catch (Exception e) {
            log.error("Unable to perform GlobalSearch for VIN: {}", newVin, e);
            throw e;
        }
        // Wait for search results
        base.WaitForPageLoad(30);
        log.info("GlobalSearch results loaded successfully");
    }

    @And("User captures Demo Asset GlobalSearch")
    public void user_captures_demo_asset_GlobalSearch() throws Throwable {
        String DemoVin = (String) ScenarioContext.get("DemoVin");
        if (DemoVin == null) {
            throw new RuntimeException("Demo VIN was not found in Global Context");
        }

        try {

            driver.get().findElement(By.xpath("//*[@id=\"mainForm:internalAccountTransactionTable_globalSearch_Input\"]/tbody/tr/td[1]")).click();
            driver.get().findElement(By.id("mainForm:internalAccountTransactionTable:globalSearch")).sendKeys(DemoVin, Keys.ENTER);

        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
            log.error("Not able to select the GlobalSearch " + DemoVin + " >>> " + e.getMessage());
        }
    }

    @And("User captures Used Asset GlobalSearch")
    public void user_captures_used_asset_GlobalSearch() throws Throwable {
        String UsedVin = (String) ScenarioContext.get("UsedVin");

        if (UsedVin == null) {
            throw new RuntimeException("Used Asset VIN was not found in Global Context");
        }

        try {

            driver.get().findElement(By.xpath("//*[@id=\"mainForm:internalAccountTransactionTable_globalSearch_Input\"]/tbody/tr/td[1]")).click();
            driver.get().findElement(By.id("mainForm:internalAccountTransactionTable:globalSearch")).sendKeys(UsedVin, Keys.ENTER);

        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
            log.error("Not able to select the GlobalSearch " + UsedVin + " >>> " + e.getMessage());
        }
    }


    @Then("^User posts the Transaction$")
    public void user_posts_the_Transaction() throws Throwable {
        try {
            base.click("AvailableTransaction_checbox1", pageObjects.AvailableTransaction_checbox1);
            WaitForPageLoad(30);
            base.click("AvailableTransaction_checbox2", pageObjects.AvailableTransaction_checbox2);
            WaitForPageLoad(30);
            base.click("AddReceivePayment_button", pageObjects.AddReceivePayment_button);
            WaitForPageLoad(30);
            base.click("PostReceivePayment_button", pageObjects.PostReceivePayment_button);
//			int attempts = 0;
//			while (attempts < 3) {
//				try {
//					driver.get().findElement(By.xpath("//input[@id='mainForm:cashPostingPostBatchButton']")).click();
//					break;
//				} catch (StaleElementReferenceException e) {
//					attempts++;
//				}
//			}
            base.checkAlert_Accept();
            base.WaitForPageLoad(16);

            log.info("Transaction posted successfully");
        } catch (Exception e) {
            log.error("could not post the Transaction " + e.getMessage());
        }
    }


    @And("^User Selects All Transaction$")
    public void user_Selects_All_Transaction() throws Throwable {
        base.click("AvailableTransaction_checbox1", pageObjects.AvailableTransaction_checbox1);
        base.click("AvailableTransaction_checbox2", pageObjects.AvailableTransaction_checbox2);
        base.WaitForPageLoad(5);
    }


    /// ////////////////////////////////////////////////////////////Quick Write Off from Payment Processing///////////////////////////////
    @When("^User clicks on Quick Write Off$")
    public void user_clicks_on_Quick_Write_Off() throws Throwable {
        base.click("OBJ_QuickWriteOff_SubMenu", pageObjects.OBJ_QuickWriteOff_SubMenu);
        //base.captureEvidence(CurrentScenario);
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
        base.input("OBJ_WriteOffAmount_TEXTBOX", pageObjects.OBJ_WriteOffAmount_TEXTBOX, WriteOffAmount);

        try {
            base.click("OBJ_PostingReference_TEXTBOX", pageObjects.OBJ_PostingReference_TEXTBOX);
            System.out.println("Cash posted successfully through try block");
        } catch (Exception e) {
            System.out.println("Cash not posted successfully");

        }
        base.WaitForPageLoad(10);
        //base.captureEvidence(CurrentScenario);}
    }


    @When("^User clicks enter on effective date$")
    public void user_clicks_enter_on_effective_date() throws Throwable {
        driver.get().findElement(By.id("mainForm:effectiveDate")).sendKeys(Keys.ENTER);
        //base.click("OBJ_Done_BUTTON", pageObjects.OBJ_Done_BUTTON);
        Thread.sleep(5);
        //base.captureEvidence(CurrentScenario);
    }

    /// ////////////////////////////////////////////////////////////Write Off Payment///////////////////////////////////////////////
    @When("^User clicks on Write Off Payment$")
    public void user_clicks_on_Write_Off_Payment() throws Throwable {
        base.click("OBJ_WriteOffPayment", pageObjects.OBJ_WriteOffPayment);
        //base.captureEvidence(CurrentScenario);
    }

    @And("^User captures WriteOffInterest (.*)$")
    public void user_captures_WriteOffInterest(String WriteOffInterest) throws Throwable {
        driver.get().findElement(By.id("mainForm:postingAmount")).sendKeys(Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE, Keys.BACK_SPACE + WriteOffInterest);
        try {
            base.click("OBJ_PostingReference_TEXTBOX", pageObjects.OBJ_PostingReference_TEXTBOX);

            System.out.println("Cash posted successfully through try block");
        } catch (Exception e) {
            System.out.println("Cash not posted successfully");
        }
        base.WaitForPageLoad(10);
        //base.captureEvidence(CurrentScenario);
    }

    @And("^User captures GlobalSearch1 \"([^\"]*)\"$")
    public void user_captures_GlobalSearch1(String GlobalSearch1) throws Throwable {
        driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        WebElement element = driver.get().findElement(By.xpath("//body[1]/form[1]/div[1]/main[1]/div[2]/div[10]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[1]/tbody[1]/tr[1]/td[1]"));
        element.click();
        driver.get().findElement(By.id("mainForm:cashPostingTransactionTable:globalSearch")).sendKeys(GlobalSearch1, Keys.ENTER);
        Thread.sleep(5);
        ////base.captureEvidence(CurrentScenario);
//		int attempts = 0;
//		while (driver.get().findElement(By.xpath("//*[@id=\"mainForm:internalAccountTransactionTable\"]/thead/tr[1]/td/h2")).isDisplayed() && attempts < 5) {
//			base.click("OBJ_TransactionSelect_CHECKBOX1", pageObjects.OBJ_TransactionSelect_CHECKBOX1);
//			break;
//		}
//		attempts++;
//	Thread.sleep(5);
    }

}




