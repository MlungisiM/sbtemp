@TS98
Feature: Maintain Dealer details using BE Administrator

  Scenario Outline: Maintain Dealer details Using BE Administrator.
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    Then User logged onto WFS
    And User navigates to Administration
    And User clicks on Dealer SubMenu
    And User clicks IdColumn"<IdColumn>"
    And User clicks Edit
    And User captures details "<VAT Number>""<Trading As>"
    And User clicks dealer save
    Then User verifies that the changes are saved
    Examples:
      | Schema | UserID | Password | IdColumn | VAT Number  | Trading As     |
      | SBSA   | Lufuno | P@ssw0rd | Kelston  | 4100999996B | LTTA02 Pty Ltd |
#user journey is the issue, assign is not displayed
  @Assign
Scenario Outline:Assign maintained dealer to approver.
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    Then User logged onto WFS
    And User navigates to Work Menu
    And User clicks Work Admin Submenu
    And User selects work category
    And User selects assigned to <To>
    And User Clicks Assign
    Examples:
      | Schema | UserID | Password | To                |
      | SBSA   | Lufuno | P@ssw0rd | Tester_CS_Manager |
#user journey is the issue, edit is not displayed
  @Approve
Scenario Outline:Approve maintained dealer.
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    Then User logged onto WFS
        And User navigates to Work Menu
        And User clicks Work Admin Submenu
        And User selects work category
        And User Clicks Edit
        And User selects Status "<Status>"
        And User Clicks Change

Examples:
| Status   |Schema|UserID|Password|
| Accepted |SBSA  |Lufuno|P@ssw0rd|


    