@TS97
Feature: Create Supplier Group on WFS

  Scenario Outline:Create Supplier Group on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration1
    When User clicks on Groups SubMenu
	And User clicks on Create Group
	And User Captures Group Details "<OrganisationType>""<Name>""<Type>"
	And User clicks on edit member
	And User select Pagesize Drop down
	And Clicks on Supplier "<Supplier>"
	And User clicks on Accept
   	Then User clicks on Save Changes Button.
	  #Then User verifies that the changes are saved
	
  
Examples:
	| Schema | UserID | Password |  | Name                | Type                | Supplier   | OrganisationType  |  |  |  |
	| SBSA   | Lufuno | P@ssw0rd |  | Plan Supplier Group | Plan Supplier Group | TATASATest | Mlungisi Supplier |  |  |  |
   
