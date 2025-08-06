@TS96
Feature: Create Dealer Group on WFS

  Scenario Outline:Create Dealer Group on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Groups SubMenu
	And User clicks on Create Group
	And User Captures Group Details "<Name>""<Type>""<OrganisationType>"
	And User clicks on edit member
	And User select Pagesize Drop down
	And User selects the dealer link "<Dealer>"
	And User clicks on Accept
   	Then User clicks on Save Changes Button.
	  Then User verifies that the changes are saved
	
  
Examples:
	| Schema | UserID | Password |  | Name            | Type       | OrganisationType | Dealer |  |
	| SBSA   | Lufuno | P@ssw0rd |  | Mlu Motor Group | Nomination | Dealer           | BMW    |  |
   
