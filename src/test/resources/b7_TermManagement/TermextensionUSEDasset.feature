@TS68
Feature: To Extend term on Used Asset on WFS

  Scenario Outline:To Extend term on Used Asset on WFS
   Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And Enter Loan VIN number  <VINNumber>  
	And User Clicks Loan VIN Number 
	And User Clicks View
	And User Clicks Extension
	And Enter term Extension Length <ExtensionDays> 
	And User clicks termExtension
	#And User captures OverrideDetails "<AlertStatus>" "<Narrative>" "<ApproverComments>"
	#And User selects Overrridden on AlertStatus
	Then User clicks Extend
	
	
	
	
 Examples:
| Schema | UserID | Password |VINNumber	       |ExtensionDays|Narrative | AlertStatus  | ApproverComments |
| SBSA   | Lufuno | P@ssw0rd |MAZDACV813SBSA112|30           |Override  | OVERRIDDEN   | Approved         |
