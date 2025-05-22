package stepDefinitions;

import java.time.Duration;

import common.base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pageObjects.WFSObjectsDefinition;
import utility.testlistener;

@Listeners(testlistener.class)
public class SystemAdmin extends base {

	//////////////////////////////////////////////////DayEndRunner///////////////////////////////////////////////////
	
	@When("^User clicks Dealing Company Selection$")
	public void user_clicks_Dealing_Company_Selection() throws Throwable {
		base.click("OBJ_DealingCompanySelection" ,WFSObjectsDefinition.OBJ_DealingCompanySelection);
	}

	@When("^User clicks SBSA$")
	public void user_clicks_SBSA() throws Throwable {
		base.click("OBJ_OrganisationIdColumn" ,WFSObjectsDefinition.OBJ_OrganisationIdColumn);
	}
	
	
	
	
	@Given("^User navigates to SystemAdmin$")
	public void user_navigates_to_SystemAdmin() throws Throwable {
		base.click("OBJ_SystemAdmin_MENU", WFSObjectsDefinition.OBJ_SystemAdmin_MENU);
	}

	@When("^User clicks on DayEndRunner$")
	public void user_clicks_on_DayEndRunner() throws Throwable {
		base.click("OBJ_DayEndRunner_SubMenu", WFSObjectsDefinition.OBJ_DayEndRunner_SubMenu);
	}
	
	@And("^User clicks on CloseSystem$")
	public void user_clicks_on_CloseSystem() throws Throwable {
		base.click("OBJ_CloseSystem_Button", WFSObjectsDefinition.OBJ_CloseSystem_Button);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
	}
	@When("^User clicks IncrementSystemDate$")
	public void user_clicks_IncrementSystemDate() throws Throwable {
		base.click("OBJ_incrementSystemDate_Button", WFSObjectsDefinition.OBJ_incrementSystemDate_Button);
		Thread.sleep(2);
		base.checkAlert_Accept();
		WebDriverWait wait= new WebDriverWait(driver.get(), Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(driver.get().findElement(By.id("mainForm:openSystemButton"))));
		base.WaitForPageLoad(30);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		
	   
	
	/*@And("^User clicks Increment System Date (.*)$")
	public void user_clicks_Increment_System_Date(String IncrementDate) throws Throwable {		
		//base.input("OBJ_DaysToAdvance_TEXTBOX", WFSObjectsDefinition.OBJ_DaysToAdvance_TEXTBOX, IncrementDate);
		base.click("OBJ_IncrementSystemDate_Button", WFSObjectsDefinition.OBJ_IncrementSystemDate_Button);
		base.checkAlert_Accept();
		driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);*/
	}
	/*@When("^User waits for EODProgress$")
	public void user_waits_for_EODProgress(int IncrementDate) throws Throwable {
	  	for (int i = 0; i <= IncrementDate; i++){
			Wait<WebDriver> wait1 = new FluentWait<>(driver)
				    .withTimeout(60, TimeUnit.SECONDS)
				    .pollingEvery(5, TimeUnit.SECONDS);
			wait1.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:openSystemButton"))).click();
			try{
				WebElement element = driver.findElement(By.xpath(WFSObjectsDefinition.OBJ_Progress_Bar));
				Boolean enabled = element.isEnabled();				
				System.out.print(enabled);
				driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
				}
			catch(Exception e){			
				base.click("OBJ_Progress_Bar", WFSObjectsDefinition.OBJ_Progress_Bar);
				Thread.sleep(5000);*/
				
		
	
	
	@Then("^User clicks on OpenSystem$")
	public void user_clicks_OpenSystem() throws Throwable {	
		 //driver.findElement(By.id("mainForm:openSystemButton")).click();
		//WebElement OpenSystem = driver.findElement(By.xpath("//input[@value='Open System']"));
		//OpenSystem.sendKeys(Keys.ENTER);
		driver.get().findElement(By.xpath("//input[@value='Open System']")).click();
		//base.click("OBJ_OpenSystem_Button", WFSObjectsDefinition.OBJ_OpenSystem_Button);
		//base.captureEvidence(BaseStepDefs.CurrentScenario);
		/*driver.manage().timeouts().implicitlyWait(50, TimeUnit.SECONDS);
		WebElement element = driver.findElement(By.id("mainForm:openSystemButton"));
		Boolean displayed = element.isDisplayed();
		System.out.print(displayed);
		Wait<WebDriver> wait1 = new FluentWait<>(driver)
			    .withTimeout(50, TimeUnit.SECONDS)
			    .pollingEvery(10, TimeUnit.SECONDS);
		wait1.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:openSystemButton"))).click();
		try{
			base.moveToElement("OBJ_OpenSys_Button", WFSObjectsDefinition.OBJ_Opensys_Button);
			System.out.println("System opened successfully from Try block");
			}
		catch(Exception e){
			base.click("OBJ_OpenSystem_Button", WFSObjectsDefinition.OBJ_OpenSystem_Button);
			System.out.println("System opened successfully from Catch block");		
			}
		//base.captureEvidence(BaseStepDefs.CurrentScenario);*/
	}
}

