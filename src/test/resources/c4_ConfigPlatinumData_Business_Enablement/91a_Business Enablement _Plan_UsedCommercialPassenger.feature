@TS91a
Feature: Create USED COMMERCIAL Passenger Plan on WFS

  Scenario Outline:Create Used Commercial Passenger Plan on WFS
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration1
    When User clicks on Finance Plans
	And User clicks on Create Button
   And User select Pagesize Drop down on Finance Profile Selection
	And User clicks on FinancePlanSelection <FPS>
    #NEW_WHOLESALE,DEMO_WHOLESALE,LIGHT_COMMERCIAL_WHOLESALE,COURTESY_WHOLESALE,USED_WHOLESALE
   And User clicks select
	And User captures Reference
    And User captures description <description> 
    #And User Select Supplier Group <Supplier Group>
    And User Select Asset Type<Asset Type>
    And User Select Facility<Facility>
    #NEW,DEMO,LIGHT_COMMERCIAL,COURTESY,USED
    #And User Select Currency <Currency>
    And User Select Availability To Dealers <Availability To Dealers>
    And User Select term Type<term Type>
    And User Select Business Process Permissions <Business Process Permissions>
    And User Select document Production <document Production>
    And User clicks on Add Invoice Button
    And User clicks Select Invoice table
    And User clicks on Add Interest Item Button
    And User clicks on Select Interest Table
    And User Select chargingProfile <chargingProfile>
    And User clicks on Add Main Item Button
    And User clicks Used Commercial
    And User Selects ItemTableplans "<Business Rules>" "<Interest Item>" "<Collection Nett>""<Collection Tax>"
    #And User clicks on Add Document Setting
    #And User clicks Add Button
    #And User clicks on Invoice
    #And User clicks on Apply Document changes
    #And User clicks Apply
    And User clicks on add Additional Item Button
    #And User clicks on Commercial Service Fee
    #And User clicks on add Additional Item Button
    #And User clicks on Conversion_Fees
   	Then User clicks on Update Button
   Then User verifies that the changes are saved
	
  
    Examples:
     | Schema | UserID | Password | FPS            |  | description         |  | Asset Type | Facility |  | Availability To Dealers | term Type | Business Process Permissions       | document Production              | chargingProfile             | Business Rules            | Interest Item                 | Collection Nett                   | Collection Tax                   |
     | SBSA   | Lufuno | P@ssw0rd | USED_WHOLESALE |  | UsedCommercialTest2 |  | HCV        | USED     |  | Restricted              | Schedule  | Revision 1: Used Asset Permissions | Revision 2: Used Asset Documents | Revision 3: Dealer Interest | Used Truck Business Rules | Revision 1: Standard Interest | 365 Days - No Curtailments - Nett | 365 Days - No Curtailments - VAT |