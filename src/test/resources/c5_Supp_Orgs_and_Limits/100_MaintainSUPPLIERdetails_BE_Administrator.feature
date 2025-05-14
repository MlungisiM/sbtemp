@TS100
Feature: Maintain Supplier details using BE Administrator

  Scenario Outline: Maintain Supplier details Using BE Administrator. 
    Given User navigates to Administration
    When User clicks on Supplier SubMenu
    And User clicks Supplier"<Supplier>"
    And User clicks Edit
    And User captures details "<VAT Number>""<Trading As>"
    Then User clicks Save    
    
    
Examples: 
| Schema | UserID    | Password |Supplier  |VAT Number |Trading As |
| SBSA   |BEManagerT | P@ssw0rd |TATASATest1|3120099992 |SOLFAT Pty Ltd|

@Assign
Scenario Outline:Assign Maintained supplier to approver.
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
Scenario Outline:Approve Maintained supplier.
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
   
| Schema | UserID         |Password|Status|
| SBSA   | TesterCSManager|P@ssw0rd|Accepted|


    
