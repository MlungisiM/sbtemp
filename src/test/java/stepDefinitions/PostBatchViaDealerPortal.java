package stepDefinitions;

import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import junit.framework.Assert;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import common.base;
import pageObjects.WFSObjectsDefinition;
import utility.GlobalVariable;

import static stepDefinitions.BaseStepDefs.CurrentScenario;


public class PostBatchViaDealerPortal extends base{
	// ////////////////////////////////////////////////Posting of Batch from
	// Dealer Portal///////////////////////////////////////////////////

	public Object objDriver;
	public Object element;

	@Given("^User navigates to Account Enquiry$")
	public void user_navigates_to_Account_Enquiry() throws Throwable {
		base.click("OBJ_AccountEnquiry_Menu",
		WFSObjectsDefinition.OBJ_AccountEnquiry_Menu);
	}
	@Then("^Clicks Dealer Selection$")
	public void clicks_Dealer_Selection() throws Throwable {
	   	base.click("OBJ_DealerSelection_SubMenu",
		WFSObjectsDefinition.OBJ_DealerSelection_SubMenu);
		//base.captureEvidence(CurrentScenario);
	}
	
	@Then("^Clicks Dealer from idColumn \"([^\"]*)\"$")
	public void clicks_Dealer_from_idColumn(String arg1) throws Throwable {
	    		List<WebElement> table = driver.get().findElements(By.xpath("//table[@id='mainForm:organisationTable']/tbody/tr"));
	    		WebElement selectElement = driver.get().findElement(By
	    				.id("mainForm:organisationTable:pageSizeSelection"));
	    		Select selectObject = new Select(selectElement);
	    		selectObject.selectByVisibleText("100");
	    		Thread.sleep(2000);
	    		 base.click("OBJ_IdColumn44",WFSObjectsDefinition.OBJ_IdColumn44);
	    	 	 driver.get().findElement(By.id("mainForm:selectOrganisationButton")).click();
	}
	     
	        {

    
    
    
        
	}
	@Given("^User navigates to Payment Processing2$")
	public void user_navigates_to_Payment_Processing2() throws Throwable {
		base.click("OBJ_PaymentProcessing_MENU",
				WFSObjectsDefinition.OBJ_PaymentProcessing_MENU);
		//base.captureEvidence(CurrentScenario);
	}

	@Then("^Clicks Dealer Payment1$")
	public void selects_Dealer_Payment1() throws Throwable {
		base.click("OBJ_DealerPayment_SubMenu",
				WFSObjectsDefinition.OBJ_DealerPayment_SubMenu);

	}

	@Then("^Clicks Create1$")
	public void clicks_Create1() throws Throwable {
		base.click("OBJ_Create_BUTTON",
		WFSObjectsDefinition.OBJ_Create_BUTTON);
	}
	@Then("^Clicks Make payment$")
	public void clicks_Make_payment() throws Throwable {
		WebElement MakePayment = driver.get().findElement(By.id("mainForm:paymentConfirmButton"));
		MakePayment.sendKeys(Keys.ENTER);
		MakePayment.click();
		Thread.sleep(2000);
		WebElement msg=driver.get().findElement(By.id("mainForm:MessageText"));
		String text=msg.getText();
		org.testng.Assert.assertTrue(text.contains("Posting has been successfully made"));
		//Assert.assertEquals(text,"Posting has been successfully made");
		Thread.sleep(10);
		//base.captureEvidence(CurrentScenario);
			}
		
}		
			
				
			
			

	
		
		
		
	
			



	


