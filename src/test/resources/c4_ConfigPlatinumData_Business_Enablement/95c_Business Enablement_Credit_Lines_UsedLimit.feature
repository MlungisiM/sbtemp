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
    And User Select organisationTable Column "<LUFOCARSTEST>"
   	And User clicks on Edit Button
   	And User clicks on creditLimitTab
	And User clicks on Create Credit Limit	
	And User Captures Used Limit "<Reference>""<Name>""<Currency>""<Limit>""<StartDate>""<EndDate>""<ReviewDate>""<Facilities>""<AssetTypes>""<Tags>"
	Then User clicks on Save Changes 
	
  
Examples: 
|Schema|UserID |Password|IdColumn    |Reference     |Name               |Currency|Limit   |Start Date|End Date|Review Date|Facilities   |Asset Types|Tags| 
|SBSA  |Lufuno |P@ssw0rd|LUFOCARSTEST|04LufoCarsUsed1|LUFOCARS Used Limit|ZAR     |300000  |12/07/24  |31/07/25|30/06/25   | Demo        |Car  LCV   |PRI |  
   