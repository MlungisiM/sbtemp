@TS42
Feature: To Reverse SAU for Used asset  

  Scenario Outline: Reverse SAU for Used asset
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And Enter Loan VIN number  <VINNumber>  
	And User Clicks Loan VIN Number 
	And User Clicks Reverse SAU Options
	Then User Clicks on Reverse Button

  
    Examples: 
      | Schema | UserID    | Password | VINNumber        |AlertStatus|
      | SBSA   | Lufuno    | P@ssw0rd | PEC56AV569LOAN55A|OVERRIDDEN |
