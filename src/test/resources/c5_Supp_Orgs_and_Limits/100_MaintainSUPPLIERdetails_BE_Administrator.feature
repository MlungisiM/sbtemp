@TS100
Feature: Maintain Supplier details using BE Administrator

  Scenario Outline: Maintain Supplier details Using BE Administrator.
    Given User captures Login credentials "<UserID>" "<Password>"
    When User logged onto WFS
    And User navigates to Administration
    And User clicks on Supplier SubMenu
    And User clicks Supplier"<Supplier>"
    And User clicks Edit
    And User captures details "<VAT Number>""<Trading As>"
    Then User clicks dealer save
    
    
Examples:
  | Schema | UserID | Password | Supplier   | VAT Number | Trading As     |
  | SBSA   | Lufuno | P@ssw0rd | TATASATest | 3120099993 | SOLFAT Pty Ltd |


    #user journey is the issue, there is no edit
@Assign
Scenario Outline:Assign Maintained supplier to approver.
  Given User captures Login credentials "<UserID>" "<Password>"
	When User logged onto WFS
    And User navigates to Work Menu
    And User clicks Work Admin Submenu	
	And User selects work category
	And User Clicks Edit
	And User selects assigned to <To>
    And User Clicks Assign
		
 Examples:
   | Schema | UserID | Password | To              |
   | SBSA   | Lufuno | P@ssw0rd | TesterCSManager |

#user journey is the issue, there is no edit
  @Approve
Scenario Outline: Approve Maintained supplier.
    Given User captures Login credentials "<UserID>" "<Password>"
   When User logged onto WFS
   And User navigates to Work Menu
   And User clicks Work Admin Submenu	
   And User selects work category
   And User Clicks Edit
   And User selects Status "<Status>"
   And User Clicks Change

  Examples:
    | Schema | UserID | Password | Status   |
    | SBSA   | Lufuno  | P@ssw0rd | Accepted |


    
