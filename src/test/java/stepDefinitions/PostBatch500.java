package stepDefinitions;

import common.base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import junit.framework.Assert;

import org.openqa.selenium.support.ui.Select;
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
public class PostBatch500 extends base  implements ITestListener{

	// ////////////////////////////////////////////////Posting of Batch from
	// Payment Processing///////////////////////////////////////////////////

	public Object objDriver;
	public Object element;

	@Given("^User navigates to Payment Processing1$")
	public void user_navigates_to_Payment_Processing1() throws Throwable {
		base.click("OBJ_PaymentProcessing_MENU",
				WFSObjectsDefinition.OBJ_PaymentProcessing_MENU);
	}

	@Then("^Clicks Dealer Payment$")
	public void selects_Dealer_Payment() throws Throwable {
		base.click("OBJ_DealerPayment_SubMenu",
				WFSObjectsDefinition.OBJ_DealerPayment_SubMenu);
	}

	@Then("^Clicks Create$")
	public void clicks_Create() throws Throwable {
		base.click("OBJ_Create_BUTTON",
				WFSObjectsDefinition.OBJ_Create_BUTTON);
		base.WaitForPageLoad(5);
	}

	@Then("^Clicks globalSearch OrganisationTable$")
	public void clicks_globalSearch_OrganisationTable() throws Throwable {
		//driver.get().findElement(By.name("mainForm:organisationTable:globalSearch")).click();   	
		base.click(" OBJ_globalSearch_OrganisationTable",
				WFSObjectsDefinition.OBJ_globalSearch_OrganisationTable);

	}

	@Then("^User captures DealerName in the TEXTBOX \"([^\"]*)\"$")
	public void user_captures_DealerName_in_the_TEXTBOX(String DealerName)
			throws Throwable {
		base.input("OBJ_globalSearch_TextBox",
				WFSObjectsDefinition.OBJ_globalSearch_TextBox, DealerName);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		WebElement textbox = driver.get().findElement(By
				.name("mainForm:organisationTable_globalSearch_Input"));
		textbox.sendKeys(Keys.ENTER);
	}

	@Then("^Clicks on OrganisationTable Column \"([^\"]*)\"$")
	public void clicks_on_OrganisationTable_Column(String arg1)
			throws Throwable {
		driver.get().findElement(
				By.id("mainForm:organisationTable:0:companyNameColumn"))
				.click();
	}

	@Then("^Clicks Select Organisation Button$")
	public void clicks_select_organisation_button() throws Throwable {
		driver.get().findElement(By.id("mainForm:selectOrganisationButton")).click();

	}

	@Then("^User adds items to payment basket$")
	public void user_adds_items_to_payment_basket() throws Throwable {
		WebElement selectElement = driver.get().findElement(By
				.id("mainForm:OutstandingDetailed:pageSizeSelection"));
		Select selectObject = new Select(selectElement);
		selectObject.selectByVisibleText("100");
		for (int i = 0; i <= 5; i = i + 1) {

			// 1 - 10 (500)
			driver.get().findElement(
					By.id("mainForm:OutstandingDetailed_apakTableSelectAllButton"))
					.click();
			driver.get().findElement(By.name("mainForm:addSelectedItemsButton"))
					.click();
			Thread.sleep(5000);
			WebElement span = driver.get().findElement(By
					.xpath("//span[contains(text(), '1 - 10')]"));
			
			String spanData = span.getText().substring(
					span.getText().indexOf("("));
			String value = "";
			for (int j = 0; j < spanData.length(); j++) {
				if (Character.isDigit(spanData.charAt(j))) {
					value += spanData.charAt(j);
				}
			}
			String data = "";
					for(int x = 0; x < 3;x++){
						data+=value.charAt(x);
					}

			int intData = Integer.parseInt(data);

			if (intData > 500) {
		WebElement MakePayment = driver.get().findElement(By.id("mainForm:paymentConfirmButton"));
		MakePayment.sendKeys(Keys.ENTER);
		MakePayment.click();
		Thread.sleep(2000);
		WebElement msg=driver.get().findElement(By.id("mainForm:MessageText"));
		String text=msg.getText();
		org.testng.Assert.assertEquals(text,"Posting has been successfully made");
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
			}
		
			}
			
				
			
			}

	
		}
		
		
	
			



	


