@TS104
Feature: Maintain Dealer Credit Limit with BE Administrator profile on WFS

  Scenario Outline:Maintain Dealer Credit Limit with BE Administrator profile on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Dealer SubMenu
    And User Select organisationTable Column "<LUFOCARSTEST>"
   	And User clicks on Edit Button
   	And User clicks on creditLimitTab
	And User clicks on Credit Limit	Top Overview
	And User clicks on Credit Line Edit Button
	And User Captures New Top Limit"<Limit>"
	Then User clicks on Save Changes 	
  
Examples: 
|Schema|UserID |Password|IdColumn   |Limit  |  
|SBSA  |BEManagerT|P@ssw0rd|LUFOCARSTEST|3000000|

@Assign
Scenario Outline:Assign maintained credit limit to approver.
    Given User Launches WFS Application
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
    And User navigates to Work Menu
    And User clicks Work Admin Submenu	
	And User Clicks on Work category table 
	And User Clicks Edit
	And User selects Assigned To <TesterCSManager>
    And User Clicks Assign
    #And User Logout from WFS Application 
    #Then User confirms the Logout		
 Examples: 
      | Schema | UserID    | Password|To	         |
      | SBSA   | BEManagerT| P@ssw0rd|TesterCSManager|
@Approve
Scenario Outline:Approve maintained credit limit.
   Given User Launches WFS Application
   And User captures Login credentials "<UserID>" "<Password>"
   And User logged onto WFS
   And User navigates to Work Menu
   And User clicks Work Admin Submenu	
   And User Clicks on Work category table 
   And User Clicks Edit
   And User selects Status "<Accepted>"
   And User Clicks Change
   And User Logout from WFS Application 
   Then User confirms the Logout
   
 Examples:  
| Schema | UserID         |Password|Status|
| SBSA   | TesterCSManager|P@ssw0rd|Accepted|

 

