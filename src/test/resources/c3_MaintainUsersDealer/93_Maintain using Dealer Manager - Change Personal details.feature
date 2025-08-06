@TS93
Feature: Maintain Users using Dealer Manager

  Scenario Outline: Maintain a Users through Dealer Manager for changing Personal details of the user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
    And User navigates to Administration
	And User clicks on Users
	And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
	And User captures Userdetails "<Position>" "<FirstName>" "<SurName>"
	Then User clicks on Save
	
  
    Examples:
      | Schema | UserID | Password | SelectedUser | Maintain | FirstName | SurName |  | Position       |
      | SBSA   | Lufuno | P@ssw0rd | Aubrey       | Edit     | Tony      | Stark   |  | Dealer Manager |
