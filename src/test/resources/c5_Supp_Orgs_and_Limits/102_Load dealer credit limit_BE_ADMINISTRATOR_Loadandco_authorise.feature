@TS102
Feature: Load Dealer Top Credit Limit with BE Administrator profile on WFS

  Scenario Outline:Load Dealer Top Credit Limit with BE Administrator profile on WFS
  Given User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Dealer SubMenu
    And User selects Organisation <IdColumn>
   	And User clicks on Edit Button
   	And User clicks on credit line tab
	And User clicks on Create Credit Limit
    And User Captures Demo Limit "<Name>""<Currency>""<Limit>""<StartDate>""<EndDate>""<ReviewDate>""<Facilities>""<AssetTypes>""<Tags>""<Suppliers>"
	Then User clicks on Save Changes 
	
  
Examples:
  | Schema | UserID | Password | IdColumn |  | Name              | Currency | Limit   | StartDate | EndDate  | ReviewDate | Facilities    | AssetTypes  | Tags | Suppliers                      |
  | SBSA   | Lufuno | P@ssw0rd | Kelston  |  | Onboard Top Limit | ZAR      | 1000000 | 01/03/24  | 31/07/25 | 30/06/25   | Demo New Used | Car HCV LCV | PRI  | HavalSA MahindraSA TATASATest1 |

    #user journey is the issue, edit is not displayed
  @Assign
  Scenario Outline:Assign created limit to approver.
   Given User Launches WFS Application
   And User captures Login credentials "<UserID>" "<Password>"
   And User logged onto WFS
   And User navigates to Work Menu
   And User clicks Work Admin Submenu	
   And User selects work category
   And User Clicks Edit
   And User selects assigned to <To>
   And User Clicks Assign

 Examples: 
      | Schema | UserID    | Password|To	         |
      | SBSA   | BEManagerT| P@ssw0rd|TesterCSManager|


#user journey is the issue, edit is not displayed
@Approve
Scenario Outline:Approve created limit.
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
    | Schema | UserID | Password | Status   |
    | SBSA   | Lufuno | P@ssw0rd | Accepted |
    |        |        |          |          |
    |        |        |          |          |

  
