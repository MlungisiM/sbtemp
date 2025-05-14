@TS84
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain any Users and Lock user with Incorrect password
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS	
	And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
	
  
    Examples: 
      | Schema | UserID  | Password |
      | SBSA   | A_Test_ | Passw0rd |
