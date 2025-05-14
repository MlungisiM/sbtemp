@TS77
Feature: To create an incomplete user BE Admin role using BE Manager profile

  Scenario Outline: Creation of an user BE Admin
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And User navigates to Administration
	And User clicks on Users
	And User clicks on CreateUser
	And User captures UserName <UserName>
	And Select the Department <Department>
	And User clicks on Next
	And User selects Organisation <Organisation>
	And User clicks on Save	
	And User Logout from WFS Application 
    Then User confirms the Logout
	
  
    Examples: 
      | Schema | UserID            | Password | UserName    | Department | Organisation |
      | SBSA   | Tester_BE_Manager | P@ssw0rd | T1_BE_Admin | BEAdmin    | SBSA         |
