@TS03
Feature: To Login to VAF - WFS Application with Invalid Password

  Scenario Outline: Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	Then Close the Browser
  
    Examples: 
      | Schema | UserID    | Password |
      | SBSA   | Lufuno    | Passc0de | 