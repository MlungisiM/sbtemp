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
	And User Captures Group Details "<Reference>""<Name>""<Type>""<Organisation Type>"
	And User clicks on edit member
	And User select Pagesize Drop down
	And Clicks on Organisation IdColumn "<LUFOCARSTEST>"
	And User clicks on Accept
   	Then User clicks on Save Changes Button.
	
  
Examples: 
|Schema|UserID |Password |Reference                |Name            |Type      |Organisation Type|IdColumn    |PageSizeSelection|  
|SBSA  |Lufuno |P@ssw0rd |Lufo Motor GroupTest1     |Lufo Motor Group|Nomination|Dealer           |LUFOCARSTEST|100              |   
   
