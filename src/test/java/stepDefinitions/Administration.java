package stepDefinitions;

import pages.pageObjects;
import common.base;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utility.UserDefinedException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import java.time.Duration;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.*;

public class Administration extends base {

    WebDriverWait wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30));

    /// /////////////////////////////////////////////////Approve from CoAuthorization///////////////////////////////////////////////////
    @Given("^User navigates to Administration$")
    public void user_navigates_to_Administration() throws Throwable {
        base.click("OBJ_Administration_Menu", pageObjects.OBJ_Administration_Menu);
    }

    @When("^User clicks on Users$")
    public void user_clicks_on_Users() throws Throwable {
        base.click("OBJ_Users_SubMenu", pageObjects.OBJ_Users_SubMenu);

    }

    @And("^User clicks on CreateUser$")
    public void user_clicks_on_CreateUser() throws Throwable {
        new WebDriverWait(driver.get(), Duration.ofSeconds(30))
                .ignoring(StaleElementReferenceException.class)
                .until((WebDriver d) -> {
                    d.findElement(By.id("mainForm:createUser")).click();
                    return true;
                });
//		wait.until(ExpectedConditions.elementToBeClickable(driver.get().findElement(By.id("mainForm:createUser"))));
//		try {
//			int attempts = 0;
//
//			while (driver.get().findElement(By.id("mainForm:createUser")).isDisplayed() && attempts < 5) {
//				base.click("OBJ_CreateUser_Button", pageObjects.OBJ_CreateUser_Button);
//				break;
//			}
//			attempts++;
//		} catch (StaleElementReferenceException e) {
//			e.printStackTrace();
//			e.getMessage();
//			log.error("error occured whilst clicking on create user: " + e.getMessage());
//			System.out.println("error occured whilst clicking on create user: " + e.getMessage());
//		}
    }

    @And("^User captures UserName")
    public void user_captures_UserName() throws Throwable {
        base.input("OBJ_UserName_TEXTBOX", pageObjects.OBJ_UserName_TEXTBOX, generateUsername());
    }

    @And("^Select the Department (.*)$")
    public void Select_the_Department(String Department) throws Exception {
        base.click("OBJ_Department_Dropdown", pageObjects.OBJ_Department_Dropdown);
        try {
            if (Department.equals("BEAdmin")) {
                base.click("OBJ_Department_BEAdmin", pageObjects.OBJ_Department_BEAdmin);
            } else if (Department.equals("BEManager")) {
                base.click("OBJ_Department_BEManager", pageObjects.OBJ_Department_BEManager);
            } else if (Department.equals("BESupport")) {
                base.click("OBJ_Department_BESupport", pageObjects.OBJ_Department_BESupport);
            } else if (Department.equals("CSAgent")) {
                base.click("OBJ_Department_CSAgent", pageObjects.OBJ_Department_CSAgent);
            } else if (Department.equals("CSManager")) {
                base.click("OBJ_Department_CSManager", pageObjects.OBJ_Department_CSManager);
            } else if (Department.equals("DealerAdmin")) {
                base.click("OBJ_Department_DealerAdmin", pageObjects.OBJ_Department_DealerAdmin);
            } else if (Department.equals("DealerFinance")) {
                base.click("OBJ_Department_DealerFinance", pageObjects.OBJ_Department_DealerFinance);
            } else if (Department.equals("DealerManager")) {
                base.click("OBJ_Department_DealerManager", pageObjects.OBJ_Department_DealerManager);
            } else if (Department.equals("DealerStock")) {
                base.click("OBJ_Department_DealerStock", pageObjects.OBJ_Department_DealerStock);
            } else if (Department.equals("SupplierAdmin")) {
                base.click("OBJ_Department_SupplierAdmin", pageObjects.OBJ_Department_SupplierAdmin);
            }
            base.WaitForPageLoad(5);
            //base.captureEvidence(CurrentScenario);
        } catch (Exception e) {
            throw new UserDefinedException("<<< Not able to select the Department " + Department + " >>> " + e.getMessage());
        }
    }

    @And("^User updates Department (.*)$")
    public void user_updates_Department(String Department) throws Throwable {
        base.click("OBJ_UserDepartment_Dropdown", pageObjects.OBJ_UserDepartment_Dropdown);
        try {
            if (Department.equals("BEAdmin")) {
                base.click("OBJ_Department_BEAdmin", pageObjects.OBJ_Department_BEAdmin);
            } else if (Department.equals("BEManager")) {
                base.click("OBJ_Department_BEManager", pageObjects.OBJ_Department_BEManager);
            } else if (Department.equals("BESupport")) {
                base.click("OBJ_Department_BESupport", pageObjects.OBJ_Department_BESupport);
            } else if (Department.equals("CSAgent")) {
                base.click("OBJ_Department_CSAgent", pageObjects.OBJ_Department_CSAgent);
            } else if (Department.equals("CSManager")) {
                base.click("OBJ_Department_CSManager", pageObjects.OBJ_Department_CSManager);
            } else if (Department.equals("DealerAdmin")) {
                base.click("OBJ_Department_DealerAdmin", pageObjects.OBJ_Department_DealerAdmin);
            } else if (Department.equals("DealerFinance")) {
                base.click("OBJ_Department_DealerFinance", pageObjects.OBJ_Department_DealerFinance);
            } else if (Department.equals("DealerManager")) {
                base.click("OBJ_Department_DealerManager", pageObjects.OBJ_Department_DealerManager);
            } else if (Department.equals("DealerStock")) {
                base.click("OBJ_Department_DealerStock", pageObjects.OBJ_Department_DealerStock);
            } else if (Department.equals("SupplierAdmin")) {
                base.click("OBJ_Department_SupplierAdmin", pageObjects.OBJ_Department_SupplierAdmin);
            }
            //base.captureEvidence(CurrentScenario);
        } catch (Exception e) {
            throw new UserDefinedException("<<< Not able to select the Department " + Department + " >>> " + e.getMessage());
        }
    }

    @And("^User clicks on Next$")
    public void user_clicks_Next() throws Throwable {
        base.click("OBJ_Next_Button", pageObjects.OBJ_Next_Button);
        base.WaitForPageLoad(5);
    }

    @And("^User selects Organisation (.*)$")
    public void user_selects_Organisation(String Organisation) throws Throwable {
        base.WaitForPageLoad(5);
        try {
            if (Organisation.equalsIgnoreCase("ABSA")) {
                wait.until(ExpectedConditions.elementToBeClickable(By.id("mainForm:dealerTable:1:idColumn")));
                base.click("OBJ_OrgSelection_SBSA", pageObjects.OBJ_OrgSelection_ABSA);
            } else if (Organisation.equalsIgnoreCase("SBSA")) {
                base.click("OBJ_OrgSelection_SBSA", pageObjects.OBJ_OrgSelection_SBSA);
            } else if (Organisation.equalsIgnoreCase("ArnoldChatz")) {
                base.click("OBJ_DealerSelection_ArnoldChatz", pageObjects.OBJ_DealerSelection_ArnoldChatz);
            } else if (Organisation.equalsIgnoreCase("AstonCars")) {
                base.click("OBJ_DealerSelection_AstonCars", pageObjects.OBJ_DealerSelection_AstonCars);
            } else if (Organisation.equalsIgnoreCase("Kelston")) {
                base.click("Kelston_dealer", pageObjects.Kelston_dealer);
            } else if (Organisation.equalsIgnoreCase("HyundaiSA")) {
                base.click("OBJ_OrgSelection_HyundaiSA", pageObjects.OBJ_OrgSelection_HyundaiSA);
            } else if (Organisation.equalsIgnoreCase("Suzuki")) {
                base.click("OBJ_OrgSelection_SASA", pageObjects.OBJ_OrgSelection_SASA);
            } else if (Organisation.equalsIgnoreCase("TiffanyCars")) {
                base.click("OBJ_DealerSelection_TiffanyCars", pageObjects.OBJ_DealerSelection_TiffanyCars);
            }
            base.WaitForPageLoad(5);
            base.click("SelectDealer_button", pageObjects.SelectDealer_button);
        } catch (Exception e) {
            throw new UserDefinedException("<<< Not able to select the Organisation " + Organisation + " >>> " + e.getMessage());
        }
    }

    @And("User captures Userdetails {string} {string} {string}")
    public void User_captures_credentials(String FirstName, String SurName, String Position) throws Throwable {
        WaitForPageLoad(30);
        base.clearAndInput("OBJ_FirstName_TEXTBOX", pageObjects.OBJ_FirstName_TEXTBOX, FirstName);
        base.clearAndInput("OBJ_SurName_TEXTBOX", pageObjects.OBJ_SurName_TEXTBOX, SurName);
        base.clearAndInput("OBJ_Email_TEXTBOX", pageObjects.OBJ_Email_TEXTBOX, generateRandomEmail());
        base.clearAndInput("OBJ_Position_TEXTBOX", pageObjects.OBJ_Position_TEXTBOX, Position);
        base.click("OBJ_Language_Dropdown", pageObjects.OBJ_Language_Dropdown);
        base.click("OBJ_Language_EngZA", pageObjects.OBJ_Language_EngZA);
    }

    @And("^user changes the first name")
    public void user_changes_the_first_name() throws Throwable {
        base.clearAndInput("OBJ_FirstName_TEXTBOX", pageObjects.OBJ_FirstName_TEXTBOX, generateUsername());
    }

    @Then("^User clicks on dealer Save$")
    public void user_clicks_Save() throws Throwable {
        base.click("OBJ_Save_Button", pageObjects.OBJ_Save_Button);
        base.WaitForPageLoad(5);
        Assert.assertTrue(driver.get().findElement(By.id("mainForm:MessageText")).isDisplayed());

    }

    @Then("^User clicks on supplier Save$")
    public void user_clicks_supplier_Save() throws Throwable {
        base.click("globalSupplierSave", pageObjects.OBJ_globalSupplierSave);
        base.WaitForPageLoad(5);
        Assert.assertTrue(driver.get().findElement(By.id("mainForm:MessageText")).isDisplayed());

    }



    @And("^User searches for SelectUser (.*)$")
    public void user_searches_SelectUser(String selectedUser) throws Throwable {
        base.WaitForPageLoad(5);

        // Map user names to (stringKey, locator)
        Map<String, AbstractMap.SimpleEntry<String, Object>> userLocators = new HashMap<>();
        userLocators.put("aubrey", new AbstractMap.SimpleEntry<>("User_Aubrey", pageObjects.User_Aubrey));
        userLocators.put("esbe", new AbstractMap.SimpleEntry<>("OBJ_Users_EsbeMatthys", pageObjects.OBJ_Users_EsbeMatthysen));
        userLocators.put("lastuser", new AbstractMap.SimpleEntry<>("OBJ_LastUser_Link", pageObjects.OBJ_LastUser_Link));
        userLocators.put("obj_userselect_entry_1", new AbstractMap.SimpleEntry<>("OBJ_UserSelect_Entry_1", pageObjects.OBJ_UserSelect_Entry_1));
        userLocators.put("be_admin", new AbstractMap.SimpleEntry<>("OBJ_UserSelect_BEAdmin", pageObjects.OBJ_UserSelect_BEAdmin));
        userLocators.put("a_test", new AbstractMap.SimpleEntry<>("OBJ_UserSelect_ATest", pageObjects.OBJ_UserSelect_ATest));
        userLocators.put("carolnolo", new AbstractMap.SimpleEntry<>("OBJ_UserSelect_CarolNolo", pageObjects.OBJ_UserSelect_CarolNolo));
        userLocators.put("charneterblanche", new AbstractMap.SimpleEntry<>("SelectedUser_CharneTerblance", pageObjects.SelectedUser_CharneTerblance));
        userLocators.put("lastuser_dropdown", new AbstractMap.SimpleEntry<>("lastuser", pageObjects.lastuser));

        try {
            String key = selectedUser.toLowerCase();

            if (!userLocators.containsKey(key)) {
                throw new UserDefinedException("<<< User not found in mapping: " + selectedUser + " >>>");
            }

            // Some users require dropdown selection
            if (Arrays.asList("aubrey", "esbe", "lastuser", "charneterblanche", "lastuser_dropdown")
                    .contains(key)) {
                base.select("OBJ_Userslist_Dropdown", pageObjects.OBJ_Userslist_Dropdown, "100");
            }

            // Get both parts from the map
            AbstractMap.SimpleEntry<String, Object> entry = userLocators.get(key);
            base.click(entry.getKey(), entry.getValue().toString());

        } catch (Exception e) {
            throw new UserDefinedException("<<< Not able to select the User " + selectedUser + " >>> " + e.getMessage());
        }
}
	
	@And("^User clicks on Enable to enable$")
	public void user_clicks_Enable_to_enable() throws Throwable {
		Assert.assertTrue(!driver.get().findElement(By.id("mainForm:enabled")).isSelected());
		base.click("OBJ_EnableUser_Checkbox", pageObjects.OBJ_EnableUser_Checkbox);
		base.WaitForPageLoad(5);
	}
	@And("^User clicks on Enable to disable$")
	public void user_clicks_Enable_to_disable() throws Throwable {
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:enabled")).isSelected());
		base.click("OBJ_EnableUser_Checkbox", pageObjects.OBJ_EnableUser_Checkbox);
		base.WaitForPageLoad(5);
		Assert.assertTrue(!driver.get().findElement(By.id("mainForm:enabled")).isSelected());
	}
	@And("^User verifies that the checkbox is unchecked$")
	public void User_verifies_that_the_checkbox_is_unchecked() throws Throwable {
		base.WaitForPageLoad(5);
		Assert.assertTrue(!driver.get().findElement(By.id("mainForm:usersTable:13:lockedColumn")).isSelected());
	}

	@Then("^User verifies that the checkbox is checked$")
	public void User_verifies_that_the_checkbox_is_checked() throws Throwable {
		base.WaitForPageLoad(5);
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:usersTable:13:lockedColumn")).isSelected());
	}
	
	@And("^User clicks on ResetPassword$")
	public void user_clicks_ResetPassword() throws Throwable {
		base.click("OBJ_ResetPassword_Button", pageObjects.OBJ_ResetPassword_Button);
        log.info("user clicks on ResetPassword");
		base.WaitForPageLoad(5);

	}
	@Then("^User verifies that the changes are saved$")
	public void User_verifies_that_the_changes_are_saved() throws Throwable {
		base.WaitForPageLoad(5);
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:MessageText")).isDisplayed());
        log.info("User verifies that the changes are saved");
	}
	@And("^user confirms user has been locked out$")
	public void user_confirms_user_has_been_locked_out() throws Throwable {
		base.WaitForPageLoad(5);
		Assert.assertTrue(driver.get().findElement(By.id("mainForm:loginMessages")).isDisplayed());
        log.info("user confirms user has been locked out");
	}

    @And("^User clicks on Maintain (.*)$")
    public void user_clicks_maintain(String maintain) throws Throwable {
        try {
            switch (maintain.toLowerCase()) {
                case "delete":
                    base.click("OBJ_Delete_Button", pageObjects.OBJ_Delete_Button);
                    base.checkAlert_Accept();
                    log.info("User clicks on Delete");
                    break;

                case "edit":
                    base.click("OBJ_Edit_Button", pageObjects.OBJ_Edit_Button);
                    log.info("User clicks on Edit");
                    break;

                case "view":
                    base.WaitForPageLoad(5);
                    base.click("OBJ_View_Button", pageObjects.OBJ_View_Button);

                    log.info("User clicks on View");
//                    Assert.assertTrue(driver.get()
//                            .findElement(By.xpath("//h3[normalize-space()='Audit History']"))
//                            .isDisplayed());
                    break;

                default:
                    throw new UserDefinedException("Unsupported Maintain action: " + maintain);
            }
        } catch (Exception e) {
            log.error("User could not click: " + maintain, e);
            throw new UserDefinedException("<<< Not able to click on Maintain Users " + maintain + " >>> " + e.getMessage());
        }
	}
}

