@TS95d
Feature: Create PlanLink Credit Line on WFS

  Scenario Outline:Create PlanLink Credit Line on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
    And User navigates to Administration
    And User clicks on Dealer SubMenu
    And User selects the dealer link business enablement "<Dealer>"
   	And User clicks on Edit Button
   	And User clicks on credit line tab
	And User clicks on Create Credit Line	
	And User Captures Plan Link "<Name>""<Type>""<Currency>""<Limit>""<StartDate>""<EndDate>""<ReviewDate>""<Facilities>""<AssetTypes>"
	Then User clicks on Credit Limit Save
    Then User verifies that the changes are saved
	
  
Examples:
  | Schema | UserID | Password | Dealer  |  | Name              | Type     | Currency | Limit | StartDate | EndDate  | ReviewDate | Facilities | AssetTypes |  |
  | SBSA   | Lufuno | P@ssw0rd | Kelston |  | MluCARS Plan Link | Notional | ZAR      | 0     | 12/07/24  | 31/07/25 | 30/06/25   | Demo       | LCV        |  |
   

