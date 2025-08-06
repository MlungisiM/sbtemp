@TS84
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain any Users and Lock user with Incorrect password
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
	And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
	And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And user confirms user has been locked out
    And User captures Login credentials "<UserID1>" "<Password1>"
    And User logged onto WFS
    And User navigates to Administration
    And User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on Enable to enable
    Then User clicks on Save
	
  
    Examples:
      | Schema | UserID         | Password | UserID1 | Password1 | SelectedUser | Maintain |
      | SBSA   | Esbe.Matthysen | 12345    | Lufuno  | P@ssw0rd  | Esbe         | Edit     |
