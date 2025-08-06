@TS95b
Feature: Create Dealer Demo Credit Limit on WFS

  Scenario Outline:Create Dealer Demo Credit Limit on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Dealer SubMenu
    And User selects the dealer link "<Dealer>"
   	And User clicks on Edit Button
   	And User clicks on credit line tab
	And User clicks on Create Credit Limit	
	And User Captures Demo Limit "<Name>""<Currency>""<Limit>""<StartDate>""<EndDate>""<ReviewDate>""<Facilities>""<AssetTypes>""<Tags>""<Suppliers>"
	Then User clicks on Save Changes
    Then User verifies that the changes are saved
	
  
Examples:
  | Schema | UserID | Password | Dealer  | Reference      | Name               | Currency | Limit  | StartDate | EndDate  | ReviewDate | Facilities | AssetTypes | Tags | Suppliers |
  | SBSA   | Lufuno | P@ssw0rd | Kelston | 03MluCarsDemo1 | MluCARS Demo Limit | ZAR      | 400000 | 12/07/24  | 31/07/25 | 30/06/25   | Demo       | Car  LCV   | PRI  | HavalSA   |
   