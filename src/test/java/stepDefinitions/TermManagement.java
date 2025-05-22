package stepDefinitions;

import common.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

import org.testng.ITestListener;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.testlistener;

import java.time.Duration;
//import com.thoughtworks.selenium.Wait;

@Listeners(testlistener.class)
public class TermManagement extends base {

	///////////////////////////////////////////////////Charging Profile Amend//////////////////////////////////////////////////
@And("^User Clicks Charging Profile Amend$")
public void user_clicks_options() throws Throwable
{
	//driver.get().findElement(By.className("stockSearchMenuItem")).click();
	base.click("OBJ_Charging_Profile_Amend", WFSObjectsDefinition.OBJ_Charging_Profile_Amend);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}

@When("^user Selects Date$")
public void user_Selects_Date() throws Throwable {
	base.click("OBJ_Charging_Timing",WFSObjectsDefinition.OBJ_Charging_Timing);
	Thread.sleep(10);
	driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='20']")).click(); 
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@When("^user Selects Maturity Date$")
public void user_Selects_Maturity_Date() throws Throwable {
	 //base.click("OBJ_Charging_Timing",WFSObjectsDefinition.OBJ_Charging_Timing);
	 driver.get().findElement(By.xpath("//input[@id='mainForm:chargingTimingsList:0:startDate']")).clear();
	 driver.get().findElement(By.xpath("//input[@id='mainForm:chargingTimingsList:0:startDate']")).sendKeys("02/06/25");
	 //driver.get().findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='02/06/25']")).click(); 
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	 //base.click("OBJ_Next",WFSObjectsDefinition.OBJ_Next);
	//driver.get().findElement(By.xpath("//a[@data-handler='Next']")).click();
	 //driver.get().findElement(By.className("ui-icon ui-icon-circle-triangle-e")).click(); 			
	//String Month= driver.get().findElement (By.xpath("//td[@data-handler='selectMonth']")).getText();
    //String Year = driver.get().findElement (By.xpath("//td[@data-handler='selectMonth']")).getText();
   // while (!(Month.equals("June") && Year.equals("2025"))){   
	  //base.click("OBJ_Month",WFSObjectsDefinition.OBJ_Month);
	  //base.click("OBJ_Year",WFSObjectsDefinition.OBJ_Year);
	//Month= driver.get().findElement (By.xpath("//td[@data-handler='selectMonth']")).getText();
    //Year = driver.get().findElement (By.xpath("//td[@data-handler='selectYear']")).getText();
	
}
///////////////////////////////////////////////////Term Extension//////////////////////////////////////////////////
@And("^User Clicks Extension$")
public void user_clicks_Extension() throws Throwable{
	base.click("OBJ_Extension_button", WFSObjectsDefinition.OBJ_Extension_button);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
 @When("^Enter term Extension Length (\\d+)$")
 public void enter_term_Extension_Length(String ExtensionDays) throws Throwable {
	base.input("OBJ_termExtension_Length", WFSObjectsDefinition.OBJ_termExtension_Length,ExtensionDays);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
 @When("^User clicks termExtension$")
 public void user_clicks_termExtension() throws Throwable {
	//driver.get().findElement(By.id("mainForm:termExtensionLengthButton")).click(); 
	base.click("OBJ_Apply_term", WFSObjectsDefinition.OBJ_Apply_term);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
@Then("^User clicks Extend$")
public void user_clicks_Extend() throws Throwable {
	base.click("OBJ_Extend", WFSObjectsDefinition.OBJ_Extend);
	//base.captureEvidence(BaseStepDefs.CurrentScenario);
}
}
