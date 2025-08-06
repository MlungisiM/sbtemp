@TS80
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain a Users through BE support for Disable and Re-enable the user from users list
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    And User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on Enable to disable
    And User clicks on Save
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on Enable to enable
    And User clicks on Save
	
  
    Examples:
      | SelectedUser | Maintain | UserID   | Password   | Schema |
      | Entry_10       | Edit     | Lufuno | P@ssw0rd | SBSA   |
