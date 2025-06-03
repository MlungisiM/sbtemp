@TS95d
Feature: Create PlanLink Credit Line on WFS

  Scenario Outline:Create PlanLink Credit Line on WFS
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
	And User clicks on Create Credit Line	
	And User Captures Plan Link "<Reference>""<Name>""<Type>""<Currency>""<Limit>""<StartDate>""<EndDate>""<ReviewDate>""<Facilities>""<AssetTypes>""<Suppliers>"
	Then User clicks on Save Changes 
	
  
Examples: 
|Schema|UserID |Password|IdColumn   |Reference         |Name              |Type    |Currency|Limit   |Start Date|End Date   |Review Date|Facilities   |Asset Types|Suppliers                    |  
|SBSA  |Lufuno|P@ssw0rd|LUFOCARSTEST|05LufoCarsPlanLink1|LUFOCARS Plan Link|Notional|ZAR     |0       |12/07/24  |31/07/25   |30/06/25   |Demo New Used|Car HCV LCV|HavalSA MahindraSA TATASATest|   
   

