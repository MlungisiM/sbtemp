@TS78
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain a Users through BE support for Viewing user lists and user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
	And User clicks on Users
    And User searches for SelectUser <SelectedUser>
    Then User clicks on Maintain <Maintain>
      
    Examples:
      | SelectedUser | Maintain | UserID | Password | Schema |
      | a105579      | View     | Lufuno | P@ssw0rd | SBSA   |
