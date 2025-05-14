@TS61
Feature: To Plan Transfer New to a Demo Asset on WFS

  Scenario Outline:To Plan Transfer New to a Demo Asset on WFS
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
	And User Clicks on Demo Asset
	And User captures DemoDescriptiveData"<RegistrationNumber>" "<Kilometres>"
	#And User Clicks on Select Button
	Then User clicks on Transfer Button
	
	
	
	
 Examples:
| Schema | UserID | Password |VINNumber	       |RegistrationNumber|Kilometres|
| SBSA   | Lufuno | P@ssw0rd |RRKKIOK123SBSA112|LWT556			  |36000     |
