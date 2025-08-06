@TS104
Feature: Maintain Dealer Credit Limit with BE Administrator profile on WFS

  Scenario Outline:Maintain Dealer Credit Limit with BE Administrator profile on WFS
  Given User captures Login credentials "<UserID>" "<Password>"
	When User logged onto WFS
    And User navigates to Administration
    And User clicks on Dealer SubMenu
    And User selects Organisation <IdColumn>
   	And User clicks on Edit Button
   	And User clicks on credit line tab
	And User clicks on Credit Limit	Top Overview
	And User clicks on Credit Line Edit Button
	And User Captures New Top Limit"<Limit>"
	Then User clicks on Save Changes 	
  
Examples:
  | Schema | UserID | Password | IdColumn | Limit   |
  | SBSA   | Lufuno | P@ssw0rd | Kelston  | 3000000 |

    #user journey is the issue, edit is not displayed
  @Assign
  Scenario Outline:Assign maintained credit limit to approver.
    Given User captures Login credentials "<UserID>" "<Password>"
	When User logged onto WFS
    And User navigates to Work Menu
    And User clicks Work Admin Submenu	
	And User selects work category
	And User Clicks Edit
	And User selects assigned to <To>
    And User Clicks Assign
    #And User Logout from WFS Application 
    #Then User confirms the Logout		
 Examples:
   | Schema | UserID | Password | To              |
   | SBSA   | Lufuno | P@ssw0rd | TesterCSManager |

    #user journey is the issue, edit is not displayed
  @Approve
Scenario Outline:Approve maintained credit limit.
   Given User Launches WFS Application
   And User captures Login credentials "<UserID>" "<Password>"
   And User logged onto WFS
   And User navigates to Work Menu
   And User clicks Work Admin Submenu	
   And User selects work category
   And User Clicks Edit
   And User selects Status "<Status>"
   And User Clicks Change
   
 Examples:  
| Schema | UserID         |Password|Status|
| SBSA   | TesterCSManager|P@ssw0rd|Accepted|

 

