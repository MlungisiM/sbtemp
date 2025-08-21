@TS95c
Feature: Create Dealer Used Credit Limit on WFS

  Scenario Outline:Create Dealer Used Credit Limit on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Dealer SubMenu
    And User selects the dealer link business enablement "<Dealer>"
   	And User clicks on Edit Button
   	And User clicks on credit line tab
	And User clicks on Create Credit Limit	
	And User Captures Used Limit "<Name>""<Currency>""<Limit>""<StartDate>""<EndDate>""<ReviewDate>""<Facilities>""<AssetTypes>""<Tags>"
	Then User clicks on Credit Limit Save
    Then User verifies that the changes are saved
	
  
Examples:
  | Schema | UserID | Password | Dealer  |  | Name               | Currency | Limit  | StartDate | EndDate  | ReviewDate | Facilities | AssetTypes | Tags |
  | SBSA   | Lufuno | P@ssw0rd | Kelston |  | MluCARS Used Limit | ZAR      | 300000 | 12/07/24  | 31/07/25 | 30/06/25   | Demo       | Car        | PRI  |
   