@TS201
Feature: To Post New Asset Deconsign History from GLHistoryPosting on WFS

  Scenario Outline: Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And Enter Loan VIN number  <VINNumber>  
	And User Clicks Loan VIN Number 
	And User Clicks Options
	And User Clicks GL Options
	And User Selects Details 
	Then User Clicks Search button for posting Mapping Details
	
	
	
 Examples:
| Schema | UserID | Password |VINNumber	       | 
| SBSA   | Lufuno | P@ssw0rd |PEJ63R67069BB3004|

