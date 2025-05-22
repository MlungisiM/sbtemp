@TS01
Feature: To Login to Wholesale Finance Software Application with Valid Credentials

  Scenario Outline: Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And User Logout from WFS Application 
    Then User confirms the Logout

  
    Examples:
      | Schema | UserID | Password |
      | SBSA   | Lufuno | P@ssw0rd |