@TS103
Feature:Load Dealer PlanLink Credit Line on WFS with BE Administrator Profile.

  Scenario Outline:Load Dealer PlanLink Credit Line on WFS with BE Administrator Profile.
  Given User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Dealer SubMenu
    And User selects Organisation <IdColumn>
   	And User clicks on Edit Button
   	And User clicks on credit line tab
	And User clicks on Create Credit Line	
	And User Captures Plan Link "<Name>""<Type>""<Currency>""<Limit>""<StartDate>""<EndDate>""<ReviewDate>""<Facilities>""<AssetTypes>""<Suppliers>"
	Then User clicks on Save Changes 
	
  
Examples:
  | Schema | UserID | Password | IdColumn |  | Name              | Type     | Currency | Limit | StartDate | EndDate  | ReviewDate | Facilities    | AssetTypes  | Suppliers                      |
  | SBSA   | Lufuno | P@ssw0rd | Kelston  |  | Onboard Plan Link | Notional | ZAR      | 0     | 01/03/24  | 31/07/25 | 30/06/25   | Demo New Used | Car HCV LCV | HavalSA MahindraSA TATASATest3 |

    #user journey is the issue, edit is not displayed
  @Assign
  Scenario Outline:Assign created credit line approver.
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
Scenario Outline:Approve created credit line.
   Given User Launches WFS Application
   And User captures Login credentials "<UserID>" "<Password>"
   And User logged onto WFS
   And User navigates to Work Menu
   And User clicks Work Admin Submenu	
   And User selects work category
   And User Clicks Edit
   And User selects Status "<Accepted>"
   And User Clicks Change
   And User Logout from WFS Application 
   Then User confirms the Logout

    Examples:
| Schema | UserID         |Password|Status|
| SBSA   | TesterCSManager|P@ssw0rd|Accepted|

 
