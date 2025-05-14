@TS62
Feature: To Plan Transfer Demo to a Used Asset on WFS
glhistory

  Scenario Outline:To Plan Transfer Demo to a Used Asset on WFS
   Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And Enter Loan VIN number  <VINNumber>  
	And User Clicks Loan VIN Number 
    And User Clicks Options
	And User Clicks Plan Transfer Option
	And User Clicks on Used Asset
	And User captures UsedDescriptiveData"<ModelYear>"
	And User captures ItemDetails"<Variant>" 
	#And User Clicks on Select Button
	Then User clicks on Transfer Button
	
	
	
	
 Examples:
| Schema | UserID | Password |VINNumber	       |ModelYear| Variant|
| SBSA   | Lufuno | P@ssw0rd |CIVICH123SBSA1120|2022     |1.6L    |
