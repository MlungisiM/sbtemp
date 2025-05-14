@TS64
Feature: To Amend Interest free Period on Demo Asset on WFS

  Scenario Outline:To Amend charging profile on Demo Asset
   Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And Enter Loan VIN number  <VINNumber>  
	And User Clicks Loan VIN Number 
	And User Clicks View
	And User Clicks Charging Profile Amend
	And user Selects Date
	And User clicks on Apply
	
	
	
	
 Examples:
| Schema | UserID | Password |VINNumber	       |
| SBSA   | Lufuno | P@ssw0rd |TRAILBBV813SBSA11|
