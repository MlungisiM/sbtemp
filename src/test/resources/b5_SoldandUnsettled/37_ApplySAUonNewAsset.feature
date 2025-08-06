@TS37
Feature: To Apply SAU on New Asset on WFS

  Scenario Outline:To Apply SAU on New Asset
   Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And Enter Loan VIN number on stock search <VINNumber>
	And User Clicks on search
	And User Clicks Show Advanced Options
	And User Clicks Apply SAU Options
	And User clicks on Apply
	
	
	
	
 Examples:
	 | Schema | UserID | Password | VINNumber         |  |
	 | SBSA   | Lufuno | P@ssw0rd | QECNV549LOAN42114 |  |
