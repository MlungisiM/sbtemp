@AppLogin
Feature: To Login to VAF - WFS Application

  Scenario Outline: Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS

  
    Examples: 
      | Schema | UserID         | Password |
      | SBSA   | Dealer_Manager | P@ssw0rd | 
