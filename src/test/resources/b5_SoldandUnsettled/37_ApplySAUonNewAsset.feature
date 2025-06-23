@TS37
Feature: To Apply SAU on New Asset on WFS

  Scenario Outline:To Apply SAU on New Asset
   Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And Enter Loan VIN number  <VINNumber>  
	And User Clicks Loan VIN Number 
	And User Clicks Options
	And User Clicks Apply SAU Options
	And User selects Overrridden on AlertStatus <AlertStatus>
	And User clicks on Apply
	
	
	
	
 Examples:
| Schema | UserID | Password |VINNumber	       |AlertStatus| 
| SBSA   | Lufuno | P@ssw0rd |QECNV549LOAN42114|OVERRIDDEN |
