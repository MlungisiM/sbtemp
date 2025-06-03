@TS45
Feature: To Reverse SAU for Demo asset  after Month End

  Scenario Outline: Reverse SAU for Demo asset after Month end.
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And Enter Loan VIN number  <VINNumber>  
	And User Clicks Loan VIN Number 
	And User Clicks Options
	And User Clicks Reverse SAU Button
	Then User Clicks on Reverse Button

  
    Examples: 
      | Schema | UserID    | Password | VINNumber        |AlertStatus|
      | SBSA   | Lufuno    | P@ssw0rd |DEJDE1V706LOAN54B |OVERRIDDEN |
